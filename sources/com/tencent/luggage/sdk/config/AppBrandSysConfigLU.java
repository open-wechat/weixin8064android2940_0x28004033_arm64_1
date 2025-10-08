package com.tencent.luggage.sdk.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.permission.appidABTest.AppRuntimeAppidABTestPermissionBundle;
import com.tencent.mm.sdk.platformtools.x8;
import h21.o0;
import java.util.ArrayList;
import java.util.HashMap;
import ud.f;

/* loaded from: classes8.dex */
public class AppBrandSysConfigLU extends o0 implements Parcelable {
    public static final Parcelable.Creator<AppBrandSysConfigLU> CREATOR = new f();
    public LaunchWxaAppInfoParcelized A;
    public HashMap B;
    public HashMap C;
    public String D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f28825J;
    public boolean K;
    public boolean L;
    public byte[] M;
    public int[] N;
    public ArrayList P;
    public ArrayList Q;
    public ArrayList R;
    public ArrayList S;
    public ArrayList T;
    public ArrayList U;
    public boolean V;
    public int W;
    public long X;
    public AppBrandGlobalSystemConfig Y;
    public String[] Z;

    /* renamed from: p0 */
    public long f28826p0;

    /* renamed from: v */
    public final String f28827v;

    /* renamed from: w */
    public boolean f28828w;

    /* renamed from: x */
    public boolean f28829x;

    /* renamed from: x0 */
    public String f28830x0;

    /* renamed from: y */
    public boolean f28831y;

    /* renamed from: z */
    public boolean f28832z;

