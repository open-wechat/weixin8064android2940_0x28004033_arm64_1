package aw0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.mmdata.rpt.PreloadVideoInfoStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z7;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9938a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9939b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9940c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9941d;

    /* renamed from: e, reason: collision with root package name */
    public String f9942e;

    /* renamed from: f, reason: collision with root package name */
    public String f9943f;

    /* renamed from: g, reason: collision with root package name */
    public String f9944g;

    /* renamed from: h, reason: collision with root package name */
    public dm.n f9945h;

    /* renamed from: i, reason: collision with root package name */
    public long f9946i;

    /* renamed from: j, reason: collision with root package name */
    public long f9947j;

    /* renamed from: k, reason: collision with root package name */
    public long f9948k;

    /* renamed from: l, reason: collision with root package name */
    public int f9949l;

    /* renamed from: m, reason: collision with root package name */
    public String f9950m;

    /* renamed from: n, reason: collision with root package name */
    public long f9951n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9952o;

    /* renamed from: p, reason: collision with root package name */
    public fs4.o f9953p;

    /* renamed from: r, reason: collision with root package name */
    public s0 f9955r;

    /* renamed from: q, reason: collision with root package name */
    public int f9954q = 0;

    /* renamed from: s, reason: collision with root package name */
    public final dm.j f9956s = new q0(this);

    /* renamed from: t, reason: collision with root package name */
    public final dm.k f9957t = new r0(this);

    public t0(long j16, String str) {
        this.f9938a = false;
        this.f9939b = j16;
        this.f9940c = str;
        this.f9938a = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x02d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            Method dump skipped, instructions count: 840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aw0.t0.a():boolean");
    }

    public int b(s0 s0Var) {
        this.f9955r = s0Var;
        try {
            if (a()) {
                return 0;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetScenePreloadVideoFake", e16, "", new Object[0]);
        }
        this.f9955r = null;
        return -1;
    }

    public String c() {
        if (!this.f9938a) {
            return this.f9941d;
        }
        return this.f9939b + "";
    }

    public final void d(String str, dm.g gVar) {
        int i16;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f9946i);
        stringBuffer.append(",");
        stringBuffer.append(this.f9947j);
        stringBuffer.append(",");
        stringBuffer.append(this.f9948k);
        stringBuffer.append(",");
        stringBuffer.append(this.f9950m);
        stringBuffer.append(",");
        stringBuffer.append(this.f9949l);
        stringBuffer.append(",");
        try {
            i16 = (int) ((this.f9948k / 1024) / (this.f9947j - this.f9946i));
        } catch (Exception unused) {
            i16 = 0;
        }
        stringBuffer.append(i16);
        stringBuffer.append(",0,");
        stringBuffer.append(str);
        stringBuffer.append(",");
        stringBuffer.append(this.f9945h.A1);
        stringBuffer.append(",");
        stringBuffer.append(this.f9945h.f214981z1);
        stringBuffer.append(",");
        stringBuffer.append(this.f9945h.B1);
        stringBuffer.append(",");
        stringBuffer.append(this.f9945h.field_fileId);
        stringBuffer.append(",");
        stringBuffer.append(this.f9945h.D1);
        stringBuffer.append(",");
        stringBuffer.append(xa4.c.a(this.f9945h.H1));
        stringBuffer.append(gVar.f214925c);
        CdnLogic.SNSVideoProfile sNSVideoProfile = gVar.f214936n;
        stringBuffer.append(sNSVideoProfile != null ? sNSVideoProfile.experimentalGroupID : 0);
        new PreloadVideoInfoStruct(stringBuffer.toString()).k();
    }

    public void e() {
        int iT;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "%d stop preload video[%s]", Integer.valueOf(hashCode()), this.f9942e);
        if (!x8.K0(this.f9942e)) {
            dm.g gVar = new dm.g();
            xv.z zVar = (xv.z) bv4.n0.c(xv.z.class);
            String str = this.f9942e;
            ((wv.l) zVar).getClass();
            hu0.w1 w1VarMa = hu0.c3.Ma();
            dm.l lVar = (dm.l) ((ConcurrentHashMap) w1VarMa.f265158s).remove(str);
            if (lVar != null) {
                iT = hu0.c3.Ka().t(str, gVar);
                ql3.f.INSTANCE.c(10769, -10002, Integer.valueOf(lVar.field_fileType), Long.valueOf(System.currentTimeMillis() - lVar.field_startTime));
            } else {
                iT = 0;
            }
            ((HashMap) w1VarMa.f265157r).remove(str);
            ((HashMap) w1VarMa.f265159t).remove(str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportService", "summersafecdn cdntra cancelRecvTask mediaid:%s mapremove:%s engine ret:%d", str, lVar, Integer.valueOf(iT));
            this.f9947j = x8.i1();
            this.f9948k = g(this.f9943f, (int) gVar.field_recvedBytes, false);
            d(gVar.a(), gVar);
        }
        this.f9955r = null;
    }

    public final void f(String str, int i16, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "%d update finish video [%s] [%d] [%s]", Integer.valueOf(hashCode()), str, Integer.valueOf(i16), str2);
        if (b3.g(str) != null) {
            b3.O(str, i16);
            if (x8.K0(str2)) {
                return;
            }
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, str, false);
            if (x8.K0(str2) || i16 <= 0 || x8.K0(strCb) || !w6.k(strCb)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetScenePreloadVideoFake", "insert media duplication but args is error.[%d, %s, %s]", Integer.valueOf(i16), str2, strCb);
            } else {
                ((z7) ((u40.o0) ((v40.b0) bv4.n0.c(v40.b0.class))).aa()).i(str2, i16, strCb);
            }
        }
    }

    public final int g(String str, int i16, boolean z16) {
        t2 t2VarG = b3.g(str);
        if (t2VarG == null) {
            return i16;
        }
        int i17 = t2VarG.I;
        if (z16) {
            t2VarG.I = i16;
        } else {
            t2VarG.I = i17 + i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetScenePreloadVideoFake", "update video info[%s] preload[%d %d %d] isFinish[%b] ", str, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(t2VarG.I), Boolean.valueOf(z16));
        t2VarG.f9974k = x8.i1();
        t2VarG.U = 1025;
        b3.R(t2VarG);
        if (z16) {
            i16 -= i17;
        }
        if (i16 < 0) {
            return 0;
        }
        return i16;
    }

    public t0(dm.n nVar, String str) {
        this.f9938a = false;
        this.f9945h = nVar;
        this.f9941d = str;
        this.f9938a = false;
    }
}
