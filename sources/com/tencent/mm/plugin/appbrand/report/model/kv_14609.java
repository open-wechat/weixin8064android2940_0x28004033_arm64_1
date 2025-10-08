package com.tencent.mm.plugin.appbrand.report.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.KV14609ReportEvent;
import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.bi;
import java.util.regex.Pattern;
import rg0.j1;

/* loaded from: classes8.dex */
public final class kv_14609 implements Parcelable {
    public static final Parcelable.Creator<kv_14609> CREATOR = new n0();
    public String A;
    public int B;
    public int C;
    public int D;
    public long E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public long f82931J;
    public int K;
    public boolean L;
    public int M;

    /* renamed from: d */
    public transient CdnLogic.WebPageProfile f82932d;

    /* renamed from: e */
    public transient QualitySession f82933e;

    /* renamed from: f */
    public final String f82934f;

    /* renamed from: g */
    public final String f82935g;

    /* renamed from: h */
    public int f82936h = 1;

    /* renamed from: i */
    public String f82937i;

    /* renamed from: m */
    public final int f82938m;

    /* renamed from: n */
    public final int f82939n;

    /* renamed from: o */
    public long f82940o;

    /* renamed from: p */
    public final boolean f82941p;

    /* renamed from: q */
    public boolean f82942q;

    /* renamed from: r */
    public boolean f82943r;

    /* renamed from: s */
    public int f82944s;

    /* renamed from: t */
    public int f82945t;

    /* renamed from: u */
    public int f82946u;

    /* renamed from: v */
    public long f82947v;

    /* renamed from: w */
    public long f82948w;

    /* renamed from: x */
    public long f82949x;

    /* renamed from: y */
    public long f82950y;

    /* renamed from: z */
    public int f82951z;

    public kv_14609(String str, int i16, int i17) {
        m2.j("MicroMsg.AppBrand.Report.kv_14609", "<init> appid:%s,oldVersion:%s,targetVersion:%s", str, Integer.valueOf(i16), Integer.valueOf(i17));
        this.f82934f = str;
        if ("@LibraryAppId".equals(str)) {
            this.f82935g = "publiclib";
            this.f82937i = null;
            this.f82941p = j1.a();
        } else {
            if (str.contains("$")) {
                String[] strArrSplit = str.split(Pattern.quote("$"));
                String str2 = strArrSplit[0];
                this.f82935g = str2;
                int length = strArrSplit.length;
                if (length == 2) {
                    String str3 = strArrSplit[1];
                    if (!x8.K0(str3)) {
                        if (str3.equals(ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE)) {
                            this.f82951z = 12;
                            this.f82937i = null;
                        } else if (str3.equals(ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE)) {
                            this.f82951z = 22;
                            this.f82937i = null;
                        } else if (str3.equals(ModulePkgInfo.PLUGIN_CODE)) {
                            this.f82951z = 6;
                            this.f82937i = null;
                        } else {
                            this.f82937i = str3;
                            this.f82951z = 4;
                        }
                    }
                } else if (length == 3) {
                    this.f82937i = strArrSplit[1];
                    if (!x8.K0(strArrSplit[2])) {
                        if (strArrSplit[2].equals(ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE)) {
                            this.f82951z = 13;
                        } else if (strArrSplit[2].equals(ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE)) {
                            this.f82951z = 23;
                        }
                    }
                }
                m2.j("MicroMsg.AppBrand.Report.kv_14609", "getModuleName modulename:%s,appid:%s,pkgtype:%s", this.f82937i, str2, Integer.valueOf(this.f82951z));
            } else {
                this.f82935g = str;
                this.f82937i = null;
            }
            this.f82941p = j1.a();
        }
        this.f82938m = i16;
        this.f82939n = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r4 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = java.lang.System.currentTimeMillis()
            r4.f82948w = r0
            long r2 = r4.f82947v
            long r0 = r0 - r2
            r4.f82940o = r0
            long r0 = com.tencent.mm.plugin.appbrand.networking.i.a()
            r4.f82931J = r0
            java.lang.String r0 = "http.proxyHost"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L26
            int r0 = r0.length()
            if (r0 != 0) goto L24
            goto L26
        L24:
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            if (r0 == 0) goto L3d
            java.lang.String r0 = "https.proxyHost"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 == 0) goto L3a
            int r0 = r0.length()
            if (r0 != 0) goto L38
            goto L3a
        L38:
            r0 = r1
            goto L3b
        L3a:
            r0 = r2
        L3b:
            if (r0 != 0) goto L3e
        L3d:
            r1 = r2
        L3e:
            r4.L = r1
            java.lang.String r0 = r4.f82935g
            int r1 = r4.M
            jc1.l.h(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.model.kv_14609.a():void");
    }

