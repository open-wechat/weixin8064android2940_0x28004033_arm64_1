package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class WxaPluginPkgInfo implements Parcelable, IPkgInfo {
    public static final Parcelable.Creator<WxaPluginPkgInfo> CREATOR = new oa();
    public static final String PREFIX_EXTENDED = "__extended__/";
    public static final String PREFIX_NORMAL = "__plugin__/";
    public List<Integer> contexts;

    /* renamed from: md5, reason: collision with root package name */
    public String f71042md5;
    public volatile String pkgPath;
    public String prefixPath;
    public String provider;
    public String stringVersion;
    public int version;

    public /* synthetic */ WxaPluginPkgInfo(Parcel parcel, oa oaVar) {
        this(parcel);
    }

    public void assignFrom(WxaPluginPkgInfo wxaPluginPkgInfo) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        wxaPluginPkgInfo.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        readFromParcel(parcelObtain);
        parcelObtain.recycle();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.IPkgInfo
    public String checksumMd5() {
        return this.f71042md5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isAssignable(WxaPluginPkgInfo wxaPluginPkgInfo) {
        return this.provider.equals(wxaPluginPkgInfo.provider);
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
        return this.version;
    }

    public void readFromParcel(Parcel parcel) {
        this.pkgPath = parcel.readString();
        this.provider = parcel.readString();
        this.version = parcel.readInt();
        this.f71042md5 = parcel.readString();
        this.prefixPath = parcel.readString();
        this.stringVersion = parcel.readString();
        if (this.contexts == null) {
            this.contexts = new LinkedList();
        }
        parcel.readList(this.contexts, Integer.class.getClassLoader());
    }

    public String toString() {
        return "WxaPluginPkgInfo{pkgPath='" + this.pkgPath + "', provider='" + this.provider + "', version=" + this.version + ", md5='" + this.f71042md5 + "', prefixPath='" + this.prefixPath + "', stringVersion='" + this.stringVersion + "', contexts=" + this.contexts + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.pkgPath);
        parcel.writeString(this.provider);
        parcel.writeInt(this.version);
        parcel.writeString(this.f71042md5);
        parcel.writeString(this.prefixPath);
        parcel.writeString(this.stringVersion);
        parcel.writeList(this.contexts);
    }

    public WxaPluginPkgInfo() {
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public WxaPluginPkgInfo m101clone() {
        WxaPluginPkgInfo wxaPluginPkgInfo = new WxaPluginPkgInfo();
        wxaPluginPkgInfo.assignFrom(this);
        return wxaPluginPkgInfo;
    }

    private WxaPluginPkgInfo(Parcel parcel) {
        readFromParcel(parcel);
    }
}