    public AppBrandSysConfigLU() {
        this.f28828w = false;
        this.f28829x = false;
        this.f28831y = false;
        this.f28832z = false;
        this.X = 0L;
        this.Z = new String[0];
        this.f28830x0 = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("AppBrandSysConfigLU{, brandName='");
        sb6.append(this.f258266d);
        sb6.append("', appId='");
        sb6.append(this.f258267e);
        sb6.append("', appIconUrl='");
        sb6.append(this.f258268f);
        sb6.append("', debugEnabled=");
        sb6.append(this.f28828w);
        sb6.append(", performancePanelEnabled=");
        sb6.append(this.f28829x);
        sb6.append(", maxWebViewDepth=");
        sb6.append(this.f258269g);
        sb6.append(", maxBackgroundLifeSpan=");
        sb6.append(this.E);
        sb6.append(", maxRequestConcurrent=");
        sb6.append(this.F);
        sb6.append(", maxUploadConcurrent=");
        sb6.append(this.G);
        sb6.append(", maxDownloadConcurrent=");
        sb6.append(this.H);
        sb6.append(", maxWebsocketConnect=");
        sb6.append(this.I);
        sb6.append(", websocketSkipPortCheck=");
        sb6.append(this.K);
        sb6.append(", requestDomains=");
        sb6.append(this.P);
        sb6.append(", socketDomains=");
        sb6.append(this.Q);
        sb6.append(", uploadDomains=");
        sb6.append(this.R);
        sb6.append(", downloadDomains=");
        sb6.append(this.S);
        sb6.append(", udpDomains=");
        sb6.append(this.T);
        sb6.append(", tcpDomains=");
        sb6.append(this.U);
        sb6.append(", appPkgInfo=");
        sb6.append(this.f258277r);
        sb6.append(", systemSettings=");
        sb6.append(this.Y);
        sb6.append(", runningFlag=");
        sb6.append(this.f28826p0);
        sb6.append(", operationInfo=");
        sb6.append(this.D);
        sb6.append(", kvStorageScheme=");
        sb6.append(this.f258278s);
        sb6.append(", TLSSkipHostnameCheck=");
        sb6.append(this.L);
        sb6.append(", kvStoragePerformanceReportOn=");
        sb6.append(this.f258279t);
        sb6.append(", pluginPermissionBundleMap=");
        HashMap map = this.B;
        sb6.append(map == null ? String.valueOf(0) : String.valueOf(map.size()));
        sb6.append(", appidABTestPermissionBundleMap=");
        HashMap map2 = this.C;
        sb6.append(map2 == null ? String.valueOf(0) : String.valueOf(map2.size()));
        sb6.append('}');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f258266d);
        parcel.writeString(this.f28827v);
        parcel.writeString(this.f258267e);
        parcel.writeString(this.f258268f);
        parcel.writeByte(this.f28828w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28829x ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.A, i16);
        parcel.writeInt(this.f258269g);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.f28825J);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.P);
        parcel.writeStringList(this.Q);
        parcel.writeStringList(this.R);
        parcel.writeStringList(this.S);
        parcel.writeStringList(this.T);
        parcel.writeStringList(this.U);
        parcel.writeParcelable(this.f258277r, i16);
        parcel.writeParcelable(this.Y, i16);
        parcel.writeByte(this.f258270h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f258271i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f258272m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f258275p);
        parcel.writeInt(this.f258276q);
        parcel.writeInt(this.W);
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeLong(this.X);
        parcel.writeString(this.D);
        parcel.writeInt(this.Z.length);
        parcel.writeStringArray(this.Z);
        parcel.writeInt(this.f258278s);
        parcel.writeInt(this.f258279t ? 1 : 0);
        parcel.writeInt(this.f258273n ? 1 : 0);
        parcel.writeInt(this.f258274o ? 1 : 0);
        parcel.writeLong(this.f28826p0);
        parcel.writeMap(this.B);
        parcel.writeMap(this.C);
        parcel.writeString(this.f258280u);
        if (x8.M0(this.M)) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(this.M.length);
            parcel.writeByteArray(this.M);
        }
        int[] iArr = this.N;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.N);
        }
        parcel.writeString(this.f28830x0);
    }

    public AppBrandSysConfigLU(Parcel parcel) {
        this.f28828w = false;
        this.f28829x = false;
        this.f28831y = false;
        this.f28832z = false;
        this.X = 0L;
        this.Z = new String[0];
        this.f28830x0 = "";
        this.f258266d = parcel.readString();
        this.f28827v = parcel.readString();
        this.f258267e = parcel.readString();
        this.f258268f = parcel.readString();
        this.f28828w = parcel.readByte() != 0;
        this.f28829x = parcel.readByte() != 0;
        this.A = (LaunchWxaAppInfoParcelized) parcel.readParcelable(LaunchWxaAppInfoParcelized.class.getClassLoader());
        this.f258269g = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.readInt();
        this.I = parcel.readInt();
        this.f28825J = parcel.readInt();
        this.K = parcel.readByte() != 0;
        this.L = parcel.readByte() != 0;
        this.P = parcel.createStringArrayList();
        this.Q = parcel.createStringArrayList();
        this.R = parcel.createStringArrayList();
        this.S = parcel.createStringArrayList();
        this.T = parcel.createStringArrayList();
        this.U = parcel.createStringArrayList();
        this.f258277r = (WxaPkgWrappingInfo) parcel.readParcelable(WxaPkgWrappingInfo.class.getClassLoader());
        this.Y = (AppBrandGlobalSystemConfig) parcel.readParcelable(AppBrandGlobalSystemConfig.class.getClassLoader());
        this.f258270h = parcel.readByte() > 0;
        this.f258271i = parcel.readByte() > 0;
        this.f258272m = parcel.readByte() > 0;
        this.f258275p = parcel.readInt();
        this.f258276q = parcel.readInt();
        this.W = parcel.readInt();
        this.V = parcel.readInt() == 1;
        this.X = parcel.readLong();
        this.D = parcel.readString();
        String[] strArr = new String[parcel.readInt()];
        this.Z = strArr;
        parcel.readStringArray(strArr);
        this.f258278s = parcel.readInt();
        this.f258279t = parcel.readInt() == 1;
        this.f258273n = parcel.readInt() == 1;
        this.f258274o = parcel.readInt() == 1;
        this.f28826p0 = parcel.readLong();
        this.B = parcel.readHashMap(AppRuntimeApiPermissionBundle.class.getClassLoader());
        this.C = parcel.readHashMap(AppRuntimeAppidABTestPermissionBundle.class.getClassLoader());
        this.f258280u = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            byte[] bArr = new byte[i16];
            this.M = bArr;
            parcel.readByteArray(bArr);
        }
        int i17 = parcel.readInt();
        if (i17 > 0) {
            int[] iArr = new int[i17];
            this.N = iArr;
            parcel.readIntArray(iArr);
        }
        this.f28830x0 = parcel.readString();
    }
}
