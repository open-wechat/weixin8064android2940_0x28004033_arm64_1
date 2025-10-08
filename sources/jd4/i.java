package jd4;

import com.google.android.gms.common.internal.ImagesContract;
import com.tencent.mm.autogen.mmdata.rpt.VoipProfilerReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import ph5.z;
import rd5.t0;
import wk5.h0;
import wk5.i0;
import yc4.v;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: b */
    public int f279397b;

    /* renamed from: c */
    public int f279398c;

    /* renamed from: e */
    public long f279400e;

    /* renamed from: f */
    public long f279401f;

    /* renamed from: g */
    public long f279402g;

    /* renamed from: i */
    public int f279404i;

    /* renamed from: j */
    public int f279405j;

    /* renamed from: l */
    public int f279407l;

    /* renamed from: m */
    public int f279408m;

    /* renamed from: n */
    public long f279409n;

    /* renamed from: o */
    public long f279410o;

    /* renamed from: p */
    public long f279411p;

    /* renamed from: q */
    public boolean f279412q;

    /* renamed from: r */
    public long f279413r;

    /* renamed from: t */
    public ae0.a f279415t;

    /* renamed from: a */
    public final int[] f279396a = new int[2];

    /* renamed from: d */
    public final HashMap f279399d = new HashMap();

    /* renamed from: h */
    public final int[] f279403h = new int[2];

    /* renamed from: k */
    public final int[] f279406k = new int[2];

    /* renamed from: s */
    public final oh5.g f279414s = oh5.h.b(oh5.i.f319905f, h.f279395d);

    public i() {
        ((t0) t0.f344539d).h(new f(this), "getGpuInfo");
    }

    public final void a() throws JSONException {
        VoipProfilerReportStruct voipProfilerReportStruct = new VoipProfilerReportStruct();
        id4.b bVarAa = v.aa();
        if (bVarAa == null) {
            return;
        }
        long j16 = bVarAa.f269437q;
        oh5.g gVar = this.f279414s;
        if (j16 == 0) {
            m2.e("MicroMsg.VoIPProfileReport", "error report while init time is null", null);
            ((nd4.i) gVar.getValue()).b();
            return;
        }
        boolean z16 = x8.f182599a;
        voipProfilerReportStruct.f58880d = (int) (System.currentTimeMillis() - j16);
        HashMap map = this.f279399d;
        voipProfilerReportStruct.f58881e = Math.max(100 - (map.size() * 20), 0);
        int[] iArr = this.f279396a;
        voipProfilerReportStruct.f58882f = z.Z(iArr);
        voipProfilerReportStruct.f58883g = z.I(iArr);
        voipProfilerReportStruct.f58885i = this.f279397b;
        int[] iArr2 = this.f279403h;
        voipProfilerReportStruct.f58886j = z.Z(iArr2);
        voipProfilerReportStruct.f58887k = z.I(iArr2);
        voipProfilerReportStruct.f58889m = this.f279404i;
        int[] iArr3 = this.f279406k;
        voipProfilerReportStruct.f58890n = z.Z(iArr3);
        voipProfilerReportStruct.f58891o = z.I(iArr3);
        voipProfilerReportStruct.f58892p = this.f279407l;
        kd4.b bVar = (kd4.b) map.get("EncoderLackFrame");
        voipProfilerReportStruct.f58884h = bVar != null ? bVar.c().f288548a : 0;
        kd4.b bVar2 = (kd4.b) map.get("LocalRenderLackFrame");
        voipProfilerReportStruct.f58888l = bVar2 != null ? bVar2.c().f288548a : 0;
        kd4.b bVar3 = (kd4.b) map.get("RemoteRenderLackFrame");
        voipProfilerReportStruct.f58893q = bVar3 != null ? bVar3.c().f288548a : 0;
        voipProfilerReportStruct.f58895s = (int) this.f279400e;
        voipProfilerReportStruct.f58894r = (int) this.f279402g;
        voipProfilerReportStruct.f58896t = (int) this.f279401f;
        if (this.f279412q) {
            voipProfilerReportStruct.f58897u = (int) this.f279409n;
            voipProfilerReportStruct.f58898v = (int) this.f279410o;
            voipProfilerReportStruct.f58899w = (int) this.f279411p;
        }
        nd4.e eVarB = ((nd4.i) gVar.getValue()).b();
        Integer numG = h0.g(eVarB.f310407f);
        voipProfilerReportStruct.f58900x = numG != null ? numG.intValue() : 0;
        voipProfilerReportStruct.f58902z = voipProfilerReportStruct.b("CpuLoadInfo", eVarB.f310408g, true);
        String string = eVarB.f310404c.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        voipProfilerReportStruct.f58901y = voipProfilerReportStruct.b("PhoneTemprateInfo", i0.r(string, ",", ";", false), true);
        String string2 = eVarB.f310403b.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        voipProfilerReportStruct.A = voipProfilerReportStruct.b("CpuTemprateInfo", i0.r(string2, ",", ";", false), true);
        String string3 = eVarB.f310402a.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        voipProfilerReportStruct.B = voipProfilerReportStruct.b("BatteryTemprateInfo", i0.r(string3, ",", ";", false), true);
        voipProfilerReportStruct.k();
    }

    public final String b() {
        lf0.g gVar = new lf0.g();
        gVar.p("gl", this.f279409n);
        gVar.p("gfx", this.f279411p);
        gVar.p("egl", this.f279410o);
        gVar.o("cpuload", 0);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String c() {
        lf0.g gVar = new lf0.g();
        gVar.o("encodeFirst", (int) this.f279402g);
        gVar.o("localFirst", (int) this.f279400e);
        gVar.o("remoteFirst", (int) this.f279401f);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final String d() {
        lf0.g gVar = new lf0.g();
        HashMap map = this.f279399d;
        kd4.b bVar = (kd4.b) map.get("LocalRenderLackFrame");
        gVar.o(ImagesContract.LOCAL, bVar != null ? bVar.c().f288548a : 0);
        kd4.b bVar2 = (kd4.b) map.get("RemoteRenderLackFrame");
        gVar.o("remote", bVar2 != null ? bVar2.c().f288548a : 0);
        kd4.b bVar3 = (kd4.b) map.get("EncoderLackFrame");
        gVar.o("encode", bVar3 != null ? bVar3.c().f288548a : 0);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i0.r(string, ",", ";", false);
    }

    public final void e(int i16, boolean z16) {
        HashMap map = this.f279399d;
        if (z16) {
            int[] iArr = this.f279403h;
            int I = z.I(iArr);
            if (i16 < I || I == 0) {
                iArr[0] = i16;
            }
            if (i16 > z.Z(iArr)) {
                iArr[1] = i16;
            }
            int i17 = this.f279404i + i16;
            this.f279404i = i17;
            this.f279404i = i17 / 2;
            if (this.f279405j - i16 > 5) {
                long j16 = v.aa().f269437q;
                if (j16 != 0) {
                    kd4.b bVar = (kd4.b) map.get("LocalRenderLackFrame");
                    if (bVar == null) {
                        bVar = new kd4.b();
                    }
                    bVar.f288537a = "LocalRenderLackFrame";
                    boolean z17 = x8.f182599a;
                    bVar.d(System.currentTimeMillis() - j16);
                    bVar.b();
                    map.put("LocalRenderLackFrame", bVar);
                    m2.j("MicroMsg.VoIPProfileReport", "local render frame lack", null);
                }
            }
            this.f279405j = i16;
            return;
        }
        int[] iArr2 = this.f279406k;
        int I2 = z.I(iArr2);
        if (i16 < I2 || I2 == 0) {
            iArr2[0] = i16;
        }
        if (i16 > z.Z(iArr2)) {
            iArr2[1] = i16;
        }
        int i18 = this.f279407l + i16;
        this.f279407l = i18;
        this.f279407l = i18 / 2;
        if (this.f279408m - i16 > 5) {
            long j17 = v.aa().f269437q;
            if (j17 != 0) {
                kd4.b bVar2 = (kd4.b) map.get("RemoteRenderLackFrame");
                if (bVar2 == null) {
                    bVar2 = new kd4.b();
                }
                bVar2.f288537a = "RemoteRenderLackFrame";
                boolean z18 = x8.f182599a;
                bVar2.d(System.currentTimeMillis() - j17);
                bVar2.b();
                map.put("RemoteRenderLackFrame", bVar2);
                m2.j("MicroMsg.VoIPProfileReport", "remote render frame lack", null);
            }
        }
        this.f279408m = i16;
    }
}
