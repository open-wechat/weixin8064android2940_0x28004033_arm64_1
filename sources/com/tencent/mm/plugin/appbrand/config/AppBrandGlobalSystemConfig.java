package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.LongSparseArray;
import com.tencent.mm.vfs.r6;
import h21.x;
import h21.y;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class AppBrandGlobalSystemConfig implements Parcelable {
    public static final Parcelable.Creator<AppBrandGlobalSystemConfig> CREATOR;

    /* renamed from: r1 */
    public static volatile AppBrandGlobalSystemConfig f72777r1;

    /* renamed from: s1 */
    public static final AppBrandGlobalSystemConfig f72778s1;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public String[] F;
    public double G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f72779J;
    public long K;
    public long L;
    public WeAppSyncVersionSetting M;
    public PackageManager N;
    public long P;
    public String[] Q;
    public int R;
    public int S;
    public int T;
    public String[] U;
    public long V;
    public int W;
    public int X;
    public String Y;
    public RelievedBuySetting Z;

    /* renamed from: d */
    public final int f72780d;

    /* renamed from: e */
    public int f72781e;

    /* renamed from: f */
    public int f72782f;

    /* renamed from: g */
    public int f72783g;

    /* renamed from: h */
    public int f72784h;

    /* renamed from: i */
    public int f72785i;

    /* renamed from: l1 */
    public String f72786l1;

    /* renamed from: m */
    public int f72787m;

    /* renamed from: n */
    public int f72788n;

    /* renamed from: o */
    public int f72789o;

    /* renamed from: p */
    public int f72790p;

    /* renamed from: p0 */
    public FlagshipSetting f72791p0;

    /* renamed from: p1 */
    public String[] f72792p1;

    /* renamed from: q */
    public String f72793q;

    /* renamed from: q1 */
    public String f72794q1;

    /* renamed from: r */
    public String f72795r;

    /* renamed from: s */
    public final HttpSetting f72796s;

    /* renamed from: t */
    public int[] f72797t;

    /* renamed from: u */
    public int f72798u;

    /* renamed from: v */
    public int f72799v;

    /* renamed from: w */
    public int f72800w;

    /* renamed from: x */
    public int f72801x;

    /* renamed from: x0 */
    public FinancialLicenseSetting f72802x0;

    /* renamed from: y */
    public int f72803y;

    /* renamed from: y0 */
    public double f72804y0;

    /* renamed from: z */
    public int f72805z;

    static {
        AppBrandGlobalSystemConfig appBrandGlobalSystemConfig = new AppBrandGlobalSystemConfig();
        f72778s1 = appBrandGlobalSystemConfig;
        appBrandGlobalSystemConfig.f72781e = 5;
        appBrandGlobalSystemConfig.f72782f = 1;
        appBrandGlobalSystemConfig.f72783g = 300;
        appBrandGlobalSystemConfig.f72784h = 50;
        appBrandGlobalSystemConfig.f72785i = 1048576;
        appBrandGlobalSystemConfig.f72787m = 1048576;
        appBrandGlobalSystemConfig.f72788n = 20971520;
        appBrandGlobalSystemConfig.f72789o = 200;
        appBrandGlobalSystemConfig.f72790p = 5120;
        appBrandGlobalSystemConfig.f72797t = y.f258414b;
        appBrandGlobalSystemConfig.f72798u = 50;
        appBrandGlobalSystemConfig.f72799v = 11;
        appBrandGlobalSystemConfig.f72800w = 12;
        appBrandGlobalSystemConfig.f72803y = 1800;
        appBrandGlobalSystemConfig.f72805z = 307200;
        appBrandGlobalSystemConfig.A = 25;
        appBrandGlobalSystemConfig.B = 104857600;
        appBrandGlobalSystemConfig.C = 314572800;
        appBrandGlobalSystemConfig.D = 1;
        appBrandGlobalSystemConfig.E = 50;
        appBrandGlobalSystemConfig.F = y.f258415c;
        appBrandGlobalSystemConfig.G = 0.0d;
        appBrandGlobalSystemConfig.H = 60;
        appBrandGlobalSystemConfig.I = 60;
        appBrandGlobalSystemConfig.f72779J = 6;
        appBrandGlobalSystemConfig.M = new WeAppSyncVersionSetting();
        appBrandGlobalSystemConfig.N = new PackageManager();
        appBrandGlobalSystemConfig.P = 30L;
        appBrandGlobalSystemConfig.Q = y.f258416d;
        appBrandGlobalSystemConfig.R = 10;
        appBrandGlobalSystemConfig.T = 86400;
        appBrandGlobalSystemConfig.U = y.f258417e;
        appBrandGlobalSystemConfig.V = 60L;
        appBrandGlobalSystemConfig.W = 1;
        appBrandGlobalSystemConfig.X = 1;
        appBrandGlobalSystemConfig.f72786l1 = null;
        CREATOR = new x();
    }

    public AppBrandGlobalSystemConfig() {
        this.f72780d = Integer.MAX_VALUE;
        this.f72796s = new HttpSetting();
        this.Z = new RelievedBuySetting();
        this.f72791p0 = new FlagshipSetting();
        this.f72802x0 = new FinancialLicenseSetting();
    }

    public static String a() {
        r6 r6Var = new r6(vj0.b.h(), "wxaapp/res/");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return new r6(r6Var, "AppService.conf").o();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x005d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005f A[Catch: all -> 0x006d, TRY_ENTER, TryCatch #2 {, blocks: (B:38:0x0003, B:41:0x0008, B:50:0x0057, B:54:0x005f, B:44:0x0012, B:45:0x001e, B:47:0x0031, B:48:0x004f, B:55:0x0065), top: B:63:0x0003, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig b() {
        /*
            java.lang.Class<com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig> r0 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.class
            monitor-enter(r0)
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.f72777r1     // Catch: java.lang.Throwable -> L6d
            if (r1 != 0) goto L65
            r1 = 0
            java.lang.String r2 = a()     // Catch: java.io.IOException -> L11 java.io.FileNotFoundException -> L1e java.lang.Throwable -> L6d
            java.lang.String r2 = com.tencent.mm.vfs.w6.N(r2)     // Catch: java.io.IOException -> L11 java.io.FileNotFoundException -> L1e java.lang.Throwable -> L6d
            goto L57
        L11:
            r2 = move-exception
            java.lang.String r3 = "MicroMsg.AppBrandGlobalSystemConfig"
            java.lang.String r4 = "read config file, exp = %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L6d
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r2)     // Catch: java.lang.Throwable -> L6d
            goto L56
        L1e:
            java.lang.Class<vd.a> r2 = vd.a.class
            uc.b r2 = uc.f.a(r2)     // Catch: java.lang.Throwable -> L6d
            vd.a r2 = (vd.a) r2     // Catch: java.lang.Throwable -> L6d
            com.tencent.mm.plugin.appbrand.luggage.customize.b r2 = (com.tencent.mm.plugin.appbrand.luggage.customize.b) r2     // Catch: java.lang.Throwable -> L6d
            r2.getClass()     // Catch: java.lang.Throwable -> L6d
            boolean r2 = com.tencent.mm.sdk.platformtools.a3.q()     // Catch: java.lang.Throwable -> L6d
            if (r2 == 0) goto L4f
            java.lang.Class<rw.r> r2 = rw.r.class
            bv4.m r3 = bv4.n0.c(r2)     // Catch: java.lang.Throwable -> L6d
            rw.r r3 = (rw.r) r3     // Catch: java.lang.Throwable -> L6d
            bv4.m r2 = bv4.n0.c(r2)     // Catch: java.lang.Throwable -> L6d
            rw.r r2 = (rw.r) r2     // Catch: java.lang.Throwable -> L6d
            qw.a r2 = (qw.a) r2     // Catch: java.lang.Throwable -> L6d
            r4 = 38
            r5 = 1
            int r2 = r2.ga(r4, r5)     // Catch: java.lang.Throwable -> L6d
            qw.a r3 = (qw.a) r3     // Catch: java.lang.Throwable -> L6d
            r6 = 0
            r3.ya(r4, r5, r2, r6)     // Catch: java.lang.Throwable -> L6d
            goto L56
        L4f:
            java.lang.String r2 = "MicroMsg.AppBrandGlobalSystemConfigResUpdateListener"
            java.lang.String r3 = "onConfigFileDeleted: not in main proc, ignore"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)     // Catch: java.lang.Throwable -> L6d
        L56:
            r2 = r1
        L57:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r2)     // Catch: java.lang.Throwable -> L6d
            if (r3 == 0) goto L5f
            monitor-exit(r0)
            goto L68
        L5f:
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = c(r2)     // Catch: java.lang.Throwable -> L6d
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.f72777r1 = r1     // Catch: java.lang.Throwable -> L6d
        L65:
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.f72777r1     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)
        L68:
            if (r1 != 0) goto L6c
            com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig r1 = com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.f72778s1
        L6c:
            return r1
        L6d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.b():com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x04b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig c(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 1298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig.c(java.lang.String):com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72780d);
        parcel.writeInt(this.f72781e);
        parcel.writeInt(this.f72782f);
        parcel.writeInt(this.f72783g);
        parcel.writeInt(this.f72784h);
        parcel.writeInt(this.f72785i);
        parcel.writeInt(this.f72787m);
        parcel.writeInt(this.f72788n);
        parcel.writeInt(this.f72789o);
        parcel.writeInt(this.f72790p);
        parcel.writeString(this.f72793q);
        parcel.writeString(this.f72795r);
        parcel.writeParcelable(this.f72796s, i16);
        parcel.writeIntArray(this.f72797t);
        parcel.writeInt(this.f72798u);
        parcel.writeInt(this.f72799v);
        parcel.writeInt(this.f72803y);
        parcel.writeInt(this.f72805z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeStringArray(this.F);
        parcel.writeDouble(this.G);
        parcel.writeInt(this.H);
        parcel.writeLong(this.K);
        parcel.writeLong(this.L);
        parcel.writeParcelable(this.M, i16);
        parcel.writeParcelable(this.N, i16);
        parcel.writeLong(this.P);
        parcel.writeStringArray(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.T);
        parcel.writeInt(this.S);
        parcel.writeInt(this.I);
        parcel.writeStringArray(this.U);
        parcel.writeLong(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
        parcel.writeString(this.Y);
        parcel.writeParcelable(this.Z, i16);
        parcel.writeParcelable(this.f72791p0, i16);
        parcel.writeParcelable(this.f72802x0, i16);
        parcel.writeDouble(this.f72804y0);
        parcel.writeString(this.f72786l1);
        parcel.writeString(this.f72794q1);
    }

    public static final class HttpSetting implements Parcelable {
        public static final Parcelable.Creator<HttpSetting> CREATOR = new e();

        /* renamed from: d */
        public int f72821d;

        /* renamed from: e */
        public ArrayList f72822e;

        /* renamed from: f */
        public ArrayList f72823f;

        /* renamed from: g */
        public int f72824g;

        /* renamed from: h */
        public int f72825h;

        /* renamed from: i */
        public int f72826i;

        /* renamed from: m */
        public int f72827m;

        /* renamed from: n */
        public String f72828n;

        public HttpSetting() {
            this.f72821d = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f72821d);
            parcel.writeStringList(this.f72822e);
            parcel.writeStringList(this.f72823f);
            parcel.writeInt(this.f72824g);
            parcel.writeInt(this.f72825h);
            parcel.writeInt(this.f72826i);
            parcel.writeInt(this.f72827m);
            parcel.writeString(this.f72828n);
        }

        public HttpSetting(Parcel parcel) {
            this.f72821d = 0;
            this.f72821d = parcel.readInt();
            this.f72822e = parcel.createStringArrayList();
            this.f72823f = parcel.createStringArrayList();
            this.f72824g = parcel.readInt();
            this.f72825h = parcel.readInt();
            this.f72826i = parcel.readInt();
            this.f72827m = parcel.readInt();
            this.f72828n = parcel.readString();
        }
    }

    public static final class PackageManager implements Parcelable {
        public static final Parcelable.Creator<PackageManager> CREATOR = new f();

        /* renamed from: d */
        public long f72829d;

        /* renamed from: e */
        public long f72830e;

        /* renamed from: f */
        public long f72831f;

        /* renamed from: g */
        public int f72832g;

        public PackageManager() {
            this.f72829d = 86400L;
            this.f72830e = 864000L;
            this.f72831f = 256L;
            this.f72832g = 5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeLong(this.f72829d);
            parcel.writeLong(this.f72830e);
            parcel.writeLong(this.f72831f);
            parcel.writeInt(this.f72832g);
        }

        public PackageManager(Parcel parcel) {
            this.f72829d = 86400L;
            this.f72830e = 864000L;
            this.f72831f = 256L;
            this.f72832g = 5;
            this.f72829d = parcel.readLong();
            this.f72830e = parcel.readLong();
            this.f72831f = parcel.readLong();
            this.f72832g = parcel.readInt();
        }
    }

    public static final class WeAppSyncVersionSetting implements Parcelable {
        public static final Parcelable.Creator<WeAppSyncVersionSetting> CREATOR = new h();

        /* renamed from: d */
        public long f72842d;

        /* renamed from: e */
        public long f72843e;

        /* renamed from: f */
        public int f72844f;

        /* renamed from: g */
        public int f72845g;

        /* renamed from: h */
        public LongSparseArray f72846h;

        /* renamed from: i */
        public long f72847i;

        public WeAppSyncVersionSetting() {
            this.f72842d = 21600L;
            this.f72843e = 604800L;
            this.f72844f = 1000;
            this.f72845g = 100;
            this.f72847i = 30L;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeLong(this.f72842d);
            parcel.writeLong(this.f72843e);
            parcel.writeInt(this.f72844f);
            parcel.writeInt(this.f72845g);
            LongSparseArray longSparseArray = this.f72846h;
            if (longSparseArray == null || longSparseArray.size() == 0) {
                parcel.writeInt(-1);
            } else {
                parcel.writeInt(this.f72846h.size());
                for (int i17 = 0; i17 < this.f72846h.size(); i17++) {
                    parcel.writeLong(this.f72846h.keyAt(i17));
                    parcel.writeStringList((List) this.f72846h.valueAt(i17));
                }
            }
            parcel.writeLong(this.f72847i);
        }

        public WeAppSyncVersionSetting(Parcel parcel) {
            this.f72842d = 21600L;
            this.f72843e = 604800L;
            this.f72844f = 1000;
            this.f72845g = 100;
            this.f72847i = 30L;
            this.f72842d = parcel.readLong();
            this.f72843e = parcel.readLong();
            this.f72844f = parcel.readInt();
            this.f72845g = parcel.readInt();
            int i16 = parcel.readInt();
            if (i16 > 0) {
                this.f72846h = new LongSparseArray(i16);
                for (int i17 = 0; i17 < i16; i17++) {
                    long j16 = parcel.readLong();
                    LinkedList linkedList = new LinkedList();
                    parcel.readStringList(linkedList);
                    this.f72846h.put(j16, linkedList);
                }
            }
            this.f72847i = parcel.readLong();
        }
    }

    public static final class FlagshipSetting implements Parcelable {
        public static final Parcelable.Creator<FlagshipSetting> CREATOR = new d();

        /* renamed from: d */
        public String f72815d;

        /* renamed from: e */
        public int f72816e;

        /* renamed from: f */
        public int f72817f;

        /* renamed from: g */
        public String f72818g;

        /* renamed from: h */
        public int f72819h;

        /* renamed from: i */
        public int f72820i;

        public FlagshipSetting() {
            this.f72815d = "";
            this.f72816e = 0;
            this.f72817f = 0;
            this.f72818g = "";
            this.f72819h = 0;
            this.f72820i = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            String str = this.f72815d;
            if (str == null) {
                str = "";
            }
            parcel.writeString(str);
            parcel.writeInt(this.f72816e);
            parcel.writeInt(this.f72817f);
            String str2 = this.f72818g;
            parcel.writeString(str2 != null ? str2 : "");
            parcel.writeInt(this.f72819h);
            parcel.writeInt(this.f72820i);
        }

        public FlagshipSetting(Parcel parcel) {
            this.f72815d = "";
            this.f72816e = 0;
            this.f72817f = 0;
            this.f72818g = "";
            this.f72819h = 0;
            this.f72820i = 0;
            this.f72815d = parcel.readString();
            this.f72816e = parcel.readInt();
            this.f72817f = parcel.readInt();
            this.f72818g = parcel.readString();
            this.f72819h = parcel.readInt();
            this.f72820i = parcel.readInt();
        }
    }

    public AppBrandGlobalSystemConfig(Parcel parcel) {
        this.f72780d = Integer.MAX_VALUE;
        this.f72796s = new HttpSetting();
        this.Z = new RelievedBuySetting();
        this.f72791p0 = new FlagshipSetting();
        this.f72802x0 = new FinancialLicenseSetting();
        this.f72780d = parcel.readInt();
        this.f72781e = parcel.readInt();
        this.f72782f = parcel.readInt();
        this.f72783g = parcel.readInt();
        this.f72784h = parcel.readInt();
        this.f72785i = parcel.readInt();
        this.f72787m = parcel.readInt();
        this.f72788n = parcel.readInt();
        this.f72789o = parcel.readInt();
        this.f72790p = parcel.readInt();
        this.f72793q = parcel.readString();
        this.f72795r = parcel.readString();
        this.f72796s = (HttpSetting) parcel.readParcelable(HttpSetting.class.getClassLoader());
        this.f72797t = parcel.createIntArray();
        this.f72798u = parcel.readInt();
        this.f72799v = parcel.readInt();
        this.f72803y = parcel.readInt();
        this.f72805z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.createStringArray();
        this.G = parcel.readDouble();
        this.H = parcel.readInt();
        this.K = parcel.readLong();
        this.L = parcel.readLong();
        this.M = (WeAppSyncVersionSetting) parcel.readParcelable(WeAppSyncVersionSetting.class.getClassLoader());
        this.N = (PackageManager) parcel.readParcelable(PackageManager.class.getClassLoader());
        this.P = parcel.readLong();
        this.Q = parcel.createStringArray();
        this.R = parcel.readInt();
        this.T = parcel.readInt();
        this.S = parcel.readInt();
        this.I = parcel.readInt();
        this.U = parcel.createStringArray();
        this.V = parcel.readLong();
        this.W = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readString();
        this.Z = (RelievedBuySetting) parcel.readParcelable(RelievedBuySetting.class.getClassLoader());
        this.f72791p0 = (FlagshipSetting) parcel.readParcelable(FlagshipSetting.class.getClassLoader());
        this.f72802x0 = (FinancialLicenseSetting) parcel.readParcelable(FinancialLicenseSetting.class.getClassLoader());
        this.f72804y0 = parcel.readDouble();
        this.f72786l1 = parcel.readString();
        this.f72794q1 = parcel.readString();
    }

    public static final class FinancialLicenseSetting implements Parcelable {
        public static final Parcelable.Creator<FinancialLicenseSetting> CREATOR = new c();

        /* renamed from: d */
        public String f72806d;

        /* renamed from: e */
        public int f72807e;

        /* renamed from: f */
        public int f72808f;

        /* renamed from: g */
        public String f72809g;

        /* renamed from: h */
        public int f72810h;

        /* renamed from: i */
        public int f72811i;

        /* renamed from: m */
        public String f72812m;

        /* renamed from: n */
        public int f72813n;

        /* renamed from: o */
        public int f72814o;

        public FinancialLicenseSetting() {
            this.f72806d = "";
            this.f72807e = 0;
            this.f72808f = 0;
            this.f72809g = "";
            this.f72810h = 0;
            this.f72811i = 0;
            this.f72812m = "";
            this.f72813n = 0;
            this.f72814o = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            String str = this.f72806d;
            if (str == null) {
                str = "";
            }
            parcel.writeString(str);
            parcel.writeInt(this.f72807e);
            parcel.writeInt(this.f72808f);
            String str2 = this.f72809g;
            if (str2 == null) {
                str2 = "";
            }
            parcel.writeString(str2);
            parcel.writeInt(this.f72810h);
            parcel.writeInt(this.f72811i);
            String str3 = this.f72812m;
            parcel.writeString(str3 != null ? str3 : "");
            parcel.writeInt(this.f72813n);
            parcel.writeInt(this.f72814o);
        }

        public FinancialLicenseSetting(Parcel parcel) {
            this.f72806d = "";
            this.f72807e = 0;
            this.f72808f = 0;
            this.f72809g = "";
            this.f72810h = 0;
            this.f72811i = 0;
            this.f72812m = "";
            this.f72813n = 0;
            this.f72814o = 0;
            this.f72806d = parcel.readString();
            this.f72807e = parcel.readInt();
            this.f72808f = parcel.readInt();
            this.f72809g = parcel.readString();
            this.f72810h = parcel.readInt();
            this.f72811i = parcel.readInt();
            this.f72812m = parcel.readString();
            this.f72813n = parcel.readInt();
            this.f72814o = parcel.readInt();
        }
    }

    public static final class RelievedBuySetting implements Parcelable {
        public static final Parcelable.Creator<RelievedBuySetting> CREATOR = new g();

        /* renamed from: d */
        public String f72833d;

        /* renamed from: e */
        public int f72834e;

        /* renamed from: f */
        public int f72835f;

        /* renamed from: g */
        public String f72836g;

        /* renamed from: h */
        public int f72837h;

        /* renamed from: i */
        public int f72838i;

        /* renamed from: m */
        public String f72839m;

        /* renamed from: n */
        public int f72840n;

        /* renamed from: o */
        public int f72841o;

        public RelievedBuySetting() {
            this.f72833d = "";
            this.f72834e = 0;
            this.f72835f = 0;
            this.f72836g = "";
            this.f72837h = 0;
            this.f72838i = 0;
            this.f72839m = "";
            this.f72840n = 0;
            this.f72841o = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            String str = this.f72833d;
            if (str == null) {
                str = "";
            }
            parcel.writeString(str);
            parcel.writeInt(this.f72834e);
            parcel.writeInt(this.f72835f);
            String str2 = this.f72836g;
            if (str2 == null) {
                str2 = "";
            }
            parcel.writeString(str2);
            parcel.writeInt(this.f72837h);
            parcel.writeInt(this.f72838i);
            String str3 = this.f72839m;
            parcel.writeString(str3 != null ? str3 : "");
            parcel.writeInt(this.f72840n);
            parcel.writeInt(this.f72841o);
        }

        public RelievedBuySetting(Parcel parcel) {
            this.f72833d = "";
            this.f72834e = 0;
            this.f72835f = 0;
            this.f72836g = "";
            this.f72837h = 0;
            this.f72838i = 0;
            this.f72839m = "";
            this.f72840n = 0;
            this.f72841o = 0;
            this.f72833d = parcel.readString();
            this.f72834e = parcel.readInt();
            this.f72835f = parcel.readInt();
            this.f72836g = parcel.readString();
            this.f72837h = parcel.readInt();
            this.f72838i = parcel.readInt();
            this.f72839m = parcel.readString();
            this.f72840n = parcel.readInt();
            this.f72841o = parcel.readInt();
        }
    }
}
