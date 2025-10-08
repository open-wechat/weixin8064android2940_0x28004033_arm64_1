package com.tencent.luggage.sdk.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.luggage.sdk.launching.h;
import com.tencent.luggage.sdk.launching.k;
import com.tencent.luggage.sdk.launching.p;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandWeishiParams;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.networking.lib_server_mode.WxAppLibServerMode;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.e3;
import h21.f3;
import h21.r2;
import java.util.ArrayList;
import nh5.a;
import org.json.JSONException;
import org.json.JSONObject;
import ud.c;
import ud.q;
import zc1.v;

/* loaded from: classes8.dex */
public class AppBrandInitConfigLU extends AppBrandInitConfig {
    public static final Parcelable.Creator<AppBrandInitConfigLU> CREATOR = new c();
    public Boolean A;
    public boolean A1;
    public String B;
    public boolean B1;
    public String C;
    public int C1;
    public final AppBrandLaunchReferrer D;
    public HalfScreenConfig D1;
    public final AppBrandWeishiParams E;
    public boolean E1;
    public String F;
    public int F1;
    public boolean G;
    public ArrayList G1;
    public String H;
    public int H1;
    public long I;
    public int I1;

    /* renamed from: J */
    public long f28796J;
    public String J1;
    public double K;
    public boolean K1;
    public int L;
    public boolean L1;
    public int M;
    public p M1;
    public WxaAttributes$WxaVersionInfo N;
    public WxAppLibServerMode N1;
    public int O1;
    public String P;
    public String P1;
    public String Q;
    public AppBrandRuntimeReloadReportBundle Q1;
    public WxaAttributes$WxaDynamicInfo$Setting R;
    public transient AppBrandStatObject R1;
    public String S;
    public String S1;
    public String T;
    public AppBrandLaunchModeParams T1;
    public String U;
    public PersistableBundle V;
    public String W;
    public int X;
    public boolean Y;
    public boolean Z;

    /* renamed from: l1 */
    public h f28797l1;

    /* renamed from: p0 */
    public boolean f28798p0;

    /* renamed from: p1 */
    public h f28799p1;

    /* renamed from: q1 */
    public h f28800q1;

    /* renamed from: r1 */
    public boolean f28801r1;

    /* renamed from: s1 */
    public boolean f28802s1;

    /* renamed from: t1 */
    public AppBrandInitWindowConfig f28803t1;

    /* renamed from: u */
    public transient int f28804u;

    /* renamed from: u1 */
    public AppBrandCustomLoadingConfig f28805u1;

    /* renamed from: v */
    public String f28806v;

    /* renamed from: v1 */
    public String f28807v1;

    /* renamed from: w */
    public String f28808w;

    /* renamed from: w1 */
    public String f28809w1;

    /* renamed from: x */
    public String f28810x;

    /* renamed from: x0 */
    public int f28811x0;

    /* renamed from: x1 */
    public String f28812x1;

    /* renamed from: y */
    public String f28813y;

    /* renamed from: y0 */
    public String f28814y0;

    /* renamed from: y1 */
    public int f28815y1;

    /* renamed from: z */
    public int f28816z;

    /* renamed from: z1 */
    public boolean f28817z1;

    public AppBrandInitConfigLU() {
        this.A = null;
        this.V = new PersistableBundle();
        this.f28801r1 = false;
        this.f28802s1 = false;
        this.f28803t1 = null;
        this.f28809w1 = "";
        this.D1 = HalfScreenConfig.Y;
        this.E1 = false;
        this.K1 = false;
        this.M1 = p.LEGACY;
        this.N1 = WxAppLibServerMode.f81122f;
        this.O1 = 4;
        this.P1 = "";
        this.T1 = null;
        this.D = new AppBrandLaunchReferrer();
        this.E = new AppBrandWeishiParams();
    }

