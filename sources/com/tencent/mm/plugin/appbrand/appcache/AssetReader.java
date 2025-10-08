package com.tencent.mm.plugin.appbrand.appcache;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class AssetReader extends AbsReader {

    /* renamed from: i, reason: collision with root package name */
    public final WxaPkgWrappingInfo[] f71011i;

    /* renamed from: m, reason: collision with root package name */
    public static final AssetReader f71010m = new AssetReader();
    public static final Parcelable.Creator<AssetReader> CREATOR = new q();

    public /* synthetic */ AssetReader(Parcel parcel, q qVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public AssetFileDescriptor K0(String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd;
        int i16 = f8.f71145a;
        String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
        if (strB.endsWith(".js")) {
            strB = strB.concat(".nocompress");
        }
        AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
        try {
            if (f8.f71146b.ordinal() != 0) {
                assetFileDescriptorOpenFd = assets.openFd("wxa_library" + strB);
            } else {
                assetFileDescriptorOpenFd = assets.openFd("wxa_library/develop" + strB);
            }
            return assetFileDescriptorOpenFd;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public InputStream a(String str) {
        int i16 = f8.f71145a;
        String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
        if (f8.f71146b.ordinal() != 0) {
            return f8.b("wxa_library" + strB);
        }
        return f8.b("wxa_library/develop" + strB);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public IPkgInfo q() {
        WxaPkgWrappingInfo[] wxaPkgWrappingInfoArr = this.f71011i;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = wxaPkgWrappingInfoArr[0];
        if (wxaPkgWrappingInfo == null) {
            synchronized (wxaPkgWrappingInfoArr) {
                WxaPkgWrappingInfo[] wxaPkgWrappingInfoArr2 = this.f71011i;
                WxaPkgWrappingInfo wxaPkgWrappingInfo2 = new WxaPkgWrappingInfo();
                wxaPkgWrappingInfo2.f71038f = true;
                wxaPkgWrappingInfo2.f71036d = 0;
                wxaPkgWrappingInfo2.pkgVersion = f8.f71145a;
                wxaPkgWrappingInfo2.f71012md5 = "";
                wxaPkgWrappingInfoArr2[0] = wxaPkgWrappingInfo2;
                wxaPkgWrappingInfo = this.f71011i[0];
            }
        }
        return wxaPkgWrappingInfo;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "AssetReader[%d][%s]", Integer.valueOf(i()), Z0());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }

    public AssetReader() {
        this.f71011i = new WxaPkgWrappingInfo[]{null};
    }

    private AssetReader(Parcel parcel) {
        this();
    }
}
