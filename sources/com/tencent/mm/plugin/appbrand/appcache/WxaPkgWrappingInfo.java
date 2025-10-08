package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.tencent.mm.plugin.appbrand.appstorage.MD5JNI;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public final class WxaPkgWrappingInfo extends ModulePkgInfo implements Iterable<ModulePkgInfo> {
    public static final Parcelable.Creator<WxaPkgWrappingInfo> CREATOR = new ka();

    /* renamed from: d */
    public int f71036d;

    /* renamed from: e */
    public long f71037e;

    /* renamed from: f */
    public boolean f71038f;

    /* renamed from: g */
    public final LinkedList f71039g;

    /* renamed from: h */
    public volatile transient Map f71040h;

    /* renamed from: i */
    public WxaRuntimeModulePluginListMap f71041i;

    public WxaPkgWrappingInfo() {
        this.f71039g = new LinkedList();
        this.f71041i = null;
        this.name = ModulePkgInfo.MAIN_MODULE_NAME;
        this.independent = true;
    }

    public static String d(com.tencent.mm.vfs.r6 r6Var) throws IOException {
        String strC;
        String[] strArr;
        try {
            MD5JNILoadGuard.ensureNativeLibrariesLoaded();
            strArr = new String[1];
        } catch (UnsatisfiedLinkError e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.WxaPkgWrappingInfo", e16, "getFileMD5 by jni", new Object[0]);
            strC = null;
        }
        if (-101 == MD5JNI.getMD5String(com.tencent.mm.vfs.w6.i(r6Var.o(), false), strArr)) {
            throw new IOException("MD5_ERR_FILE_OPEN");
        }
        strC = strArr[0];
        if (TextUtils.isEmpty(strC)) {
            try {
                InputStream inputStreamD = com.tencent.mm.vfs.w6.D(r6Var);
                try {
                    strC = rj.k.c(inputStreamD, 16384);
                    if (inputStreamD != null) {
                        inputStreamD.close();
                    }
                } finally {
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.WxaPkgWrappingInfo", e17, "getFileMD5 by java io", new Object[0]);
            }
        }
        return strC;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e(String str, String str2) {
        String str3;
        if (ModulePkgInfo.MAIN_MODULE_NAME.equals(str2)) {
            return str2;
        }
        synchronized (this.f71039g) {
            if (this.f71040h == null) {
                g(str);
            }
            str3 = (String) ((ArrayMap) this.f71040h).get(str2);
            if (TextUtils.isEmpty(str3)) {
                str3 = str2;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.WxaPkgWrappingInfo", "getModuleNameForURLFetch appId:%s, retrace module %s -> %s", str, str2, str3);
        return str3;
    }

    public void g(String str) {
        synchronized (this.f71039g) {
            if (!this.f71039g.isEmpty() && this.f71040h == null) {
                this.f71040h = new ArrayMap();
                Iterator it = this.f71039g.iterator();
                while (it.hasNext()) {
                    ModulePkgInfo modulePkgInfo = (ModulePkgInfo) it.next();
                    modulePkgInfo.pkgVersion = this.pkgVersion;
                    String strB = modulePkgInfo.name;
                    if (!ModulePkgInfo.MAIN_MODULE_NAME.equals(strB)) {
                        strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(strB, false);
                    }
                    if (!strB.equals(modulePkgInfo.name)) {
                        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.WxaPkgWrappingInfo", "setupModuleEnv, appId:%s, module mapped %s -> %s", str, modulePkgInfo.name, strB);
                        ((ArrayMap) this.f71040h).put(strB, modulePkgInfo.name);
                        modulePkgInfo.name = strB;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.WxaPkgWrappingInfo", "setupModuleEnv, appId:%s, NameMap.size:%d", str, Integer.valueOf(((ArrayMap) this.f71040h).size()));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo
    public boolean isAssignable(ModulePkgInfo modulePkgInfo) {
        return modulePkgInfo instanceof WxaPkgWrappingInfo ? super.isAssignable(modulePkgInfo) && this.pkgVersion == modulePkgInfo.pkgVersion : super.isAssignable(modulePkgInfo);
    }

    @Override // java.lang.Iterable
    public Iterator<ModulePkgInfo> iterator() {
        return new ja(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        this.f71036d = parcel.readInt();
        this.pkgVersion = parcel.readInt();
        this.f71037e = parcel.readLong();
        this.f71038f = parcel.readByte() != 0;
        parcel.readTypedList(this.f71039g, ModulePkgInfo.CREATOR);
        this.f71041i = (WxaRuntimeModulePluginListMap) parcel.readParcelable(WxaRuntimeModulePluginListMap.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo
    public String toString() {
        return "WxaPkgWrappingInfo{pkgDebugType=" + this.f71036d + ", pkgVersion=" + this.pkgVersion + ", pkgCreateTime=" + this.f71037e + ", localPkg=" + this.f71038f + ", md5='" + this.f71012md5 + "', pkgPath='" + this.pkgPath + "'}";
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f71036d);
        parcel.writeInt(this.pkgVersion);
        parcel.writeLong(this.f71037e);
        parcel.writeByte(this.f71038f ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.f71039g);
        parcel.writeParcelable(this.f71041i, 0);
    }

    public WxaPkgWrappingInfo(Parcel parcel) {
        this();
        readFromParcel(parcel);
    }
}
