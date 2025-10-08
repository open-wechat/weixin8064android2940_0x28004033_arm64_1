package com.tencent.mm.plugin.appbrand.launching.params;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.luggage.sdk.launching.h;
import com.tencent.luggage.sdk.launching.k;
import com.tencent.luggage.sdk.launching.p;
import com.tencent.mm.modelappbrand.LaunchParamsOptional;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.config.AppBrandCustomLoadingConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.config.AppBrandWeishiParams;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.report.AppBrandRuntimeReloadReportBundle;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.q0;
import j91.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ym5.l;

/* loaded from: classes8.dex */
public final class LaunchParcel implements Parcelable {
    public static final Parcelable.Creator<LaunchParcel> CREATOR = new a();
    public int A;
    public h B;
    public PersistableBundle C;
    public String D;
    public String E;
    public int F;
    public AppBrandLaunchFromNotifyReferrer G;
    public HalfScreenConfig H;
    public boolean I;

    /* renamed from: J */
    public boolean f80014J;
    public AppBrandInitWindowConfig K;
    public Parcelable L;
    public AppBrandRuntimeReloadReportBundle M;
    public final List N;
    public p P;
    public int Q;
    public String R;
    public String S;
    public q0 T;
    public String U;
    public boolean V;
    public boolean W;
    public Parcelable X;
    public AppBrandCustomLoadingConfig Y;
    public boolean Z;

    /* renamed from: d */
    public String f80015d;

    /* renamed from: e */
    public String f80016e;

    /* renamed from: f */
    public int f80017f;

    /* renamed from: g */
    public int f80018g;

    /* renamed from: h */
    public int f80019h;

    /* renamed from: i */
    public String f80020i;

    /* renamed from: l1 */
    public String f80021l1;

    /* renamed from: m */
    public String f80022m;

    /* renamed from: n */
    public String f80023n;

    /* renamed from: o */
    public AppBrandStatObject f80024o;

    /* renamed from: p */
    public AppBrandLaunchReferrer f80025p;

    /* renamed from: p0 */
    public boolean f80026p0;

    /* renamed from: p1 */
    public AppBrandLaunchModeParams f80027p1;

    /* renamed from: q */
    public LaunchParamsOptional f80028q;

    /* renamed from: q1 */
    public boolean f80029q1;

    /* renamed from: r */
    public long f80030r;

    /* renamed from: r1 */
    public boolean f80031r1;

    /* renamed from: s */
    public long f80032s;

    /* renamed from: s1 */
    public String f80033s1;

    /* renamed from: t */
    public double f80034t;

    /* renamed from: u */
    public String f80035u;

    /* renamed from: v */
    public String f80036v;

    /* renamed from: w */
    public PersistableBundle f80037w;

    /* renamed from: x */
    public ActivityStarterIpcDelegate f80038x;

    /* renamed from: x0 */
    public String f80039x0;

    /* renamed from: y */
    public h f80040y;

    /* renamed from: y0 */
    public boolean f80041y0;

    /* renamed from: z */
    public h f80042z;

    public LaunchParcel() {
        this.A = -1;
        this.C = null;
        this.D = null;
        this.E = null;
        this.H = HalfScreenConfig.Y;
        this.I = false;
        this.f80014J = false;
        this.K = null;
        this.N = new ArrayList();
        this.P = p.LEGACY;
        this.Q = 0;
        this.R = "";
        this.S = "";
        this.T = q0.f258333d;
        this.U = "";
        this.Y = null;
        this.Z = false;
        this.f80041y0 = false;
        this.f80031r1 = false;
        this.f80033s1 = "";
    }

    public static String a(String str) {
        String strSubstring = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        String strI = k1.i(str);
        int iLastIndexOf = strI.lastIndexOf("?");
        if (iLastIndexOf != -1) {
            String strSubstring2 = strI.substring(0, iLastIndexOf);
            strSubstring = strI.substring(iLastIndexOf);
            strI = strSubstring2;
        }
        if (TextUtils.isEmpty(strI) || strI.endsWith(".html")) {
            sb6.append(strI);
            sb6.append(strSubstring);
        } else {
            sb6.append(strI);
            sb6.append(".html");
            sb6.append(strSubstring);
        }
        return sb6.toString();
    }