    @Override // com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig
    public final JSONObject c() throws JSONException {
        Object jSONObject;
        AppBrandLaunchReferrer appBrandLaunchReferrer = this.D;
        appBrandLaunchReferrer.getClass();
        try {
            jSONObject = new JSONObject(appBrandLaunchReferrer.f72896f);
        } catch (Exception unused) {
            jSONObject = appBrandLaunchReferrer.f72896f;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appId", appBrandLaunchReferrer.f72895e);
            jSONObject2.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject);
            int i16 = appBrandLaunchReferrer.f72894d;
            if ((i16 == 1 || i16 == 3 || i16 == 2 || i16 == 10) && !x8.K0(appBrandLaunchReferrer.f72897g)) {
                jSONObject2.put("privateExtraData", new JSONObject(appBrandLaunchReferrer.f72897g));
            }
            if (appBrandLaunchReferrer.f72894d == 6 && !x8.K0(appBrandLaunchReferrer.f72898h)) {
                jSONObject2.put("messageExtraData", new JSONObject(appBrandLaunchReferrer.f72898h));
            }
            if (appBrandLaunchReferrer.f72894d == 7 && !x8.K0(appBrandLaunchReferrer.f72904q)) {
                jSONObject2.put("openapiInvokeData", new JSONObject(appBrandLaunchReferrer.f72904q));
            }
            if (appBrandLaunchReferrer.f72894d == 7 && !x8.K0(appBrandLaunchReferrer.f72905r)) {
                jSONObject2.put("transitiveData", new JSONObject(appBrandLaunchReferrer.f72905r));
            }
            if (appBrandLaunchReferrer.f72894d == 9 && !x8.K0(appBrandLaunchReferrer.f72906s)) {
                jSONObject2.put("gameLiveInfo", new JSONObject(appBrandLaunchReferrer.f72906s));
            }
            if (appBrandLaunchReferrer.f72894d == 1 && !x8.K0(appBrandLaunchReferrer.f72907t)) {
                String strB = v.b(appBrandLaunchReferrer.f72907t);
                if (!x8.K0(strB)) {
                    jSONObject2.put("externalFileRefs", new JSONObject(strB));
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandLaunchReferrer", "toJsonObj exception: %s", e16);
        }
        if (jSONObject2.length() == 0) {
            return null;
        }
        return jSONObject2;
    }

    public final boolean d() {
        String str = this.N.C;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.contains("skyline");
    }

    @Override // com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig
    /* renamed from: e */
    public AppBrandInitConfigLU clone() {
        return (AppBrandInitConfigLU) super.clone();
    }

    public boolean f() {
        return this.f28816z == 4;
    }

    public final void g(String str) {
        a.c(null, TextUtils.isEmpty(str));
        m2.j("Luggage.AppBrandInitConfigLU", "resetInstanceId(%s) %s", str, Log.getStackTraceString(new Throwable()));
        this.f28808w = str;
    }

    public final void h() {
        m2.j("Luggage.AppBrandInitConfigLU", "resetSession() %s", Log.getStackTraceString(new Throwable()));
        q qVar = ud.p.f372153a;
        if (qVar == null) {
            qVar = q.f372154a;
        }
        this.f28806v = qVar.a();
    }

    public JSONObject i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("shareKey", this.C);
            jSONObject.put("shareName", this.B);
            if (jSONObject.length() == 0) {
                return null;
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean k() {
        return r2.a(this.f28816z);
    }

    public final e3 l() {
        AppBrandInitWindowConfig appBrandInitWindowConfig = this.f28803t1;
        return appBrandInitWindowConfig == null ? e3.DEFAULT : appBrandInitWindowConfig.f28823i;
    }

    public final e3 m() {
        AppBrandInitWindowConfig appBrandInitWindowConfig = this.f28803t1;
        return appBrandInitWindowConfig == null ? e3.DEFAULT : appBrandInitWindowConfig.f28824m;
    }

    public final f3 n() {
        AppBrandInitWindowConfig appBrandInitWindowConfig = this.f28803t1;
        return appBrandInitWindowConfig == null ? f3.UNKNOWN : appBrandInitWindowConfig.f28820f;
    }

    public String toString() {
        return "AppBrandInitConfigLU {visitingSessionId='" + this.f28806v + "', wxaLaunchInstanceId=" + this.f28808w + ", clickTimestamp=" + this.I + ", username='" + this.f28810x + "', appId='" + this.f72848d + "', brandName='" + this.f72849e + "', debugType=" + this.f72851g + ", orientation='" + this.f72852h + "', enterPath='" + this.f72853i + "', shareName='" + this.B + "', shareKey='" + this.C + "', startTime=" + this.I + ", referrer=" + this.D + ", extInfo=" + this.F + ", appVersion=" + this.L + ", wsEndpoint=" + this.H + '}';
    }

    @Override // com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f28806v);
        parcel.writeString(this.f28808w);
        parcel.writeString(this.f28810x);
        parcel.writeString(this.f28813y);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeParcelable(this.D, i16);
        parcel.writeParcelable(this.E, i16);
        parcel.writeInt(this.f28816z);
        parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
        parcel.writeString(this.F);
        parcel.writeString(this.H);
        parcel.writeLong(this.I);
        parcel.writeLong(this.f28796J);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeParcelable(this.N, i16);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeParcelable(this.R, i16);
        parcel.writeString(this.S);
        parcel.writeString(this.U);
        parcel.writePersistableBundle(this.V);
        parcel.writeString(this.W);
        parcel.writeInt(this.f28811x0);
        parcel.writeByte(this.K1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28801r1 ? (byte) 1 : (byte) 0);
        k.c(this.f28797l1, parcel);
        k.c(this.f28799p1, parcel);
        k.c(this.f28800q1, parcel);
        parcel.writeInt(this.M1.ordinal());
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeByte(this.Z ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f28798p0 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f28803t1, i16);
        parcel.writeString(this.f28807v1);
        parcel.writeString(this.f28809w1);
        parcel.writeInt(this.f28817z1 ? 1 : 0);
        parcel.writeInt(this.A1 ? 1 : 0);
        parcel.writeByte(this.B1 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.C1);
        parcel.writeParcelable(this.D1, i16);
        parcel.writeByte(this.E1 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.F1);
        parcel.writeStringList(this.G1);
        parcel.writeInt(this.H1);
        if (this.N1 == null) {
            this.N1 = WxAppLibServerMode.f81122f;
        }
        parcel.writeParcelable(this.N1, i16);
        parcel.writeInt(this.O1);
        parcel.writeString(this.J1);
        parcel.writeParcelable(this.Q1, i16);
        parcel.writeParcelable(this.f28805u1, i16);
        parcel.writeInt(this.I1);
    }

    public AppBrandInitConfigLU(Parcel parcel) {
        super(parcel);
        this.A = null;
        this.V = new PersistableBundle();
        this.f28801r1 = false;
        this.f28802s1 = false;
        this.f28803t1 = null;
        this.f28809w1 = "";
        HalfScreenConfig halfScreenConfig = HalfScreenConfig.Y;
        this.D1 = halfScreenConfig;
        this.E1 = false;
        this.K1 = false;
        this.M1 = p.LEGACY;
        this.N1 = WxAppLibServerMode.f81122f;
        this.O1 = 4;
        this.P1 = "";
        this.T1 = null;
        this.f28806v = parcel.readString();
        this.f28808w = parcel.readString();
        this.f28810x = parcel.readString();
        this.f28813y = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = (AppBrandLaunchReferrer) parcel.readParcelable(AppBrandLaunchReferrer.class.getClassLoader());
        this.E = (AppBrandWeishiParams) parcel.readParcelable(AppBrandWeishiParams.class.getClassLoader());
        this.f28816z = parcel.readInt();
        this.G = parcel.readByte() != 0;
        this.F = parcel.readString();
        this.H = parcel.readString();
        this.I = parcel.readLong();
        this.f28796J = parcel.readLong();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = (WxaAttributes$WxaVersionInfo) parcel.readParcelable(WxaAttributes$WxaVersionInfo.class.getClassLoader());
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = (WxaAttributes$WxaDynamicInfo$Setting) parcel.readParcelable(WxaAttributes$WxaDynamicInfo$Setting.class.getClassLoader());
        this.S = parcel.readString();
        this.U = parcel.readString();
        this.V = parcel.readPersistableBundle(AppBrandInitConfigLU.class.getClassLoader());
        this.W = parcel.readString();
        this.f28811x0 = parcel.readInt();
        this.K1 = parcel.readByte() != 0;
        this.L1 = parcel.readByte() > 0;
        this.f28801r1 = parcel.readByte() > 0;
        this.f28797l1 = k.a(parcel);
        this.f28799p1 = k.a(parcel);
        this.f28800q1 = k.a(parcel);
        this.M1 = p.i(parcel);
        this.X = parcel.readInt();
        this.Y = parcel.readInt() > 0;
        this.Z = parcel.readByte() > 0;
        this.f28798p0 = parcel.readByte() > 0;
        this.f28803t1 = (AppBrandInitWindowConfig) parcel.readParcelable(AppBrandInitWindowConfig.class.getClassLoader());
        this.f28807v1 = parcel.readString();
        this.f28809w1 = parcel.readString();
        this.f28817z1 = parcel.readInt() == 1;
        this.A1 = parcel.readInt() == 1;
        this.B1 = parcel.readByte() > 0;
        this.C1 = parcel.readInt();
        HalfScreenConfig halfScreenConfig2 = (HalfScreenConfig) parcel.readParcelable(HalfScreenConfig.class.getClassLoader());
        this.D1 = halfScreenConfig2 != null ? halfScreenConfig2 : halfScreenConfig;
        this.E1 = parcel.readByte() > 0;
        this.F1 = parcel.readInt();
        this.G1 = parcel.createStringArrayList();
        this.H1 = parcel.readInt();
        this.N1 = (WxAppLibServerMode) parcel.readParcelable(WxAppLibServerMode.class.getClassLoader());
        this.O1 = parcel.readInt();
        this.J1 = parcel.readString();
        this.Q1 = (AppBrandRuntimeReloadReportBundle) parcel.readParcelable(AppBrandRuntimeReloadReportBundle.class.getClassLoader());
        this.f28805u1 = (AppBrandCustomLoadingConfig) parcel.readParcelable(AppBrandCustomLoadingConfig.class.getClassLoader());
        this.I1 = parcel.readInt();
    }
}
