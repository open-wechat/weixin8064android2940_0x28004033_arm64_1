package cp0;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineCursor;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import rq0.gb;
import rq0.pb;
import rq0.y8;

/* loaded from: classes12.dex */
public final class q6 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public final dp0.f A;
    public final oh5.g B;
    public final oh5.g C;
    public ClipStorylineSegmentTimelineView D;
    public final wo0.c E;
    public final oh5.g F;
    public final ConcurrentHashMap G;
    public kotlinx.coroutines.q2 H;
    public final m6 I;

    /* renamed from: J */
    public final k6 f204998J;
    public final t5 K;
    public final o6 L;

    /* renamed from: y */
    public final oh5.g f204999y;

    /* renamed from: z */
    public final oh5.g f205000z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f204999y = oh5.h.a(new m5(this));
        this.f205000z = oh5.h.a(new q5(this));
        this.A = new dp0.f(new p5(this));
        this.B = oh5.h.a(new u5(this));
        this.C = oh5.h.a(new p6(this));
        this.E = new wo0.c((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 12), 0, 0, 0, 0, null, 62, null);
        this.F = oh5.h.a(new o5(this));
        this.G = new ConcurrentHashMap();
        this.I = new m6(this);
        this.f204998J = new k6(this);
        this.K = new t5(this);
        this.L = new o6(this);
    }

    public static final void e4(q6 q6Var) {
        pq0.r rVarN;
        pq0.a0 a0VarO4 = q6Var.o4();
        Object obj = (a0VarO4 == null || (rVarN = a0VarO4.n()) == null) ? null : rVarN.f329847a;
        ClipSegment clipSegment = obj instanceof ClipSegment ? (ClipSegment) obj : null;
        if (clipSegment == null || clipSegment.C() == bg.m.ImageClip) {
            return;
        }
        MJTimeRange mJTimeRangeT0 = MJTimeRange.InvalidTimeRange;
        Timeline timelineD = clipSegment.D();
        if (timelineD != null) {
            mJTimeRangeT0 = ClipSegment.T0(clipSegment, timelineD);
        }
        kotlin.jvm.internal.o.f(mJTimeRangeT0, "getBoundingTimeRangeInMedia(...)");
        MJTime scrolledTime = q6Var.n4().getScrolledTime();
        MJTime startTime = mJTimeRangeT0.getStartTime();
        kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
        MJTime mJTimeA = ao0.v.a(scrolledTime, startTime);
        MJTime mJTimeSub = mJTimeRangeT0.getEndTime().sub(new MJTime(1L));
        kotlin.jvm.internal.o.f(mJTimeSub, "sub(...)");
        clipSegment.u0(ao0.v.b(mJTimeA, mJTimeSub));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f4(cp0.q6 r7, com.tencent.maas.base.MJID r8, cp0.t6 r9, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof cp0.k5
            if (r0 == 0) goto L16
            r0 = r10
            cp0.k5 r0 = (cp0.k5) r0
            int r1 = r0.f204889i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f204889i = r1
            goto L1b
        L16:
            cp0.k5 r0 = new cp0.k5
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.f204887g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f204889i
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 != r4) goto L3a
            java.lang.Object r7 = r0.f204886f
            com.tencent.maas.model.time.MJTime r7 = (com.tencent.maas.model.time.MJTime) r7
            java.lang.Object r8 = r0.f204885e
            pq0.r r8 = (pq0.r) r8
            java.lang.Object r9 = r0.f204884d
            cp0.q6 r9 = (cp0.q6) r9
            kotlin.ResultKt.throwOnFailure(r10)
            r2 = r7
            r7 = r9
            goto L9f
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            pq0.a0 r10 = r7.o4()
            if (r10 != 0) goto L4e
        L4b:
            r1 = r3
            goto Ld2
        L4e:
            pq0.r r8 = r10.K(r8)
            if (r8 != 0) goto L55
            goto L4b
        L55:
            com.tencent.maas.moviecomposing.segments.Segment r10 = r8.f329847a
            boolean r2 = r10 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r2 == 0) goto L5e
            com.tencent.maas.moviecomposing.segments.ClipSegment r10 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r10
            goto L5f
        L5e:
            r10 = 0
        L5f:
            if (r10 != 0) goto L62
            goto L4b
        L62:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView r2 = r7.n4()
            com.tencent.maas.model.time.MJTime r2 = r2.getScrolledTime()
            bg.m r5 = bg.m.ImageClip
            bg.m r6 = r8.f329849c
            if (r6 != r5) goto L8c
            com.tencent.maas.model.time.MJTime r8 = r8.h()
            rq0.y8 r7 = r7.G3()
            java.lang.String r9 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r7, r9)
            com.tencent.maas.model.time.MJTime r8 = r8.add(r2)
            java.lang.String r9 = "add(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            r9 = 0
            r7.h4(r8, r4, r9)
            goto L4b
        L8c:
            rq0.y8 r5 = r7.G3()
            r0.f204884d = r7
            r0.f204885e = r8
            r0.f204886f = r2
            r0.f204889i = r4
            java.lang.Object r9 = r5.P3(r10, r9, r0)
            if (r9 != r1) goto L9f
            goto Ld2
        L9f:
            rq0.y8 r9 = r7.G3()
            r9.R3(r2, r4)
            com.tencent.maas.model.time.MJTime r8 = r8.h()
            rq0.y8 r9 = r7.G3()
            androidx.lifecycle.g0 r9 = r9.D
            java.lang.Object r9 = r9.getValue()
            com.tencent.maas.model.time.MJTime r9 = (com.tencent.maas.model.time.MJTime) r9
            if (r9 != 0) goto Lba
            com.tencent.maas.model.time.MJTime r9 = com.tencent.maas.model.time.MJTime.InvalidTime
        Lba:
            boolean r10 = r9.isValid()
            if (r10 == 0) goto Lc7
            rq0.gb r10 = r7.M3()
            r10.Y3(r8, r9)
        Lc7:
            rq0.y8 r7 = r7.G3()
            r7.getClass()
            r7.S = r8
            goto L4b
        Ld2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.f4(cp0.q6, com.tencent.maas.base.MJID, cp0.t6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object g4(cp0.q6 r9, cp0.t6 r10, kotlin.coroutines.Continuation r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof cp0.l5
            if (r0 == 0) goto L16
            r0 = r11
            cp0.l5 r0 = (cp0.l5) r0
            int r1 = r0.f204907i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f204907i = r1
            goto L1b
        L16:
            cp0.l5 r0 = new cp0.l5
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f204905g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f204907i
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            kotlin.ResultKt.throwOnFailure(r11)
            goto L54
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.Object r9 = r0.f204904f
            com.tencent.maas.moviecomposing.segments.ClipSegment r9 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r9
            java.lang.Object r10 = r0.f204903e
            cp0.t6 r10 = (cp0.t6) r10
            java.lang.Object r2 = r0.f204902d
            cp0.q6 r2 = (cp0.q6) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r2
            r2 = r9
            r9 = r8
            goto L8d
        L4b:
            kotlin.ResultKt.throwOnFailure(r11)
            pq0.a0 r11 = r9.o4()
            if (r11 != 0) goto L56
        L54:
            r1 = r3
            goto L9f
        L56:
            pq0.r r11 = r11.n()
            if (r11 != 0) goto L5d
            goto L54
        L5d:
            com.tencent.maas.moviecomposing.segments.Segment r2 = r11.f329847a
            boolean r7 = r2 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r7 == 0) goto L66
            com.tencent.maas.moviecomposing.segments.ClipSegment r2 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r2
            goto L67
        L66:
            r2 = r6
        L67:
            if (r2 != 0) goto L6a
            goto L54
        L6a:
            rq0.y8 r7 = r9.G3()
            boolean r7 = r7.R
            if (r7 == 0) goto L73
            goto L54
        L73:
            bg.m r7 = bg.m.ImageClip
            bg.m r11 = r11.f329849c
            if (r11 != r7) goto L7a
            goto L54
        L7a:
            rq0.y8 r11 = r9.G3()
            r0.f204902d = r9
            r0.f204903e = r10
            r0.f204904f = r2
            r0.f204907i = r5
            java.lang.Object r11 = r11.j4(r0)
            if (r11 != r1) goto L8d
            goto L9f
        L8d:
            rq0.y8 r9 = r9.G3()
            r0.f204902d = r6
            r0.f204903e = r6
            r0.f204904f = r6
            r0.f204907i = r4
            java.lang.Object r9 = r9.P3(r2, r10, r0)
            if (r9 != r1) goto L54
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.g4(cp0.q6, cp0.t6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object h4(cp0.q6 r4, com.tencent.maas.model.time.MJTime r5, boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof cp0.n5
            if (r0 == 0) goto L16
            r0 = r7
            cp0.n5 r0 = (cp0.n5) r0
            int r1 = r0.f204942i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f204942i = r1
            goto L1b
        L16:
            cp0.n5 r0 = new cp0.n5
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.f204940g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f204942i
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r6 = r0.f204939f
            java.lang.Object r4 = r0.f204938e
            r5 = r4
            com.tencent.maas.model.time.MJTime r5 = (com.tencent.maas.model.time.MJTime) r5
            java.lang.Object r4 = r0.f204937d
            cp0.q6 r4 = (cp0.q6) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L35:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            rq0.y8 r7 = r4.G3()
            r0.f204937d = r4
            r0.f204938e = r5
            r0.f204939f = r6
            r0.f204942i = r3
            java.lang.Object r7 = r7.j4(r0)
            if (r7 != r1) goto L53
            goto L5c
        L53:
            rq0.y8 r4 = r4.G3()
            r4.R3(r5, r6)
            oh5.f0 r1 = oh5.f0.f319900a
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.h4(cp0.q6, com.tencent.maas.model.time.MJTime, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        j5 j5Var = new j5(getActivity());
        j5Var.I(new d6(this), new e6(this));
        return j5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.c2, dp0.f, ro0.b] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r4v0, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        ?? arrayList;
        Object next;
        MJTime startTime;
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        MJID mjid;
        dp0.h hVar;
        pq0.r rVarN;
        j5 panel = (j5) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        pq0.a0 a0VarO4 = o4();
        MJID mjid2 = (a0VarO4 == null || (rVarN = a0VarO4.n()) == null) ? null : rVarN.f329848b;
        if (a0VarO4 == null || mjid2 == null) {
            arrayList = ph5.p0.f327427d;
        } else {
            List list = a0VarO4.f329777g.f329857e;
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                if (rVar.f329849c != bg.m.Transition) {
                    hVar = new dp0.h(rVar.f329848b, (long) rVar.f().toMilliseconds(), rVar.f329849c == bg.m.ImageClip, kotlin.jvm.internal.o.b(rVar.f329848b, mjid2));
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    arrayList.add(hVar);
                }
            }
        }
        ?? r06 = this.A;
        r06.w(arrayList);
        ArrayList arrayList2 = r06.f347609d;
        Iterator it5 = arrayList2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            } else {
                next = it5.next();
                if (((dp0.h) next).f215266d) {
                    break;
                }
            }
        }
        dp0.h hVar2 = (dp0.h) next;
        if (hVar2 != null && (mjid = hVar2.f215263a) != null) {
            kotlinx.coroutines.l.d(getLifecycleScope(), kotlinx.coroutines.p1.f293216c, null, new a6(this, mjid, null), 2, null);
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            kotlinx.coroutines.l.d(getLifecycleScope(), kotlinx.coroutines.p1.f293216c, null, new b6(this, (dp0.h) it6.next(), null), 2, null);
        }
        ?? J4 = j4();
        J4.setLayoutManager(new LinearLayoutManager(J4.getContext(), 0, false));
        androidx.recyclerview.widget.k2 itemAnimator = J4.getItemAnimator();
        androidx.recyclerview.widget.l3 l3Var = itemAnimator instanceof androidx.recyclerview.widget.l3 ? (androidx.recyclerview.widget.l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        J4.setAdapter(r06);
        wo0.c cVar = this.E;
        J4.R0(cVar);
        J4.N(cVar);
        r06.f215262h = new v5(this);
        f6 f6Var = new f6(this);
        pq0.a0 a0VarO42 = o4();
        if (a0VarO42 != null) {
            View viewFindViewById = findViewById(R.id.s_8);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            this.D = (ClipStorylineSegmentTimelineView) viewFindViewById;
            n4().post(new c6(this, a0VarO42, f6Var));
        }
        pq0.a0 a0VarO43 = o4();
        if (a0VarO43 != null && (j0Var2 = a0VarO43.f329795y) != null) {
            j0Var2.observe(Q3(), new w5(this));
        }
        pq0.a0 a0VarO44 = o4();
        if (a0VarO44 != null && (j0Var = a0VarO44.A) != null) {
            j0Var.observe(Q3(), new y5(this));
        }
        I3().f347884f.observe(Q3(), new z5(this));
        panel.H();
        ConcurrentHashMap concurrentHashMap = this.G;
        concurrentHashMap.clear();
        pq0.a0 a0VarO45 = o4();
        if (a0VarO45 != null) {
            Iterator it7 = ((ArrayList) a0VarO45.f329777g.f329857e).iterator();
            while (it7.hasNext()) {
                pq0.r rVar2 = (pq0.r) it7.next();
                bg.m mVar = rVar2.f329849c;
                if (mVar == bg.m.VideoClip || mVar == bg.m.MovieClip) {
                    MJTimeRange mJTimeRangeJ = rVar2.j();
                    if (mJTimeRangeJ == null || (startTime = mJTimeRangeJ.getStartTime()) == null) {
                        startTime = MJTime.ZeroTime;
                    }
                    kotlin.jvm.internal.o.d(startTime);
                    concurrentHashMap.put(rVar2.f329848b, startTime);
                }
            }
        }
        panel.setResult(Boolean.TRUE);
        gb gbVarM3 = M3();
        g6 g6Var = new g6(this);
        gbVarM3.getClass();
        gbVarM3.R.addFirst(g6Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0012  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y3() {
        /*
            r10 = this;
            com.tencent.maas.model.time.MJTime r0 = r10.m4()
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r1 = r10.f65158w
            cp0.j5 r1 = (cp0.j5) r1
            if (r1 == 0) goto L12
            boolean r1 = r1.getShouldTakeSnapshotWhenClose$plugin_mj_template_release()
            r2 = 1
            if (r1 != r2) goto L12
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 == 0) goto L18
            r10.q4()
        L18:
            rq0.y8 r1 = r10.G3()
            r1.getClass()
            com.tencent.maas.model.time.MJTime r2 = com.tencent.maas.model.time.MJTime.InvalidTime
            java.lang.String r3 = "InvalidTime"
            kotlin.jvm.internal.o.f(r2, r3)
            r1.S = r2
            r5 = 0
            r6 = 0
            cp0.h6 r7 = new cp0.h6
            r1 = 0
            r7.<init>(r10, r0, r1)
            r8 = 3
            r9 = 0
            r4 = r10
            d05.e.launchUI$default(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.Y3():void");
    }

    public final ClipStorylineCursor i4() {
        Object value = ((oh5.n) this.F).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ClipStorylineCursor) value;
    }

    public final RecyclerView j4() {
        Object value = ((oh5.n) this.f205000z).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final MJID k4() {
        Object next;
        Iterator it = this.A.f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dp0.h) next).f215266d) {
                break;
            }
        }
        dp0.h hVar = (dp0.h) next;
        if (hVar != null) {
            return hVar.f215263a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.model.time.MJTime l4(java.lang.Double r8) {
        /*
            r7 = this;
            pq0.a0 r0 = r7.o4()
            r1 = 0
            if (r0 == 0) goto L14
            com.tencent.maas.base.MJID r2 = r7.k4()
            pq0.r r0 = r0.K(r2)
            if (r0 == 0) goto L14
            com.tencent.maas.moviecomposing.segments.Segment r0 = r0.f329847a
            goto L15
        L14:
            r0 = r1
        L15:
            boolean r2 = r0 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r2 == 0) goto L1c
            com.tencent.maas.moviecomposing.segments.ClipSegment r0 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r0
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r2 = 1
            if (r0 == 0) goto L45
            double r3 = r0.v1()
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
            double r3 = r0.doubleValue()
            boolean r5 = java.lang.Double.isInfinite(r3)
            if (r5 != 0) goto L3a
            boolean r3 = java.lang.Double.isNaN(r3)
            if (r3 != 0) goto L3a
            r3 = r2
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 == 0) goto L3e
            r1 = r0
        L3e:
            if (r1 == 0) goto L45
            double r0 = r1.doubleValue()
            goto L47
        L45:
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L47:
            if (r8 == 0) goto L4e
            double r3 = r8.doubleValue()
            goto L56
        L4e:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineCursor r8 = r7.i4()
            double r3 = r8.getCurrentCursorOffset()
        L56:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView r8 = r7.n4()
            double r5 = r8.getScrolledX()
            double r3 = r3 + r5
            pq0.a0 r8 = r7.o4()
            if (r8 == 0) goto L72
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView r5 = r7.n4()
            mq0.i r5 = r5.getTimelineLayoutType()
            float r8 = r8.s(r5)
            goto L74
        L72:
            r8 = 1065353216(0x3f800000, float:1.0)
        L74:
            double r5 = (double) r8
            double r3 = r3 / r5
            com.tencent.maas.model.time.MJTime r8 = com.tencent.maas.model.time.MJTime.fromSeconds(r3)
            r8.toSeconds()
            com.tencent.maas.model.time.MJTime r8 = com.tencent.maas.model.time.MJTime.fromSeconds(r3)
            double r2 = (double) r2
            double r2 = r2 / r0
            com.tencent.maas.model.time.MJTime r8 = r8.multi(r2)
            java.lang.String r0 = "multi(...)"
            kotlin.jvm.internal.o.f(r8, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.l4(java.lang.Double):com.tencent.maas.model.time.MJTime");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.model.time.MJTime m4() {
        /*
            r7 = this;
            pq0.a0 r0 = r7.o4()
            r1 = 0
            if (r0 == 0) goto L14
            com.tencent.maas.base.MJID r2 = r7.k4()
            pq0.r r0 = r0.K(r2)
            if (r0 == 0) goto L14
            com.tencent.maas.moviecomposing.segments.Segment r0 = r0.f329847a
            goto L15
        L14:
            r0 = r1
        L15:
            boolean r2 = r0 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r2 == 0) goto L1c
            com.tencent.maas.moviecomposing.segments.ClipSegment r0 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r0
            goto L1d
        L1c:
            r0 = r1
        L1d:
            r2 = 1
            if (r0 == 0) goto L45
            double r3 = r0.v1()
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
            double r3 = r0.doubleValue()
            boolean r5 = java.lang.Double.isInfinite(r3)
            if (r5 != 0) goto L3a
            boolean r3 = java.lang.Double.isNaN(r3)
            if (r3 != 0) goto L3a
            r3 = r2
            goto L3b
        L3a:
            r3 = 0
        L3b:
            if (r3 == 0) goto L3e
            r1 = r0
        L3e:
            if (r1 == 0) goto L45
            double r0 = r1.doubleValue()
            goto L47
        L45:
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L47:
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineCursor r3 = r7.i4()
            double r3 = r3.getCurrentCursorOffset()
            pq0.a0 r5 = r7.o4()
            if (r5 == 0) goto L62
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView r6 = r7.n4()
            mq0.i r6 = r6.getTimelineLayoutType()
            float r5 = r5.s(r6)
            goto L64
        L62:
            r5 = 1065353216(0x3f800000, float:1.0)
        L64:
            double r5 = (double) r5
            double r3 = r3 / r5
            com.tencent.maas.model.time.MJTime r3 = com.tencent.maas.model.time.MJTime.fromSeconds(r3)
            double r4 = (double) r2
            double r4 = r4 / r0
            com.tencent.maas.model.time.MJTime r0 = r3.multi(r4)
            java.lang.String r1 = "multi(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.q6.m4():com.tencent.maas.model.time.MJTime");
    }

    public final ClipStorylineSegmentTimelineView n4() {
        ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView = this.D;
        if (clipStorylineSegmentTimelineView != null) {
            return clipStorylineSegmentTimelineView;
        }
        kotlin.jvm.internal.o.o("timelineView");
        throw null;
    }

    public final pq0.a0 o4() {
        return L3().f348262w;
    }

    public final void p4(MJID mjid) {
        pq0.a0 a0VarO4 = o4();
        if (a0VarO4 == null) {
            return;
        }
        pq0.r rVarK = a0VarO4.K(mjid);
        pq0.c cVar = rVarK instanceof pq0.c ? (pq0.c) rVarK : null;
        if (cVar == null) {
            return;
        }
        y8 y8VarG3 = G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        y8VarG3.g4(cVar.y(), true);
        a0VarO4.l(cVar);
        n4().n(mjid);
        d05.e.launchUI$default(this, null, null, new n6(this, mjid, null), 3, null);
    }

    public final void q4() {
        j5 j5Var = (j5) this.f65158w;
        boolean z16 = false;
        if (j5Var != null && j5Var.getUserActed$plugin_mj_template_release()) {
            z16 = true;
        }
        if (z16) {
            pb pbVarL3 = L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = getContext().getString(R.string.lm9);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
    }
}