    public void b(AppBrandInitConfigLU appBrandInitConfigLU) {
        AppBrandWeishiParams appBrandWeishiParams;
        if (appBrandInitConfigLU == null) {
            return;
        }
        if (TextUtils.isEmpty(appBrandInitConfigLU.f28810x)) {
            appBrandInitConfigLU.f28810x = this.f80015d;
        }
        LaunchParamsOptional launchParamsOptional = this.f80028q;
        if (launchParamsOptional != null && (appBrandWeishiParams = launchParamsOptional.f66312g) != null) {
            AppBrandWeishiParams appBrandWeishiParams2 = appBrandInitConfigLU.E;
            appBrandWeishiParams2.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.setDataPosition(0);
            appBrandWeishiParams.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            appBrandWeishiParams2.a(parcelObtain);
            parcelObtain.recycle();
        }
        appBrandInitConfigLU.f72853i = k1.i(this.f80020i);
        appBrandInitConfigLU.f28813y = l.u(this.f80022m);
        AppBrandLaunchReferrer appBrandLaunchReferrer = this.f80025p;
        AppBrandLaunchReferrer appBrandLaunchReferrer2 = appBrandInitConfigLU.D;
        if (appBrandLaunchReferrer == null) {
            appBrandLaunchReferrer2.b(new AppBrandLaunchReferrer());
        } else {
            appBrandLaunchReferrer2.b(appBrandLaunchReferrer);
        }
        LaunchParamsOptional launchParamsOptional2 = this.f80028q;
        appBrandInitConfigLU.B = launchParamsOptional2 == null ? null : launchParamsOptional2.f66309d;
        appBrandInitConfigLU.C = launchParamsOptional2 == null ? null : launchParamsOptional2.f66310e;
        appBrandInitConfigLU.H = launchParamsOptional2 == null ? null : launchParamsOptional2.f66315m;
        appBrandInitConfigLU.I = this.f80030r;
        appBrandInitConfigLU.f28796J = this.f80032s;
        appBrandInitConfigLU.K = this.f80034t;
        appBrandInitConfigLU.f28797l1 = this.f80040y;
        appBrandInitConfigLU.f28799p1 = this.f80042z;
        appBrandInitConfigLU.M1 = this.P;
        appBrandInitConfigLU.Z = this.I;
        appBrandInitConfigLU.f28798p0 = this.f80014J;
        appBrandInitConfigLU.f28801r1 = this.Z;
        appBrandInitConfigLU.f28803t1 = this.K;
        appBrandInitConfigLU.L1 = this.f80026p0;
        String str = this.f80023n;
        m2.j("Luggage.AppBrandInitConfigLU", "resetSession(%s) %s", str, Log.getStackTraceString(new Throwable()));
        appBrandInitConfigLU.f28806v = str;
        appBrandInitConfigLU.S = this.f80035u;
        appBrandInitConfigLU.T = this.f80036v;
        appBrandInitConfigLU.W = null;
        appBrandInitConfigLU.f28805u1 = this.Y;
        appBrandInitConfigLU.D1 = this.H;
        appBrandInitConfigLU.C1 = this.F;
        appBrandInitConfigLU.T1 = this.f80027p1;
        AppBrandRuntimeReloadReportBundle appBrandRuntimeReloadReportBundle = this.M;
        if (appBrandRuntimeReloadReportBundle != null) {
            appBrandInitConfigLU.Q1 = appBrandRuntimeReloadReportBundle;
        }
        appBrandInitConfigLU.f28802s1 = this.f80031r1;
        appBrandInitConfigLU.P1 = this.f80033s1;
    }