    public void b() {
        boolean z16 = x8.f182599a;
        this.f82947v = System.currentTimeMillis();
        this.M = jc1.l.f(this.f82935g, "public:download", "\u4ee3\u7801\u5305\u4e0b\u8f7d\u548c\u6821\u9a8c");
    }

    public void c() {
        m0 m0Var = new m0(this);
        if (!((vg0.c) j1.p().a()).a()) {
            m0Var.a();
            return;
        }
        KV14609ReportEvent kV14609ReportEvent = new KV14609ReportEvent();
        bi biVar = kV14609ReportEvent.f51798g;
        biVar.f212423a = this;
        biVar.f212424b = m0Var;
        kV14609ReportEvent.e();
        m0Var.a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "kv_14609{appId='" + this.f82935g + "', appstate=" + this.f82936h + ", moduleName='" + this.f82937i + "', oldVersion=" + this.f82938m + ", targetVersion=" + this.f82939n + ", spendTime=" + this.f82940o + ", canUsePatchUpdate=" + this.f82941p + ", isUpdateComplete=" + this.f82942q + ", isUpdateCompleteWithPatch=" + this.f82943r + ", fullPkgSize=" + this.f82944s + ", patchSize=" + this.f82945t + ", errcode=" + this.f82946u + ", processStartMs=" + this.f82947v + ", processEndMs=" + this.f82948w + ", gzipReadyTimeMs=" + this.f82949x + ", zstdReadyTimeMs=" + this.f82950y + ", pkgType=" + this.f82951z + ", instanceId='" + this.A + "', appType=" + this.B + ", scene=" + this.C + ", protocol=" + this.D + ", downloadFileSize=" + this.E + ", isNewDNSUsed=" + this.F + ", RequestSource_sync_type=" + this.G + ", RequestSource_is_pre_hot=" + this.H + ", RequestSource_launch_flag=" + this.I + ", weakNetType=" + this.f82931J + ", downloadComponentType=" + this.K + ", hasSystemProxy=" + this.L + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f82934f);
        parcel.writeString(this.f82935g);
        parcel.writeString(this.f82937i);
        parcel.writeInt(this.f82938m);
        parcel.writeInt(this.f82939n);
        parcel.writeLong(this.f82940o);
        parcel.writeByte(this.f82941p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f82942q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f82943r ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f82944s);
        parcel.writeInt(this.f82945t);
        parcel.writeInt(this.f82946u);
        parcel.writeLong(this.f82947v);
        parcel.writeLong(this.f82948w);
        parcel.writeString(this.A);
        parcel.writeLong(this.f82949x);
        parcel.writeLong(this.f82950y);
        parcel.writeInt(this.f82951z);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D);
        parcel.writeLong(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeLong(this.f82931J);
        parcel.writeInt(this.K);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
    }

    public kv_14609(Parcel parcel) {
        this.f82934f = parcel.readString();
        this.f82935g = parcel.readString();
        this.f82937i = parcel.readString();
        this.f82938m = parcel.readInt();
        this.f82939n = parcel.readInt();
        this.f82940o = parcel.readLong();
        this.f82941p = parcel.readByte() != 0;
        this.f82942q = parcel.readByte() != 0;
        this.f82943r = parcel.readByte() != 0;
        this.f82944s = parcel.readInt();
        this.f82945t = parcel.readInt();
        this.f82946u = parcel.readInt();
        this.f82947v = parcel.readLong();
        this.f82948w = parcel.readLong();
        this.A = parcel.readString();
        this.f82949x = parcel.readLong();
        this.f82950y = parcel.readLong();
        this.f82951z = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = parcel.readInt();
        this.E = parcel.readLong();
        this.F = parcel.readInt();
        this.G = parcel.readInt();
        this.H = parcel.readInt();
        this.I = parcel.readInt();
        this.f82931J = parcel.readLong();
        this.K = parcel.readInt();
        this.L = parcel.readByte() != 0;
    }
}
