package fk2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedList;
import java.util.Map;
import wq4.al2;
import wq4.q04;
import wq4.v72;
import xm2.ha;

/* loaded from: classes14.dex */
public abstract class o0 extends h42.d {

    /* renamed from: q */
    public static final l0 f230513q = new l0(null);

    /* renamed from: r */
    public static String f230514r = "";

    /* renamed from: s */
    public static int f230515s = 0;

    /* renamed from: t */
    public static String f230516t = "";

    /* renamed from: g */
    public final MMFragmentActivity f230517g;

    /* renamed from: h */
    public al2 f230518h;

    /* renamed from: i */
    public r53.e3 f230519i;

    /* renamed from: m */
    public final m0 f230520m;

    /* renamed from: n */
    public final long f230521n;

    /* renamed from: o */
    public final fn2.m0 f230522o;

    /* renamed from: p */
    public boolean f230523p;

    public o0(MMFragmentActivity activity, al2 contextObj) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230517g = activity;
        this.f230518h = contextObj;
        this.f230521n = 1277L;
        this.f230522o = new fn2.m0(contextObj);
        ((ib0.o) ((jb0.w) bv4.n0.c(jb0.w.class))).getClass();
        if (!com.tencent.mm.plugin.vlog.model.e0.f165514a) {
            com.tencent.mm.plugin.vlog.model.e0.f165514a = true;
            ah0.v.J(null, new com.tencent.mm.plugin.vlog.model.d0(activity));
        }
        this.f230520m = new m0();
        this.f230519i = new k0(this);
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        q3VarGa.f183701f.x(this.f230519i);
        this.f230523p = true;
    }

    public LinkedList A0() {
        return new LinkedList();
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return event instanceof g42.f;
    }

    @Override // h42.d
    public void n0(h42.a event) {
        String str;
        FeedData feedData;
        String description;
        FeedData feedData2;
        String nickName;
        q04 q04VarE;
        q04 q04VarE2;
        v72 v72VarF;
        String string;
        v72 v72VarF2;
        v72 v72VarF3;
        String path;
        String strM;
        String strM2;
        FinderMediaReportObject finderMediaReportObject;
        FinderMediaReportObject finderMediaReportObject2;
        int i16;
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f230518h.getInteger(5) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedFlowReporter", "[onEventHappen] invalid scene", null);
        }
        if (event instanceof g42.f) {
            g42.f fVar = (g42.f) event;
            fn2.m0 m0Var = this.f230522o;
            long j16 = event.f258916a;
            long integer = 0;
            int i17 = fVar.f236016d;
            switch (i17) {
                case 1:
                    ql3.f.INSTANCE.idkeyStat(this.f230521n, 1L, 1L, false);
                    m0Var.z(new b74.b(fVar.f236022j, j16));
                    break;
                case 2:
                    ql3.f.INSTANCE.idkeyStat(this.f230521n, 2L, 1L, false);
                    m0Var.y(new b74.b(fVar.f236022j, j16));
                    break;
                case 3:
                    long j17 = fVar.f236022j;
                    long j18 = fVar.f236020h;
                    long j19 = fVar.f236021i;
                    Object obj = event.f258918c;
                    b74.q qVar = obj instanceof b74.q ? (b74.q) obj : null;
                    m0Var.u(new b74.q(j17, j18, j19, qVar != null ? qVar.f12995e : 0L, j16));
                    break;
                case 4:
                    ql3.f.INSTANCE.idkeyStat(this.f230521n, 0L, 1L, false);
                    long j26 = fVar.f236022j;
                    oe2.s4 s4Var = fVar.f236019g;
                    String str2 = (s4Var == null || (strM = s4Var.m()) == null) ? "" : strM;
                    oe2.s4 s4Var2 = fVar.f236019g;
                    String str3 = (s4Var2 == null || (path = s4Var2.getPath()) == null) ? "" : path;
                    oe2.s4 s4Var3 = fVar.f236019g;
                    float integer2 = (s4Var3 == null || (v72VarF3 = s4Var3.f()) == null) ? 0.0f : v72VarF3.getInteger(6);
                    oe2.s4 s4Var4 = fVar.f236019g;
                    float integer3 = (s4Var4 == null || (v72VarF2 = s4Var4.f()) == null) ? 0.0f : v72VarF2.getInteger(7);
                    oe2.s4 s4Var5 = fVar.f236019g;
                    String str4 = (s4Var5 == null || (v72VarF = s4Var5.f()) == null || (string = v72VarF.getString(3)) == null) ? "" : string;
                    oe2.s4 s4Var6 = fVar.f236019g;
                    long integer4 = (s4Var6 == null || (q04VarE2 = s4Var6.e()) == null) ? 0L : q04VarE2.getInteger(3);
                    oe2.s4 s4Var7 = fVar.f236019g;
                    if (s4Var7 != null && (q04VarE = s4Var7.e()) != null) {
                        integer = q04VarE.getInteger(7);
                    }
                    long j27 = integer;
                    int i18 = fVar.f236025m;
                    int i19 = fVar.B;
                    ha haVar = fVar.f236017e;
                    String str5 = (haVar == null || (feedData2 = haVar.f424940f) == null || (nickName = feedData2.getNickName()) == null) ? "-1" : nickName;
                    ha haVar2 = fVar.f236017e;
                    String str6 = (haVar2 == null || (feedData = haVar2.f424940f) == null || (description = feedData.getDescription()) == null) ? "-1" : description;
                    int i26 = fVar.f236031s;
                    Object obj2 = event.f258918c;
                    boolean z16 = obj2 instanceof b74.d;
                    b74.d dVar = z16 ? (b74.d) obj2 : null;
                    int i27 = dVar != null ? dVar.f12975o : 0;
                    b74.d dVar2 = z16 ? (b74.d) obj2 : null;
                    m0Var.A(new b74.d(j26, str2, str3, integer2, integer3, str4, integer4, j27, i18, i19, str5, str6, i26, i27, (dVar2 == null || (str = dVar2.f12976p) == null) ? "" : str, event.f258916a));
                    break;
                case 5:
                    m0Var.D(new b74.b(fVar.f236022j, j16));
                    break;
                case 6:
                    ql3.f.INSTANCE.idkeyStat(this.f230521n, 3L, 1L, false);
                    long j28 = fVar.f236022j;
                    oe2.s4 s4Var8 = fVar.f236019g;
                    m0Var.B(new b74.n(j28, (s4Var8 == null || (strM2 = s4Var8.m()) == null) ? "" : strM2, fVar.f236034v, event.f258916a));
                    break;
                case 7:
                    m0Var.r(new b74.k(fVar.f236022j, j16, fVar.f236020h, fVar.f236021i));
                    break;
                case 8:
                    m0Var.n(new b74.g(fVar.f236022j, fVar.f236020h, fVar.f236021i, j16));
                    break;
                case 9:
                    m0Var.C(new b74.e(fVar.f236022j, j16, fVar.A));
                    break;
                case 10:
                    long j29 = fVar.f236022j;
                    m0Var.getClass();
                    fn2.d0 d0Var = (fn2.d0) m0Var.f232146d.get(Long.valueOf(j29));
                    if (d0Var != null) {
                        d0Var.f232018o0 = 1;
                        break;
                    }
                    break;
                case 11:
                    m0Var.s(new b74.l(fVar.f236022j, j16, fVar.f236034v));
                    break;
                case 12:
                    long j36 = fVar.f236022j;
                    q04 q04Var = fVar.f236018f;
                    m0Var.p(new b74.j(j36, j16, (q04Var == null || (finderMediaReportObject = (FinderMediaReportObject) q04Var.getCustom(68)) == null) ? 0 : finderMediaReportObject.getPlayDecoderType(), fVar.f236032t));
                    break;
                case 13:
                    long j37 = fVar.f236022j;
                    long j38 = fVar.f236020h;
                    long j39 = fVar.f236021i;
                    m0Var.getClass();
                    fn2.d0 d0Var2 = (fn2.d0) m0Var.f232146d.get(Long.valueOf(j37));
                    if (d0Var2 != null && d0Var2.U == 0) {
                        d0Var2.U = j38 + j39;
                        break;
                    }
                    break;
                case 14:
                    m0Var.m(new b74.f(fVar.f236022j, fVar.f236029q, j16));
                    break;
                case 15:
                    b74.r.a(m0Var, new b74.h(fVar.f236022j, fVar.f236028p, fVar.f236029q, j16), null, 2, null);
                    break;
                case 16:
                    b74.r.b(m0Var, new b74.b(fVar.f236022j, j16), null, 2, null);
                    break;
                case 17:
                    long j46 = fVar.f236022j;
                    m0Var.getClass();
                    fn2.d0 d0Var3 = (fn2.d0) m0Var.f232146d.get(Long.valueOf(j46));
                    if (d0Var3 != null) {
                        d0Var3.f232022q0 = 1;
                        break;
                    }
                    break;
                case 18:
                    m0Var.t(new b74.m(fVar.f236022j, fVar.f236030r, j16));
                    break;
                case 19:
                    long j47 = fVar.f236022j;
                    q04 q04Var2 = fVar.f236018f;
                    m0Var.q(new b74.j(j47, j16, (q04Var2 == null || (finderMediaReportObject2 = (FinderMediaReportObject) q04Var2.getCustom(68)) == null) ? 0 : finderMediaReportObject2.getPlayDecoderType(), fVar.f236032t));
                    break;
                case 20:
                    m0Var.v(new b74.o(fVar.f236022j, fVar.f236033u, j16));
                    break;
                case 21:
                    long j48 = fVar.f236022j;
                    int i28 = fVar.f236036x;
                    int i29 = fVar.f236038z;
                    int i36 = fVar.f236037y;
                    m0Var.getClass();
                    fn2.d0 d0Var4 = (fn2.d0) m0Var.f232146d.get(Long.valueOf(j48));
                    if (d0Var4 != null) {
                        long j49 = d0Var4.f231990a0 + 1;
                        d0Var4.f231990a0 = j49;
                        d0Var4.f231992b0 += i36;
                        d0Var4.f231994c0 += i29;
                        float f16 = j49 - 1;
                        float f17 = j49;
                        d0Var4.f231996d0 = ((d0Var4.f231996d0 * f16) + i36) / f17;
                        d0Var4.f231998e0 = ((d0Var4.f231998e0 * f16) + i29) / f17;
                        if (i28 - i36 > 2) {
                            i16 = 1;
                            d0Var4.f232000f0++;
                        } else {
                            i16 = 1;
                        }
                        if (i28 - i29 > 2) {
                            d0Var4.f232002g0 += i16;
                        }
                        d0Var4.f232004h0 = d0Var4.f232000f0 / f17;
                        d0Var4.f232006i0 = d0Var4.f232002g0 / f17;
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderVideoPlayReporter", "videoFPS: " + i28 + " staticSeconds: " + d0Var4.f231990a0 + " decodeFps: " + d0Var4.f231996d0 + " renderFps: " + d0Var4.f231998e0 + " playDecodeStuckCount: " + d0Var4.f232000f0 + " playRenderStuckCount: " + d0Var4.f232002g0, null);
                        break;
                    }
                    break;
                default:
                    switch (i17) {
                        case 29:
                            m0Var.w(new b74.p(fVar.f236022j, fVar.f236032t, j16));
                            break;
                        case 30:
                            m0Var.o(new b74.i(fVar.f236022j, j16));
                            break;
                        case 31:
                            long j56 = fVar.f236022j;
                            Object obj3 = event.f258918c;
                            b74.c cVar = obj3 instanceof b74.c ? (b74.c) obj3 : null;
                            int i37 = cVar != null ? cVar.f12962c : 0;
                            m0Var.getClass();
                            fn2.d0 d0Var5 = (fn2.d0) m0Var.f232146d.get(Long.valueOf(j56));
                            if (d0Var5 != null) {
                                if (i37 == 1) {
                                    d0Var5.N0 = 1;
                                } else if (i37 == 2) {
                                    d0Var5.O0 = 1;
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderVideoPlayReporter", m0Var.f("onActionMiniView", d0Var5) + " action:" + i37, null);
                                break;
                            }
                            break;
                    }
            }
        }
    }

    @Override // h42.d
    public void o0() {
        fn2.m0 m0Var = this.f230522o;
        for (Map.Entry entry : m0Var.f232146d.entrySet()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderVideoPlayReporter", m0Var.f("syncNotifyNotReportItem", (fn2.d0) entry.getValue()), null);
            m0Var.k((fn2.d0) entry.getValue());
            f73.a1 a1Var = m0Var.f232151i;
            if (a1Var != null) {
                a1Var.g((fn2.d0) entry.getValue());
            }
        }
        ah0.v.N("FinderReporterThread", new n0(this));
    }

    public void r0(i8 i8Var, com.tencent.mm.storage.p3 p3Var, boolean z16, s53.d0 d0Var) {
    }

    public final MMFragmentActivity s0() {
        return this.f230517g;
    }

    public final al2 t0() {
        return this.f230518h;
    }

    public final fn2.m0 u0() {
        return this.f230522o;
    }

    public final boolean v0() {
        return this.f230523p;
    }

    public void x0() {
        this.f230523p = false;
    }

    public final void y0(al2 contextObj) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230518h = contextObj;
        fn2.m0 m0Var = this.f230522o;
        m0Var.getClass();
        m0Var.f232143a = contextObj;
    }

    public void z0() {
        this.f230523p = true;
    }
}
