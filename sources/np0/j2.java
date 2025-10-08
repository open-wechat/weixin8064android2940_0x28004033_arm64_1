package np0;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.narration.timeline.NarrationTimelineView;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import js0.m7;
import rq0.b7;
import rq0.p5;
import rq0.y8;
import wq4.m34;

/* loaded from: classes6.dex */
public final class j2 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public final oh5.g A;
    public final ConcurrentHashMap B;
    public final oh5.g C;
    public final iq0.r D;
    public MJMaterialInfo E;
    public boolean F;
    public kotlinx.coroutines.q2 G;
    public float H;
    public boolean I;

    /* renamed from: J */
    public final Map f313140J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final oh5.g N;

    /* renamed from: y */
    public final oh5.g f313141y;

    /* renamed from: z */
    public final oh5.g f313142z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f313141y = oh5.h.a(new x0(this));
        this.f313142z = oh5.h.a(new s(this));
        this.A = oh5.h.a(new f2(this));
        this.B = new ConcurrentHashMap();
        this.C = oh5.h.a(new g2(this));
        this.D = new iq0.r(D3());
        MJMaterialInfo mJMaterialInfo = op0.c.f321272e;
        this.E = op0.c.f321273f;
        this.F = true;
        this.H = 0.5f;
        this.f313140J = new LinkedHashMap();
        this.K = oh5.h.a(new o(this));
        this.L = oh5.h.a(new i2(this));
        this.M = oh5.h.a(new m(this));
        this.N = oh5.h.a(new e2(this));
    }

    public static final void e4(j2 j2Var, String str, List list, boolean z16, boolean z17) {
        CountDownLatch countDownLatch;
        if (z16) {
            j2Var.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m34 m34Var = (m34) it.next();
                kotlin.jvm.internal.o.g(m34Var, "<this>");
                CaptionItem captionItem = new CaptionItem(m34Var.f404633f, new MJTimeRange(MJTime.fromMilliseconds(m34Var.f404631d), MJTime.fromMilliseconds(m34Var.f404632e)));
                pq0.a0 a0VarT4 = j2Var.t4();
                pq0.q qVarG = a0VarT4 != null ? pq0.i0.g(a0VarT4, str) : null;
                if (qVarG == null) {
                    pq0.a0 a0VarT42 = j2Var.t4();
                    pq0.e eVar = a0VarT42 != null ? a0VarT42.I : null;
                    if (eVar != null) {
                        eVar.f329807e.add(captionItem);
                    }
                } else {
                    NarrationSegment narrationSegment = qVarG.f329842q;
                    CaptionItem[] captionItemArrP1 = narrationSegment.P1();
                    kotlin.jvm.internal.o.f(captionItemArrP1, "getCaptionItems(...)");
                    qVarG.K(ph5.n0.s0(ph5.z.u0(captionItemArrP1), captionItem));
                    qVarG.F().size();
                    CaptionItem[] captionItemArrI1 = new CaptionItem[0];
                    Timeline timelineD = narrationSegment.D();
                    if (timelineD != null) {
                        captionItemArrI1 = NarrationSegment.I1(narrationSegment, timelineD);
                    }
                    ph5.z.u0(captionItemArrI1).size();
                    if (qVarG.f329845t == ho0.u.f263604h) {
                        String string = j2Var.getContext().getString(R.string.lwt);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                        s65.a1.f(new w1(j2Var, string));
                    }
                    kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new e(j2Var, null), 3, null);
                }
            }
            if (z17 && (countDownLatch = (CountDownLatch) j2Var.B.get(str)) != null) {
                countDownLatch.countDown();
            }
        }
        j2Var.A4();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f4(np0.j2 r8, pq0.q r9, kotlin.coroutines.Continuation r10) {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof np0.x
            if (r0 == 0) goto L16
            r0 = r10
            np0.x r0 = (np0.x) r0
            int r1 = r0.f313255i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f313255i = r1
            goto L1b
        L16:
            np0.x r0 = new np0.x
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.f313253g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f313255i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r8 = r0.f313251e
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.f313250d
            pq0.q r9 = (pq0.q) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L97
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            java.lang.Object r8 = r0.f313252f
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.f313251e
            pq0.q r9 = (pq0.q) r9
            java.lang.Object r2 = r0.f313250d
            np0.j2 r2 = (np0.j2) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7d
        L4e:
            kotlin.ResultKt.throwOnFailure(r10)
            iq0.r r10 = r8.D
            com.tencent.maas.material.MJMaterialInfo r2 = r10.f271976h
            java.lang.String r2 = r2.f29674b
            if (r2 != 0) goto L5c
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.z.f182616a
            r2 = r5
        L5c:
            if (r2 != 0) goto L60
            java.lang.String r2 = ""
        L60:
            bg.m r6 = bg.m.Narration
            java.lang.String r6 = r10.f(r6)
            if (r6 == 0) goto L6b
            r9.I(r6)
        L6b:
            r0.f313250d = r8
            r0.f313251e = r9
            r0.f313252f = r2
            r0.f313255i = r4
            java.lang.Object r10 = iq0.r.o(r10, r5, r0, r4, r5)
            if (r10 != r1) goto L7a
            goto L9c
        L7a:
            r7 = r2
            r2 = r8
            r8 = r7
        L7d:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L84
            r9.J(r10)
        L84:
            rq0.n5 r10 = r2.D3()
            r0.f313250d = r9
            r0.f313251e = r8
            r0.f313252f = r5
            r0.f313255i = r3
            java.lang.Object r10 = r10.U3(r0)
            if (r10 != r1) goto L97
            goto L9c
        L97:
            r9.L(r8)
            oh5.f0 r1 = oh5.f0.f319900a
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.j2.f4(np0.j2, pq0.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void g4(j2 j2Var, pq0.q qVar) {
        j2Var.getClass();
        qVar.getClass();
        NarrationSegment narrationSegment = qVar.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            NarrationSegment.A1(narrationSegment, "", "", timelineD);
        }
        NarrationSegment narrationSegment2 = qVar.f329842q;
        String strQ1 = narrationSegment2.Q1();
        kotlin.jvm.internal.o.f(strQ1, "getOriginNarrationFilePath(...)");
        narrationSegment2.getClass();
        Boolean boolO1 = Boolean.FALSE;
        Timeline timelineD2 = narrationSegment2.D();
        if (timelineD2 != null) {
            boolO1 = NarrationSegment.O1(narrationSegment2, strQ1, timelineD2);
        }
        boolO1.booleanValue();
        qVar.M(ho0.w.f263609f);
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new u1(qVar, j2Var, null), 3, null);
    }

    public static final void h4(j2 j2Var, pq0.r rVar) {
        MJTime mJTimeP4 = j2Var.p4();
        MJTime startTime = mJTimeP4.smallThan(rVar.h()) ? rVar.i().getStartTime() : mJTimeP4.bigThan(rVar.i().getEndTime()) ? rVar.i().getEndTime() : MJTime.InvalidTime;
        if (startTime.isValid()) {
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            y8VarG3.h4(startTime, true, 0L);
            j2Var.x4(startTime);
        }
    }

    public static final void i4(j2 j2Var, pq0.q qVar, Map map) {
        j2Var.getClass();
        if (map == null) {
            map = null;
        } else if (map.isEmpty()) {
            map = (Map) ((LinkedHashMap) j2Var.f313140J).get(qVar.f329848b);
        }
        if (map != null) {
            List<CaptionItem> listF = qVar.F();
            ArrayList arrayList = new ArrayList();
            for (CaptionItem captionItem : listF) {
                Double d16 = (Double) map.get(captionItem.getText());
                if (d16 == null) {
                    arrayList.add(captionItem);
                } else {
                    arrayList.add(new CaptionItem(captionItem.getText(), new MJTimeRange(captionItem.getTimeRange().getStartTime(), MJTime.fromSeconds(d16.doubleValue()))));
                }
            }
            qVar.K(arrayList);
        }
    }

    public static final void j4(j2 j2Var, MJID mjid, ho0.w wVar) {
        pq0.q qVarF;
        pq0.a0 a0VarT4 = j2Var.t4();
        if (a0VarT4 == null || (qVarF = pq0.i0.f(a0VarT4, mjid)) == null) {
            return;
        }
        qVarF.M(wVar);
        j2Var.A4();
    }

    public static void v4(j2 j2Var, pq0.a0 a0Var, MJTime mJTime, int i16, Object obj) {
        pq0.v vVar;
        List list;
        if ((i16 & 2) != 0) {
            mJTime = null;
        }
        int i17 = (int) (j2Var.getContext().getResources().getDisplayMetrics().widthPixels * 0.5f);
        j2Var.s4().b(a0Var, new mq0.j(x3.d.a(i17, (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 40), i17, 0), (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 28)), j2Var.getMainScope());
        j2Var.s4().setPlaybackStateListener(new k0(j2Var));
        j2Var.s4().setTimelineScaleListener(new m0(j2Var));
        j2Var.s4().setScrollTimeChangedListener(new p0(j2Var, a0Var));
        j2Var.s4().setTimelineItemDecorationTrimListener(new s0(j2Var, a0Var, i17));
        j2Var.s4().setScrollStateChangeListener(new v0(j2Var));
        NarrationTimelineView narrationTimelineViewS4 = j2Var.s4();
        kotlinx.coroutines.x0 mainScope = j2Var.getMainScope();
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        pq0.a0 timelineVM = narrationTimelineViewS4.getTimelineVM();
        if (timelineVM != null && (vVar = timelineVM.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                narrationTimelineViewS4.getThumbnailProviderManager().d(rVar.f329848b);
                if (rVar.f329849c != bg.m.Transition) {
                    kotlinx.coroutines.l.d(mainScope, null, null, new qp0.d(narrationTimelineViewS4, rVar, null), 3, null);
                }
            }
        }
        if (mJTime != null) {
            j2Var.K4(mJTime);
        } else {
            j2Var.x4(j2Var.G3().a4());
        }
    }

    public static void z4(j2 j2Var, zo0.e openPage, MJID narrationSegmentId, kq0.b bVar, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            openPage = zo0.e.f446465e;
        }
        if ((i16 & 4) != 0) {
            bVar = kq0.b.f293544e;
        }
        kq0.b entrance = bVar;
        j2Var.getClass();
        kotlin.jvm.internal.o.g(openPage, "openPage");
        kotlin.jvm.internal.o.g(narrationSegmentId, "narrationSegmentId");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        oh5.g gVar = j2Var.f313142z;
        if (((pp0.o) ((oh5.n) gVar).getValue()).R3()) {
            return;
        }
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(j2Var, (pp0.o) ((oh5.n) gVar).getValue(), ph5.c1.h(new oh5.l("key_open_page", openPage), new oh5.l("KEY_NARRATION_SEGMENT_ID", narrationSegmentId)), entrance, null, new q1(j2Var, narrationSegmentId), 8, null);
    }

    public final void A4() {
        if ((s4().recyclerView.getScrollState() != 0) || G3().A.getValue() == b7.f347809h) {
            return;
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new t1(this, null), 3, null);
    }

    public final void B4(NarrationSegment narrationSegment, String str, String str2) {
        op0.a aVar;
        MJMaterialInfo mJMaterialInfo = this.E;
        kotlin.jvm.internal.o.g(mJMaterialInfo, "<this>");
        if (op0.f.b(mJMaterialInfo)) {
            aVar = op0.a.f321268f;
        } else {
            String str3 = mJMaterialInfo.f29674b;
            kotlin.jvm.internal.o.f(str3, "getMaterialID(...)");
            op0.a aVar2 = op0.a.f321267e;
            aVar = wk5.i0.w(str3, "publisher_speech_enhance_", false) ? op0.a.f321269g : op0.a.f321267e;
        }
        ko0.t tVarG = do0.a.g(narrationSegment, str, str2, aVar);
        if (tVarG != null) {
            r4().h4(bg.m.Narration, ph5.b0.c(tVarG));
        }
    }

    public final void C4() {
        Activity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = getContext().getString(R.string.h6);
        b4Var.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D4() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.j2.D4():void");
    }

    public final void E4() {
        pq0.r rVarN;
        o4().getClass();
        if (!go0.c.e().f254740b) {
            D4();
        }
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 != null && (rVarN = a0VarT4.n()) != null) {
            if (rVarN.f329849c == bg.m.Narration) {
                MJTime mJTime = (MJTime) a0VarT4.f329786p.getValue();
                boolean zK = mJTime != null ? rVarN.k(mJTime) : false;
                d dVar = (d) this.f65158w;
                if (dVar != null) {
                    View viewFindViewWithTag = dVar.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338312h);
                    kotlin.jvm.internal.o.f(viewFindViewWithTag, "findViewWithTag(...)");
                    dVar.B(viewFindViewWithTag, zK);
                }
            }
        }
        d dVar2 = (d) this.f65158w;
        if (dVar2 != null) {
            boolean zW4 = w4();
            View viewFindViewWithTag2 = dVar2.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338322u);
            kotlin.jvm.internal.o.f(viewFindViewWithTag2, "findViewWithTag(...)");
            dVar2.B(viewFindViewWithTag2, zW4);
            View viewFindViewWithTag3 = dVar2.getNarrationSegmentEditOptContainer$plugin_mj_template_release().findViewWithTag(qo0.a.f338323v);
            kotlin.jvm.internal.o.f(viewFindViewWithTag3, "findViewWithTag(...)");
            dVar2.B(viewFindViewWithTag3, zW4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J4(com.tencent.maas.model.time.MJTime r6) {
        /*
            r5 = this;
            pq0.a0 r0 = r5.t4()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = 1
            r0.N(r6, r1)
            pq0.a0 r0 = r5.t4()
            if (r0 == 0) goto L14
            pq0.i0.a(r0, r6)
        L14:
            pq0.a0 r0 = r5.t4()
            if (r0 == 0) goto La0
            androidx.lifecycle.j0 r0 = r0.f329794x
            if (r0 == 0) goto La0
            java.lang.Object r0 = r0.getValue()
            lq0.e r0 = (lq0.e) r0
            if (r0 != 0) goto L28
            goto La0
        L28:
            pq0.r r1 = r5.q4()
            if (r1 == 0) goto La0
            com.tencent.maas.base.MJID r1 = r1.f329848b
            if (r1 != 0) goto L34
            goto La0
        L34:
            lq0.e r2 = lq0.e.f299259h
            if (r0 == r2) goto L3c
            lq0.e r2 = lq0.e.f299260i
            if (r0 != r2) goto La0
        L3c:
            pq0.r r0 = r5.q4()
            r2 = 0
            if (r0 == 0) goto L46
            lq0.b r0 = r0.f329851e
            goto L47
        L46:
            r0 = r2
        L47:
            lq0.b r3 = lq0.b.f299245e
            if (r0 == r3) goto L4c
            goto La0
        L4c:
            rq0.pb r0 = r5.L3()
            r0.getClass()
            pq0.a0 r0 = r0.f348262w
            if (r0 != 0) goto L58
            goto L89
        L58:
            pq0.v r0 = r0.f329777g
            r0.getClass()
            java.util.List r0 = r0.f329859g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r0 = r0.iterator()
        L65:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L7f
            java.lang.Object r3 = r0.next()
            r4 = r3
            pq0.q r4 = (pq0.q) r4
            com.tencent.maas.moviecomposing.segments.Segment r4 = r4.f329847a
            com.tencent.maas.model.time.MJTimeRange r4 = r4.B()
            boolean r4 = r4.containsTime(r6)
            if (r4 == 0) goto L65
            goto L80
        L7f:
            r3 = r2
        L80:
            pq0.r r3 = (pq0.r) r3
            boolean r6 = r3 instanceof pq0.q
            if (r6 == 0) goto L89
            pq0.q r3 = (pq0.q) r3
            goto L8a
        L89:
            r3 = r2
        L8a:
            if (r3 == 0) goto L8e
            com.tencent.maas.base.MJID r2 = r3.f329848b
        L8e:
            if (r2 == 0) goto La0
            boolean r6 = kotlin.jvm.internal.o.b(r2, r1)
            if (r6 == 0) goto L97
            goto La0
        L97:
            pq0.a0 r6 = r5.t4()
            if (r6 == 0) goto La0
            pq0.i0.j(r6, r2)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.j2.J4(com.tencent.maas.model.time.MJTime):void");
    }

    public final void K4(MJTime mJTime) {
        if (t4() == null) {
            return;
        }
        s4().g(r0.s(s4().getTimelineLayoutType()) * mJTime.toSeconds());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new d(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        androidx.lifecycle.j0 j0Var3;
        androidx.lifecycle.j0 j0Var4;
        androidx.lifecycle.j0 j0Var5;
        androidx.lifecycle.j0 j0Var6;
        androidx.lifecycle.j0 j0Var7;
        d panel = (d) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        panel.getNarrationLayout$plugin_mj_template_release().setRecordListener(new a1(this));
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 == null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(this, false, 1, null);
        } else if (s4().getWidth() <= 0) {
            s4().getViewTreeObserver().addOnGlobalLayoutListener(new w0(this, a0VarT4));
        } else {
            v4(this, a0VarT4, null, 2, null);
        }
        if (t4() != null) {
            double dS = r0.s(s4().getTimelineLayoutType()) * G3().G3().a4().toSeconds();
            d dVar = (d) this.f65158w;
            if (dVar != null) {
                dVar.C(dS);
            }
        }
        I3().f347884f.observe(Q3(), new a0(this, panel));
        G3().A.observe(Q3(), new b0(panel));
        pq0.a0 a0VarT42 = t4();
        if (a0VarT42 != null) {
            pq0.i0.m(a0VarT42);
        }
        pq0.a0 a0VarT43 = t4();
        if (a0VarT43 != null) {
            a0VarT43.f329796z.setValue(null);
        }
        pq0.a0 a0VarT44 = t4();
        if (a0VarT44 != null && (j0Var7 = a0VarT44.f329796z) != null) {
            j0Var7.observe(Q3(), new c0(this));
        }
        pq0.a0 a0VarT45 = t4();
        if (a0VarT45 != null) {
            a0VarT45.H();
        }
        pq0.a0 a0VarT46 = t4();
        if (a0VarT46 != null && (j0Var6 = a0VarT46.f329795y) != null) {
            j0Var6.observe(Q3(), new e0(this));
        }
        pq0.a0 a0VarT47 = t4();
        if (a0VarT47 != null && (j0Var5 = a0VarT47.A) != null) {
            j0Var5.observe(Q3(), new f0(this));
        }
        pq0.a0 a0VarT48 = t4();
        if (a0VarT48 != null && (j0Var4 = a0VarT48.f329785o) != null) {
            j0Var4.observe(Q3(), new g0(panel, this));
        }
        pq0.a0 a0VarT49 = t4();
        if (a0VarT49 != null && (j0Var3 = a0VarT49.f329794x) != null) {
            j0Var3.observe(Q3(), new h0(this));
        }
        pq0.a0 a0VarT410 = t4();
        if (a0VarT410 != null && (j0Var2 = a0VarT410.f329795y) != null) {
            j0Var2.observe(Q3(), new i0(this));
        }
        pq0.a0 a0VarT411 = t4();
        if (a0VarT411 != null && (j0Var = a0VarT411.f329786p) != null) {
            j0Var.observe(Q3(), new j0(this));
        }
        panel.setOnEditOperationClickListener(new z(this));
        kotlinx.coroutines.l.d(getMainScope(), null, null, new v(this, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        Timeline timelineI4 = L3().i4();
        if (timelineI4 != null) {
            p5 p5VarE3 = E3();
            int iB4 = L3().b4();
            int iD4 = L3().d4();
            p5VarE3.getClass();
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.i1(m7Var, timelineI4, iB4, iD4, null), 3, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        kq0.b entrance;
        d dVar = (d) this.f65158w;
        if (dVar != null && (entrance = dVar.getEntrance()) != null) {
            p5 p5VarE3 = E3();
            p5VarE3.getClass();
            String entryType = entrance.f293552d;
            kotlin.jvm.internal.o.g(entryType, "entryType");
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.q1(m7Var, entryType, null), 3, null);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new b1(this, null), 3, null);
    }

    public final void k4(float f16) {
        pq0.o oVarO;
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 != null && (oVarO = a0VarT4.o()) != null) {
            oVarO.B(f16);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new f(this, null), 3, null);
    }

    public final void l4(float f16) {
        pq0.a0 a0VarT4 = t4();
        List list = a0VarT4 != null ? a0VarT4.f329777g.f329859g : null;
        this.H = f16;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((pq0.q) it.next()).B(f16);
            }
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new g(this, null), 3, null);
    }

    public final void m4(float f16) {
        pq0.v vVar;
        List<pq0.r> list;
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 != null && (vVar = a0VarT4.f329777g) != null && (list = vVar.f329857e) != null) {
            for (pq0.r rVar : list) {
                if (rVar.l()) {
                    pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
                    if (cVar != null) {
                        cVar.B(f16);
                    }
                }
            }
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new h(this, null), 3, null);
    }

    public final void n4(di5.l lVar) {
        List list;
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 == null || (list = a0VarT4.f329777g.f329859g) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lVar.invoke((pq0.q) it.next());
        }
    }

    public final co0.i o4() {
        return (co0.i) ((oh5.n) this.M).getValue();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        o4().f25550h.a();
        go0.c cVarE = go0.c.e();
        go0.j jVar = cVarE.f254743e;
        if (jVar == go0.j.START || jVar == go0.j.RESUME || jVar == go0.j.ERROR) {
            cVarE.h(Boolean.FALSE);
        }
        cVarE.f254756r = null;
        cVarE.f254757s = null;
    }

    public final MJTime p4() {
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(s4().getCurrentScrolledX() / (t4() != null ? r2.s(s4().getTimelineLayoutType()) : 1.0f));
        kotlin.jvm.internal.o.f(mJTimeFromSeconds, "fromSeconds(...)");
        return mJTimeFromSeconds;
    }

    public final pq0.r q4() {
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 != null) {
            return a0VarT4.n();
        }
        return null;
    }

    public final ap0.a0 r4() {
        return (ap0.a0) ((oh5.n) this.A).getValue();
    }

    public final NarrationTimelineView s4() {
        Object value = this.C.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (NarrationTimelineView) value;
    }

    public final pq0.a0 t4() {
        return L3().f348262w;
    }

    public final void u4(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.q qVarH4 = L3().h4(segmentID);
        if (qVarH4 == null) {
            return;
        }
        pq0.r rVarQ4 = q4();
        if (kotlin.jvm.internal.o.b(rVarQ4 != null ? rVarQ4.f329848b : null, segmentID)) {
            return;
        }
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 != null) {
            pq0.i0.m(a0VarT4);
        }
        pq0.a0 a0VarT42 = t4();
        if (a0VarT42 != null) {
            pq0.i0.k(a0VarT42, qVarH4);
        }
        A4();
    }

    public final boolean w4() {
        Segment segmentM;
        MJTime mJTime;
        pq0.a0 a0VarT4 = t4();
        if (a0VarT4 == null) {
            return false;
        }
        pq0.a0 a0Var = L3().f348262w;
        Object obj = null;
        if (a0Var == null) {
            segmentM = null;
        } else {
            pq0.r rVarN = a0Var.n();
            segmentM = a0Var.f329772b.m(rVarN != null ? rVarN.f329848b : null);
        }
        NarrationSegment narrationSegment = segmentM instanceof NarrationSegment ? (NarrationSegment) segmentM : null;
        if (narrationSegment == null || (mJTime = (MJTime) a0VarT4.f329786p.getValue()) == null) {
            return false;
        }
        CaptionItem[] captionItemArrP1 = narrationSegment.P1();
        kotlin.jvm.internal.o.f(captionItemArrP1, "getCaptionItems(...)");
        Iterator it = ph5.z.u0(captionItemArrP1).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((CaptionItem) next).getTimeRange().containsTime(mJTime.sub(narrationSegment.A()))) {
                obj = next;
                break;
            }
        }
        return ((CaptionItem) obj) != null;
    }

    public final void x4(MJTime currentTime) {
        kotlin.jvm.internal.o.g(currentTime, "currentTime");
        if (currentTime.isValid()) {
            J4(currentTime);
            K4(currentTime);
            A4();
        }
    }
}
