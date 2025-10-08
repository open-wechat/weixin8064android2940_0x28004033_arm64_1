package ls0;

import com.tencent.maas.MJMaasCore;
import com.tencent.maas.camstudio.MJCDNBridgeService;
import com.tencent.maas.export.MJExportManager;
import com.tencent.maas.instamovie.MJResourceItem;
import com.tencent.maas.instamovie.MJResourcePreloader;
import com.tencent.maas.instamovie.MJResourceUsageDesc;
import com.tencent.maas.model.MJModelInfo;
import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingUseMediumSegmentModel;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g5 {

    /* renamed from: a */
    public static final g5 f299614a = new g5();

    /* renamed from: b */
    public static final float f299615b;

    /* renamed from: c */
    public static final float f299616c;

    /* renamed from: d */
    public static volatile x2 f299617d;

    /* renamed from: e */
    public static volatile kotlinx.coroutines.q2 f299618e;

    /* renamed from: f */
    public static final oh5.g f299619f;

    /* renamed from: g */
    public static volatile boolean f299620g;

    /* renamed from: h */
    public static final String f299621h;

    /* renamed from: i */
    public static final String f299622i;

    /* renamed from: j */
    public static final String f299623j;

    /* renamed from: k */
    public static final oh5.g f299624k;

    /* renamed from: l */
    public static final kotlinx.coroutines.x0 f299625l;

    /* renamed from: m */
    public static kotlinx.coroutines.q2 f299626m;

    /* renamed from: n */
    public static kotlinx.coroutines.q2 f299627n;

    /* renamed from: o */
    public static volatile boolean f299628o;

    /* renamed from: p */
    public static final MJMaasCore.TemplateServiceProvider f299629p;

    /* renamed from: q */
    public static volatile MJMaasCore.TemplateServiceProvider f299630q;

    /* renamed from: r */
    public static volatile MJResourcePreloader f299631r;

    /* renamed from: s */
    public static volatile zj0.p0 f299632s;

    /* renamed from: t */
    public static volatile int f299633t;

    /* renamed from: u */
    public static final oh5.g f299634u;

    /* renamed from: v */
    public static MJCDNBridgeService f299635v;

    /* renamed from: w */
    public static defpackage.p f299636w;

    /* renamed from: x */
    public static final oh5.g f299637x;

    static {
        ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).sa();
        wm4.v2 v2Var = (wm4.v2) ((lc0.s) bv4.n0.c(lc0.s.class));
        com.tencent.mm.sdk.platformtools.r4 r4VarFa = v2Var.fa();
        wm4.p3 p3Var = wm4.p3.f393888a;
        f299615b = r4VarFa.k("cpu_score");
        f299616c = v2Var.fa().k("gpu_score");
        f299617d = x2.f300151d;
        f299619f = oh5.h.a(d5.f299522d);
        String strE = vj0.b.e();
        f299621h = strE;
        f299622i = String.valueOf(com.tencent.mm.vfs.w6.i(strE + "Maas/Cache", true));
        f299623j = com.tencent.mm.vfs.q7.b("MaasClipBundle");
        f299624k = oh5.h.a(o4.f299884d);
        f299625l = kotlinx.coroutines.y0.b();
        f299629p = e5.f299542a;
        f299634u = oh5.h.a(i4.f299685d);
        f299637x = oh5.h.a(j4.f299715d);
    }

    public static final ArrayList a(g5 g5Var) {
        g5Var.getClass();
        List<String> listK = ph5.c0.k("MODEL_FACE_DETECT", "MODEL_FACE_ALIGNMENT", "MODEL_PORTRAITSEGMENT", "MODEL_FACE3D_XBIN", "MODEL_FACE_OCCULASIONSEG", "MODEL_HAND", "MODEL_FACE_PARSING", "MODEL_PORTRAITSEGMENT_MINI", "MODEL_FACEATTR", "MODEL_SKINSEGMENT", "MODEL_HAIRSEGMENT", "MODEL_SODSEGMENT", "MODEL_HEADSEGMENT", "MODEL_FACE3D_BFM_XBIN", "MODEL_FACE_RECONSTRUCTION", "MODEL_PET_ALIGNMENT", "MODEL_BODY_POSE", "MODEL_DIRT_DET", "MODEL_VGPT_DET", "MODEL_VGPT_SEG", "MODEL_VGPT_SOT", "MODEL_GAN_BEAUTY", "MODEL_SKINSEGMENT_LARGE");
        if (((oy1.e) f299614a.p()).Ta(new RepairerConfigShootComposingUseMediumSegmentModel()) == 1) {
            listK.add("MODEL_PORTRAITSEGMENT_MEDIUM");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "Use medium segment model for cam.", null);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : listK) {
            wm4.a3 a3Var = wm4.a3.f393682a;
            String strF = a3Var.f(str);
            if (strF != null) {
                arrayList.add(new MJModelInfo(str, strF, a3Var.g(str)));
            }
        }
        return arrayList;
    }

    public static final void b(g5 g5Var, boolean z16, boolean z17) {
        g5Var.getClass();
        if (!(f299617d == x2.f300153f)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (z16) {
            g5Var.w();
        }
        if (!g5Var.m() || f299633t <= 0) {
            g5Var.z(x2.f300154g);
            f299618e = kotlinx.coroutines.l.d(f299625l, null, null, new h4(z17, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "doRelease: maasCoreUsageCount=" + f299633t + ", skip release", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(ls0.g5 r16, kotlin.coroutines.Continuation r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.c(ls0.g5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void d(g5 g5Var) {
        g5Var.getClass();
        kotlinx.coroutines.l.f(null, new b5(new f5(null), null), 1, null);
    }

    public static void s(g5 g5Var, boolean z16, di5.a aVar, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        kotlinx.coroutines.l.d(g5Var.r(), null, null, new n4(z17, z16, aVar, null), 3, null);
    }

    public static void x(g5 g5Var, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        g5Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "release - start release", null);
        kotlinx.coroutines.l.d(g5Var.r(), null, null, new p4(z16, z17, null), 3, null);
    }

    public final void A(List templateList, List musicList) {
        kotlin.jvm.internal.o.g(templateList, "templateList");
        kotlin.jvm.internal.o.g(musicList, "musicList");
        MJResourcePreloader mJResourcePreloader = f299631r;
        if (mJResourcePreloader != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(templateList, 10));
            Iterator it = templateList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new MJResourceItem((String) it.next(), ""));
            }
            arrayList.addAll(arrayList2);
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(musicList, 10));
            Iterator it5 = musicList.iterator();
            while (it5.hasNext()) {
                arrayList3.add(new MJResourceItem("", (String) it5.next()));
            }
            arrayList.addAll(arrayList3);
            mJResourcePreloader.d(new MJResourceUsageDesc(arrayList));
        }
    }

    public final Object e(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "awaitInit", null);
        Object objG = kotlinx.coroutines.l.g(r().getF7257e(), new y2(null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    public final Object f(Continuation continuation) {
        boolean z16 = rg0.j1.b().f345558p;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        boolean zN = rg0.j1.b().n();
        boolean zS = rg0.m.s();
        if (!zN || zS) {
            throw new nt0.c();
        }
        final th5.n nVar = new th5.n(uh5.f.b(continuation));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        new IListener<CoreAccountInitializationNotifiedEvent>(b0Var) { // from class: com.tencent.mm.mj_template.maas.MaasManager$awaitInitForAccount$2$1
            {
                this.__eventId = 19430116;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CoreAccountInitializationNotifiedEvent event = (CoreAccountInitializationNotifiedEvent) iEvent;
                o.g(event, "event");
                dead();
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(f0.f319900a));
                return false;
            }
        }.alive();
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    public final Object g(Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "awaitRelease", null);
        Object objG = kotlinx.coroutines.l.g(r().getF7257e(), new a3(null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r6, long r7, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof ls0.b3
            if (r0 == 0) goto L13
            r0 = r9
            ls0.b3 r0 = (ls0.b3) r0
            int r1 = r0.f299459h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299459h = r1
            goto L18
        L13:
            ls0.b3 r0 = new ls0.b3
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f299457f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299459h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.f299455d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L74
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            long r7 = r0.f299456e
            java.lang.Object r6 = r0.f299455d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L50
        L40:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.f299455d = r6
            r0.f299456e = r7
            r0.f299459h = r4
            java.lang.Object r9 = r5.e(r0)
            if (r9 != r1) goto L50
            return r1
        L50:
            r0.f299455d = r6
            r0.f299456e = r7
            r0.f299459h = r3
            th5.n r9 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r9.<init>(r0)
            ls0.g5 r0 = ls0.g5.f299614a
            com.tencent.maas.MJMaasCore r0 = r0.q()
            ls0.c3 r2 = new ls0.c3
            r2.<init>(r6, r7, r9)
            r0.o(r6, r7, r2)
            java.lang.Object r9 = r9.a()
            if (r9 != r1) goto L74
            return r1
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.h(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof ls0.e3
            if (r0 == 0) goto L13
            r0 = r9
            ls0.e3 r0 = (ls0.e3) r0
            int r1 = r0.f299541g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299541g = r1
            goto L18
        L13:
            ls0.e3 r0 = new ls0.e3
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f299539e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299541g
            r3 = 2
            java.lang.String r4 = "MicroMsg.MaasManager"
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L41
            if (r2 == r6) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r0 = r0.f299538d
            ls0.g5 r0 = (ls0.g5) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L84
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            java.lang.Object r2 = r0.f299538d
            ls0.g5 r2 = (ls0.g5) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L50
        L41:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.f299538d = r8
            r0.f299541g = r6
            java.lang.Object r9 = r8.e(r0)
            if (r9 != r1) goto L4f
            return r1
        L4f:
            r2 = r8
        L50:
            boolean r9 = r2.t()
            if (r9 != 0) goto L5c
            java.lang.String r9 = "createMJMoviePlayer failed, not initialized"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r9, r5)
            return r5
        L5c:
            kotlinx.coroutines.q2 r9 = ls0.g5.f299627n
            r7 = 0
            if (r9 == 0) goto L6a
            kotlinx.coroutines.a r9 = (kotlinx.coroutines.a) r9
            boolean r9 = r9.a()
            if (r9 != r6) goto L6a
            goto L6b
        L6a:
            r6 = r7
        L6b:
            if (r6 == 0) goto L85
            java.lang.String r9 = "createMJMoviePlayer: await last player release"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r5)
            kotlinx.coroutines.q2 r9 = ls0.g5.f299627n
            if (r9 == 0) goto L85
            r0.f299538d = r2
            r0.f299541g = r3
            kotlinx.coroutines.b3 r9 = (kotlinx.coroutines.b3) r9
            java.lang.Object r9 = r9.S(r0)
            if (r9 != r1) goto L83
            return r1
        L83:
            r0 = r2
        L84:
            r2 = r0
        L85:
            java.lang.String r9 = "createMJMoviePlayer: start"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r5)
            com.tencent.maas.MJMaasCore r9 = r2.q()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            com.tencent.maas.instamovie.MJMoviePlayer r9 = r9.j(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(kotlinx.coroutines.x0 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ls0.f3
            if (r0 == 0) goto L13
            r0 = r6
            ls0.f3 r0 = (ls0.f3) r0
            int r1 = r0.f299577h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299577h = r1
            goto L18
        L13:
            ls0.f3 r0 = new ls0.f3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f299575f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299577h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.f299574e
            kotlinx.coroutines.x0 r5 = (kotlinx.coroutines.x0) r5
            java.lang.Object r0 = r0.f299573d
            ls0.g5 r0 = (ls0.g5) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f299573d = r4
            r0.f299574e = r5
            r0.f299577h = r3
            java.lang.Object r6 = r4.i(r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            com.tencent.maas.instamovie.MJMoviePlayer r6 = (com.tencent.maas.instamovie.MJMoviePlayer) r6
            java.lang.String r0 = "MicroMsg.MaasManager"
            r1 = 0
            if (r6 != 0) goto L54
            java.lang.String r5 = "create movie player null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r5, r1)
            return r1
        L54:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "createMJMoviePlayerController#["
            r2.<init>(r3)
            int r3 = r6.hashCode()
            r2.append(r3)
            r3 = 93
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r1)
            ls0.a0 r0 = new ls0.a0
            r0.<init>(r6, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.j(kotlinx.coroutines.x0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(os0.h r6, java.util.Map r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ls0.k3
            if (r0 == 0) goto L13
            r0 = r8
            ls0.k3 r0 = (ls0.k3) r0
            int r1 = r0.f299745h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299745h = r1
            goto L18
        L13:
            ls0.k3 r0 = new ls0.k3
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f299743f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299745h
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.f299742e
            os0.h r6 = (os0.h) r6
            java.lang.Object r7 = r0.f299741d
            ls0.g5 r7 = (ls0.g5) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f299741d = r5
            r0.f299742e = r6
            r0.f299745h = r4
            ls0.j3 r8 = new ls0.j3
            r8.<init>(r7, r3)
            java.lang.String r7 = "createMovieSession"
            java.lang.Object r8 = r5.y(r7, r8, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            com.tencent.maas.instamovie.MJMovieSession r8 = (com.tencent.maas.instamovie.MJMovieSession) r8
            if (r8 != 0) goto L5b
            java.lang.String r6 = "MicroMsg.MaasManager"
            java.lang.String r7 = "create movie session null"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r3)
            return r3
        L5b:
            ls0.g5.f299628o = r4
            ls0.l7 r7 = new ls0.l7
            r7.<init>(r8, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.k(os0.h, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void l(boolean z16, di5.a aVar, boolean z17) {
        if (!(f299617d == x2.f300151d)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        z(x2.f300152e);
        f299620g = z16;
        if (z16) {
            zs0.c.f447278h.b();
        } else {
            zs0.c.f447277g.b();
        }
        if (z17) {
            v();
        }
        f299618e = kotlinx.coroutines.l.d(f299625l, null, null, new d4(aVar, null), 3, null);
    }

    public final boolean m() {
        return ((Boolean) ((oh5.n) f299634u).getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0084 -> B:59:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof ls0.k4
            if (r0 == 0) goto L13
            r0 = r13
            ls0.k4 r0 = (ls0.k4) r0
            int r1 = r0.f299753n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299753n = r1
            goto L18
        L13:
            ls0.k4 r0 = new ls0.k4
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f299751i
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299753n
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r12 = r0.f299750h
            java.util.LinkedList r12 = (java.util.LinkedList) r12
            java.lang.Object r2 = r0.f299749g
            java.lang.Object r4 = r0.f299748f
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r0.f299747e
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Object r6 = r0.f299746d
            java.util.LinkedList r6 = (java.util.LinkedList) r6
            kotlin.ResultKt.throwOnFailure(r13)
            goto L87
        L39:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L41:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.LinkedList r13 = new java.util.LinkedList
            r13.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r12 = r12.iterator()
            r4 = r12
            r12 = r13
            r6 = r12
            r5 = r2
        L56:
            boolean r13 = r4.hasNext()
            if (r13 == 0) goto L93
            java.lang.Object r2 = r4.next()
            r13 = r2
            wq4.gm6 r13 = (wq4.gm6) r13
            ls0.g5 r7 = ls0.g5.f299614a
            java.lang.String r8 = r13.f400051d
            if (r8 != 0) goto L6b
            java.lang.String r8 = ""
        L6b:
            wq4.w30 r13 = r13.f400054g
            if (r13 == 0) goto L72
            int r13 = r13.f413119m
            goto L73
        L72:
            r13 = 0
        L73:
            long r9 = (long) r13
            r0.f299746d = r6
            r0.f299747e = r5
            r0.f299748f = r4
            r0.f299749g = r2
            r0.f299750h = r12
            r0.f299753n = r3
            java.lang.Object r13 = r7.h(r8, r9, r0)
            if (r13 != r1) goto L87
            return r1
        L87:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L56
            r5.add(r2)
            goto L56
        L93:
            java.util.List r5 = (java.util.List) r5
            r12.addAll(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.n(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ls0.l4
            if (r0 == 0) goto L13
            r0 = r8
            ls0.l4 r0 = (ls0.l4) r0
            int r1 = r0.f299790g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299790g = r1
            goto L18
        L13:
            ls0.l4 r0 = new ls0.l4
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f299788e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299790g
            java.lang.String r3 = "MicroMsg.MaasManager"
            r4 = 0
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            java.lang.Object r0 = r0.f299787d
            ls0.g5 r0 = (ls0.g5) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.t()
            if (r8 != 0) goto L61
            ls0.x2 r8 = ls0.g5.f299617d
            ls0.x2 r2 = ls0.x2.f300152e
            if (r8 != r2) goto L48
            r8 = r5
            goto L49
        L48:
            r8 = r4
        L49:
            if (r8 != 0) goto L61
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "getExportServiceManager error state="
            r8.<init>(r0)
            ls0.x2 r0 = ls0.g5.f299617d
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.o(r3, r8, r0)
            return r6
        L61:
            r0.f299787d = r7
            r0.f299790g = r5
            java.lang.Object r8 = r7.e(r0)
            if (r8 != r1) goto L6c
            return r1
        L6c:
            r0 = r7
        L6d:
            com.tencent.maas.MJMaasCore r8 = r0.q()     // Catch: java.lang.Exception -> L7a
            java.lang.String r0 = "exporting"
            java.lang.Object r8 = r8.c(r0)     // Catch: java.lang.Exception -> L7a
            com.tencent.maas.export.MJExportManager r8 = (com.tencent.maas.export.MJExportManager) r8     // Catch: java.lang.Exception -> L7a
            goto L83
        L7a:
            r8 = move-exception
            java.lang.String r0 = "getExportServiceManager failed"
            java.lang.Object[] r1 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r0, r1)
            r8 = r6
        L83:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getExportServiceManager: "
            r0.<init>(r1)
            if (r8 == 0) goto L96
            int r1 = r8.hashCode()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            goto L97
        L96:
            r2 = r6
        L97:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.g5.o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final iw1.e0 p() {
        return (iw1.e0) ((oh5.n) f299637x).getValue();
    }

    public final MJMaasCore q() {
        return (MJMaasCore) ((oh5.n) f299624k).getValue();
    }

    public final kotlinx.coroutines.x0 r() {
        return (kotlinx.coroutines.x0) ((oh5.n) f299619f).getValue();
    }

    public final boolean t() {
        return f299617d == x2.f300153f;
    }

    public final void u(MJExportManager mJExportManager) {
        if (mJExportManager == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "markExportAsyncTaskEnd: allScheduledTask " + ((HashMap) mJExportManager.b()).size(), null);
        w();
        x(this, false, false, 2, null);
    }

    public final void v() {
        if (m()) {
            f299633t++;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "markRetainMaasCore: now " + f299633t + ", " + new com.tencent.mm.sdk.platformtools.c4(), null);
        }
    }

    public final void w() {
        if (m()) {
            if (f299633t <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "markUnRetainMaasCore: failed, inited=" + t() + ", " + f299633t, null);
                return;
            }
            f299633t--;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "markUnRetainMaasCore: now " + f299633t + ", " + new com.tencent.mm.sdk.platformtools.c4(), null);
        }
    }

    public final Object y(String str, di5.p pVar, Continuation continuation) {
        return kotlinx.coroutines.l.g(r().getF7257e(), new a5(str, pVar, null), continuation);
    }

    public final void z(x2 x2Var) {
        if (f299617d == x2Var) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "state: " + f299617d + " -> " + x2Var, null);
        f299617d = x2Var;
        f299618e = null;
    }
}