    public void c() {
        k.b(this.f80040y);
        k.b(this.f80042z);
        k.b(this.B);
    }

    public Object clone() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        LaunchParcel launchParcel = new LaunchParcel(parcelObtain);
        parcelObtain.recycle();
        return launchParcel;
    }

    public void d() {
        boolean z16 = x8.f182599a;
        this.f80030r = System.currentTimeMillis();
        this.f80032s = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()) + (System.nanoTime() % 1000000);
        this.f80034t = jc1.l.a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void finalize() throws Throwable {
        try {
            c();
        } finally {
            super.finalize();
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("LaunchParcel{username='");
        sb6.append(this.f80015d);
        sb6.append("', appId='");
        sb6.append(this.f80016e);
        sb6.append("', version=");
        sb6.append(this.f80017f);
        sb6.append(", versionType=");
        sb6.append(this.f80018g);
        sb6.append(", enterPath='");
        sb6.append(this.f80020i);
        sb6.append("', statObj=");
        sb6.append(this.f80024o);
        sb6.append(", referrer=");
        sb6.append(this.f80025p);
        sb6.append(", startClickTimestamp=");
        sb6.append(this.f80030r);
        sb6.append(", windowConfig=");
        AppBrandInitWindowConfig appBrandInitWindowConfig = this.K;
        sb6.append(appBrandInitWindowConfig == null ? "null" : appBrandInitWindowConfig.toString());
        sb6.append('}');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f80015d);
        parcel.writeString(this.f80016e);
        parcel.writeInt(this.f80017f);
        parcel.writeInt(this.f80018g);
        parcel.writeInt(this.f80019h);
        parcel.writeString(this.f80020i);
        parcel.writeString(this.f80022m);
        parcel.writeString(this.f80023n);
        parcel.writeParcelable(this.f80024o, i16);
        parcel.writeParcelable(this.f80025p, i16);
        parcel.writeParcelable(this.f80028q, i16);
        parcel.writeLong(this.f80030r);
        parcel.writeLong(this.f80032s);
        parcel.writeString(this.f80035u);
        parcel.writePersistableBundle(this.f80037w);
        parcel.writeParcelable(this.f80038x, i16);
        k.c(this.f80040y, parcel);
        k.c(this.f80042z, parcel);
        parcel.writeInt(this.A);
        k.c(this.B, parcel);
        parcel.writePersistableBundle(this.C);
        parcel.writeString(this.D);
        parcel.writeInt(this.F);
        parcel.writeParcelable(this.G, i16);
        parcel.writeParcelable(this.L, i16);
        parcel.writeParcelable(this.M, i16);
        parcel.writeStringList(this.N);
        parcel.writeParcelable(this.H, i16);
        parcel.writeInt(this.P.ordinal());
        parcel.writeInt(this.Q);
        parcel.writeString(this.R);
        parcel.writeByte(this.I ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f80014J ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.K, i16);
        parcel.writeString(this.S);
        parcel.writeString(this.U);
        parcel.writeString(this.T.name());
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeInt(this.W ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
        parcel.writeByte(this.f80026p0 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.Y, i16);
        parcel.writeString(this.f80039x0);
        parcel.writeByte(this.f80041y0 ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.f80034t);
        parcel.writeParcelable(this.X, i16);
        parcel.writeString(this.f80021l1);
        parcel.writeString(this.E);
        parcel.writeParcelable(this.f80027p1, i16);
        parcel.writeByte(this.f80029q1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f80036v);
        parcel.writeByte(this.f80031r1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f80033s1);
    }

    public LaunchParcel(Parcel parcel) {
        this.A = -1;
        this.C = null;
        this.D = null;
        this.E = null;
        this.H = HalfScreenConfig.Y;
        this.I = false;
        this.f80014J = false;
        this.K = null;
        ArrayList arrayList = new ArrayList();
        this.N = arrayList;
        this.P = p.LEGACY;
        this.Q = 0;
        this.R = "";
        this.S = "";
        q0 q0Var = q0.f258333d;
        this.T = q0Var;
        this.U = "";
        this.Y = null;
        this.Z = false;
        this.f80041y0 = false;
        this.f80031r1 = false;
        this.f80033s1 = "";
        this.f80015d = parcel.readString();
        this.f80016e = parcel.readString();
        this.f80017f = parcel.readInt();
        this.f80018g = parcel.readInt();
        this.f80019h = parcel.readInt();
        this.f80020i = parcel.readString();
        this.f80022m = parcel.readString();
        this.f80023n = parcel.readString();
        this.f80024o = (AppBrandStatObject) parcel.readParcelable(AppBrandStatObject.class.getClassLoader());
        this.f80025p = (AppBrandLaunchReferrer) parcel.readParcelable(AppBrandLaunchReferrer.class.getClassLoader());
        this.f80028q = (LaunchParamsOptional) parcel.readParcelable(LaunchParamsOptional.class.getClassLoader());
        this.f80030r = parcel.readLong();
        this.f80032s = parcel.readLong();
        this.f80035u = parcel.readString();
        this.f80037w = parcel.readPersistableBundle(LaunchParcel.class.getClassLoader());
        this.f80038x = (ActivityStarterIpcDelegate) parcel.readParcelable(ActivityStarterIpcDelegate.class.getClassLoader());
        this.f80040y = k.a(parcel);
        this.f80042z = k.a(parcel);
        this.A = parcel.readInt();
        this.B = k.a(parcel);
        this.C = parcel.readPersistableBundle(LaunchParcel.class.getClassLoader());
        this.D = parcel.readString();
        this.F = parcel.readInt();
        this.G = (AppBrandLaunchFromNotifyReferrer) parcel.readParcelable(AppBrandLaunchFromNotifyReferrer.class.getClassLoader());
        this.L = parcel.readParcelable(LaunchParcel.class.getClassLoader());
        this.M = (AppBrandRuntimeReloadReportBundle) parcel.readParcelable(LaunchParcel.class.getClassLoader());
        parcel.readStringList(arrayList);
        this.H = (HalfScreenConfig) parcel.readParcelable(HalfScreenConfig.class.getClassLoader());
        this.P = p.i(parcel);
        this.Q = parcel.readInt();
        this.R = parcel.readString();
        this.I = parcel.readByte() > 0;
        this.f80014J = parcel.readByte() > 0;
        this.K = (AppBrandInitWindowConfig) parcel.readParcelable(AppBrandInitWindowConfig.class.getClassLoader());
        this.S = parcel.readString();
        this.U = parcel.readString();
        String string = parcel.readString();
        this.T = TextUtils.isEmpty(string) ? q0Var : q0.valueOf(string);
        this.V = parcel.readInt() == 1;
        this.W = parcel.readInt() == 1;
        this.Z = parcel.readInt() == 1;
        this.f80026p0 = parcel.readByte() > 0;
        this.Y = (AppBrandCustomLoadingConfig) parcel.readParcelable(AppBrandCustomLoadingConfig.class.getClassLoader());
        this.f80039x0 = parcel.readString();
        this.f80041y0 = parcel.readByte() > 0;
        if (parcel.dataAvail() > 0) {
            this.f80034t = parcel.readDouble();
        }
        if (parcel.dataAvail() > 0) {
            this.X = parcel.readParcelable(LaunchParcel.class.getClassLoader());
        }
        this.f80021l1 = parcel.readString();
        this.E = parcel.readString();
        this.f80027p1 = (AppBrandLaunchModeParams) parcel.readParcelable(AppBrandLaunchModeParams.class.getClassLoader());
        if (parcel.dataAvail() > 0) {
            this.f80029q1 = parcel.readByte() != 0;
        }
        if (parcel.dataAvail() > 0) {
            this.f80036v = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.f80031r1 = parcel.readByte() > 0;
        }
        if (parcel.dataAvail() > 0) {
            this.f80033s1 = parcel.readString();
        }
    }
}
