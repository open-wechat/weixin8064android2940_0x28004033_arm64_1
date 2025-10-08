package com.tencent.mm.plugin.appbrand.appcache;

import android.content.res.AssetFileDescriptor;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class WxaCommLibRuntimeReader$PkgReader extends AbsReader {
    public static final Parcelable.Creator<WxaCommLibRuntimeReader$PkgReader> CREATOR = new o7();

    /* renamed from: i, reason: collision with root package name */
    public volatile h8 f71015i;

    /* renamed from: m, reason: collision with root package name */
    public final WxaPkgWrappingInfo f71016m;

    public WxaCommLibRuntimeReader$PkgReader(WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        this.f71016m = wxaPkgWrappingInfo;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public AssetFileDescriptor K0(String str) {
        h8 h8VarT1 = T1();
        h8VarT1.a();
        WxaPkg$Info wxaPkg$InfoOpenReadPartialInfo = h8VarT1.openReadPartialInfo(str);
        if (wxaPkg$InfoOpenReadPartialInfo == null) {
            return null;
        }
        try {
            return new AssetFileDescriptor(com.tencent.mm.vfs.w6.A(com.tencent.mm.vfs.z7.a(wxaPkg$InfoOpenReadPartialInfo.f71028d), null, "r"), wxaPkg$InfoOpenReadPartialInfo.f71030f, wxaPkg$InfoOpenReadPartialInfo.f71031g);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public final h8 T1() {
        if (this.f71015i != null) {
            return this.f71015i;
        }
        synchronized (this) {
            if (this.f71015i == null) {
                this.f71015i = new h8(this.f71016m.pkgPath());
            }
        }
        return this.f71015i;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    public InputStream a(String str) {
        h8 h8VarT1 = T1();
        h8VarT1.a();
        return h8VarT1.c(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            h8 h8Var = this.f71015i;
            if (h8Var != null) {
                try {
                    h8Var.close();
                } finally {
                }
            }
            this.f71015i = null;
            if (h8Var != null) {
                h8Var.close();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void finalize() throws Throwable {
        super.finalize();
        close();
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.t3
    /* renamed from: q */
    public IPkgInfo getF85410d() {
        return this.f71016m;
    }

    public String toString() {
        return String.format(Locale.US, "PkgReader[%d] [%s]", Integer.valueOf(i()), Z0());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f71016m, i16);
    }
}
