package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.FileNotFoundException;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class ModulePkgInfo implements Parcelable, Cloneable, IPkgInfo {
    public static final Parcelable.Creator<ModulePkgInfo> CREATOR = new p4();
    public static final String GAME_PLUGIN_SCRIPT = "/plugin.js";
    public static final String MAIN_MODULE_NAME = "__APP__";
    public static final String MODULE_WITHOUT_MULTI_PLUGIN_CODE = "__WITHOUT_MULTI_PLUGINCODE__";
    public static final String MODULE_WITHOUT_PLUGIN_CODE = "__WITHOUT_PLUGINCODE__";
    public static final String PLUGINCODE_ORIGIN_PREFIX = "__plugin__/";
    public static final String PLUGINCODE_PREFIX = "/__plugin__/";
    public static final String PLUGIN_CODE = "__PLUGINCODE__";
    public String[] aliases;
    public boolean independent;

    /* renamed from: md5, reason: collision with root package name */
    public String f71012md5;
    public String name;
    public volatile String pkgPath;
    public int pkgVersion;

    public /* synthetic */ ModulePkgInfo(Parcel parcel, p4 p4Var) {
        this(parcel);
    }

    public void assignFrom(ModulePkgInfo modulePkgInfo) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        modulePkgInfo.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        readFromParcel(parcelObtain);
        parcelObtain.recycle();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.IPkgInfo
    public String checksumMd5() {
        return this.f71012md5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getPkgSize() throws FileNotFoundException {
        if (!com.tencent.mm.vfs.w6.k(this.pkgPath)) {
            throw new FileNotFoundException();
        }
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(this.pkgPath);
        if (r6Var.x() && r6Var.h()) {
            return r6Var.z();
        }
        return 0L;
    }

    public boolean isAssignable(ModulePkgInfo modulePkgInfo) {
        return this.name.equals(modulePkgInfo.name);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.IPkgInfo
    public long lastModified() {
        if (com.tencent.mm.vfs.w6.k(this.pkgPath)) {
            return com.tencent.mm.vfs.w6.m(this.pkgPath);
        }
        return 0L;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.IPkgInfo
    public String pkgPath() {
        return this.pkgPath;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.IPkgInfo
    public int pkgVersion() {
        return this.pkgVersion;
    }

    public void readFromParcel(Parcel parcel) {
        this.pkgPath = parcel.readString();
        this.name = parcel.readString();
        this.f71012md5 = parcel.readString();
        this.independent = parcel.readByte() != 0;
        this.aliases = parcel.createStringArray();
    }

    public String toString() {
        return "ModulePkgInfo{name='" + this.name + "', md5='" + this.f71012md5 + "', independent=" + this.independent + ", aliases=" + Arrays.toString(this.aliases) + ", pkgVersion=" + this.pkgVersion + ", pkgPath='" + this.pkgPath + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.pkgPath);
        parcel.writeString(this.name);
        parcel.writeString(this.f71012md5);
        parcel.writeByte(this.independent ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.aliases);
    }

    public ModulePkgInfo() {
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ModulePkgInfo m100clone() {
        ModulePkgInfo modulePkgInfo = new ModulePkgInfo();
        modulePkgInfo.assignFrom(this);
        return modulePkgInfo;
    }

    private ModulePkgInfo(Parcel parcel) {
        readFromParcel(parcel);
    }
}
