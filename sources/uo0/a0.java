package uo0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import rq0.y8;

/* loaded from: classes6.dex */
public final class a0 implements rr0.j {

    /* renamed from: a */
    public MJTime f374554a;

    /* renamed from: b */
    public MJTime f374555b;

    /* renamed from: c */
    public q2 f374556c;

    /* renamed from: d */
    public final /* synthetic */ f0 f374557d;

    public a0(f0 f0Var) {
        this.f374557d = f0Var;
        MJTime mJTime = MJTime.InvalidTime;
        this.f374554a = mJTime;
        this.f374555b = mJTime;
    }

    @Override // rr0.j
    public void a(boolean z16) {
        f0 f0Var = this.f374557d;
        DurationModifyTimelineView durationModifyTimelineViewE4 = f0Var.e4();
        durationModifyTimelineViewE4.state = g0.f374574d;
        BaseTimelineView.i(durationModifyTimelineViewE4, false, 1, null);
        kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new y(f0Var, null), 3, null);
        DurationModifyTimelineView durationModifyTimelineViewE42 = f0Var.e4();
        MJTime moveToTime = this.f374555b;
        kotlin.jvm.internal.o.f(moveToTime, "moveToTime");
        BaseTimelineView.l(durationModifyTimelineViewE42, moveToTime, false, 2, null);
        this.f374555b = MJTime.InvalidTime;
    }

    @Override // rr0.j
    public void b(boolean z16, boolean z17) {
    }

    @Override // rr0.j
    public void c(boolean z16) {
        f0 f0Var = this.f374557d;
        f0Var.E3().U3();
        j();
        DurationModifyTimelineView durationModifyTimelineViewE4 = f0Var.e4();
        durationModifyTimelineViewE4.state = g0.f374575e;
        BaseTimelineView.i(durationModifyTimelineViewE4, false, 1, null);
    }

    @Override // rr0.j
    public void d() {
        f0 f0Var = this.f374557d;
        pq0.f fVar = f0Var.B;
        this.f374555b = fVar != null ? fVar.h() : f0Var.G3().Y3();
        y8 y8VarG3 = f0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        MJTime moveToTime = this.f374555b;
        kotlin.jvm.internal.o.f(moveToTime, "moveToTime");
        y8VarG3.h4(moveToTime, false, 0L);
    }

    @Override // rr0.j
    public void e() {
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0085  */
    @Override // rr0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            r11 = this;
            com.tencent.maas.model.time.MJTime r0 = r11.f374554a
            boolean r0 = r0.isValid()
            r1 = 1
            r2 = 0
            uo0.f0 r3 = r11.f374557d
            if (r0 != 0) goto L13
            com.tencent.maas.model.time.MJTime r0 = r11.f374554a
            kotlin.jvm.internal.o.d(r0)
            goto L8a
        L13:
            pq0.f r0 = r3.B
            if (r0 == 0) goto L25
            com.tencent.maas.model.time.MJTime r0 = r0.h()
            com.tencent.maas.model.time.MJTime r4 = r11.f374554a
            boolean r0 = r0.bigThan(r4)
            if (r0 != r1) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L37
            pq0.f r0 = r3.B
            if (r0 == 0) goto L31
            com.tencent.maas.model.time.MJTime r0 = r0.h()
            goto L33
        L31:
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.ZeroTime
        L33:
            kotlin.jvm.internal.o.d(r0)
            goto L8a
        L37:
            pq0.f r0 = r3.B
            if (r0 == 0) goto L61
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getEndTime()
            if (r0 == 0) goto L61
            com.tencent.maas.model.time.MJTime r4 = r11.f374554a
            java.lang.String r5 = "trimPreviewTime"
            kotlin.jvm.internal.o.f(r4, r5)
            boolean r5 = r0.smallThan(r4)
            if (r5 != 0) goto L5c
            boolean r0 = r0.equalsTo(r4)
            if (r0 == 0) goto L5a
            goto L5c
        L5a:
            r0 = r2
            goto L5d
        L5c:
            r0 = r1
        L5d:
            if (r0 != r1) goto L61
            r0 = r1
            goto L62
        L61:
            r0 = r2
        L62:
            if (r0 == 0) goto L85
            pq0.f r0 = r3.B
            if (r0 == 0) goto L7f
            com.tencent.maas.model.time.MJTimeRange r0 = r0.i()
            com.tencent.maas.model.time.MJTime r0 = r0.getEndTime()
            if (r0 == 0) goto L7f
            com.tencent.maas.model.time.MJTime r4 = new com.tencent.maas.model.time.MJTime
            r5 = 1
            r4.<init>(r5)
            com.tencent.maas.model.time.MJTime r0 = r0.sub(r4)
            if (r0 != 0) goto L81
        L7f:
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.ZeroTime
        L81:
            kotlin.jvm.internal.o.d(r0)
            goto L8a
        L85:
            com.tencent.maas.model.time.MJTime r0 = r11.f374554a
            kotlin.jvm.internal.o.d(r0)
        L8a:
            kotlinx.coroutines.x0 r4 = r3.getMainScope()
            r5 = 0
            r6 = 0
            uo0.z r7 = new uo0.z
            r10 = 0
            r7.<init>(r3, r0, r10)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView r4 = r3.e4()
            uo0.g0 r5 = uo0.g0.f374574d
            r4.state = r5
            com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView.i(r4, r2, r1, r10)
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView r1 = r3.e4()
            r1.k(r0, r2)
            rq0.u0 r0 = r3.C3()
            com.tencent.maas.moviecomposing.PlaybackSession r0 = r0.X3()
            if (r0 == 0) goto Lba
            r0.removeAllDecorationBoxes()
        Lba:
            com.tencent.maas.model.time.MJTime r0 = com.tencent.maas.model.time.MJTime.InvalidTime
            r11.f374554a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uo0.a0.f():void");
    }

    @Override // rr0.j
    public void g() {
        j();
        DurationModifyTimelineView durationModifyTimelineViewE4 = this.f374557d.e4();
        durationModifyTimelineViewE4.state = g0.f374576f;
        BaseTimelineView.i(durationModifyTimelineViewE4, false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00b9  */
    @Override // rr0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            r11 = this;
            uo0.f0 r0 = r11.f374557d
            pq0.f r1 = r0.B
            if (r1 != 0) goto L7
            return
        L7:
            lq0.a r2 = r1.f329814j
            int[] r3 = uo0.w.f374617a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 != r3) goto L1d
            com.tencent.maas.model.time.MJTimeRange r1 = r1.i()
            com.tencent.maas.model.time.MJTime r1 = r1.getEndTime()
            goto L21
        L1d:
            com.tencent.maas.model.time.MJTime r1 = r1.h()
        L21:
            kotlin.jvm.internal.o.d(r1)
            pq0.f r2 = r0.B
            if (r2 == 0) goto Lcf
            boolean r4 = r2.f329813i
            if (r4 != 0) goto L2e
            goto Lcf
        L2e:
            lq0.a r2 = r2.f329814j
            lq0.a r4 = lq0.a.f299241e
            java.util.List r5 = r0.C
            r6 = 1
            r8 = 8
            r10 = 0
            if (r2 != r4) goto L78
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r2 = r5.iterator()
        L41:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r2.next()
            r5 = r4
            uo0.o0 r5 = (uo0.o0) r5
            com.tencent.maas.model.time.MJTime r5 = r5.f374601a
            boolean r5 = r5.equalsTo(r1)
            if (r5 == 0) goto L41
            goto L58
        L57:
            r4 = r10
        L58:
            uo0.o0 r4 = (uo0.o0) r4
            if (r4 == 0) goto Lb9
            r0.j4(r1)
            boolean r2 = r4.f374602b
            if (r2 == 0) goto L64
            goto L70
        L64:
            com.tencent.maas.model.time.MJTime r2 = new com.tencent.maas.model.time.MJTime
            r2.<init>(r6)
            com.tencent.maas.model.time.MJTime r1 = r1.sub(r2)
            kotlin.jvm.internal.o.d(r1)
        L70:
            rq0.y8 r2 = r0.G3()
            r2.h4(r1, r3, r8)
            goto Lcf
        L78:
            lq0.a r4 = lq0.a.f299242f
            if (r2 != r4) goto Lb9
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.Iterator r2 = r5.iterator()
        L82:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L98
            java.lang.Object r4 = r2.next()
            r5 = r4
            uo0.o0 r5 = (uo0.o0) r5
            com.tencent.maas.model.time.MJTime r5 = r5.f374601a
            boolean r5 = r5.equalsTo(r1)
            if (r5 == 0) goto L82
            goto L99
        L98:
            r4 = r10
        L99:
            uo0.o0 r4 = (uo0.o0) r4
            if (r4 == 0) goto Lb9
            r0.j4(r1)
            boolean r2 = r4.f374602b
            if (r2 == 0) goto La5
            goto Lb1
        La5:
            com.tencent.maas.model.time.MJTime r2 = new com.tencent.maas.model.time.MJTime
            r2.<init>(r6)
            com.tencent.maas.model.time.MJTime r1 = r1.sub(r2)
            kotlin.jvm.internal.o.d(r1)
        Lb1:
            rq0.y8 r2 = r0.G3()
            r2.h4(r1, r3, r8)
            goto Lcf
        Lb9:
            r0.E = r10
            rq0.y8 r2 = r0.G3()
            r2.h4(r1, r3, r8)
            rq0.u0 r2 = r0.C3()
            com.tencent.maas.moviecomposing.PlaybackSession r2 = r2.X3()
            if (r2 == 0) goto Lcf
            r2.removeAllDecorationBoxes()
        Lcf:
            r11.f374554a = r1
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r0 = r0.f65158w
            uo0.a r0 = (uo0.a) r0
            if (r0 == 0) goto Lda
            r0.J()
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uo0.a0.h():void");
    }

    @Override // rr0.j
    public void i() {
    }

    public final void j() {
        pq0.f fVar;
        MJID mjid;
        f0 f0Var = this.f374557d;
        pq0.a0 a0VarF4 = f0Var.f4();
        if (a0VarF4 == null || (fVar = f0Var.B) == null || (mjid = fVar.f329848b) == null) {
            return;
        }
        pq0.r rVarK = a0VarF4.K(mjid);
        pq0.f fVar2 = rVarK instanceof pq0.f ? (pq0.f) rVarK : null;
        if (fVar2 == null) {
            return;
        }
        q2 q2Var = this.f374556c;
        boolean z16 = false;
        if (q2Var != null && !((b3) q2Var).Q()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        this.f374556c = kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new x(a0VarF4, fVar2, f0Var, null), 3, null);
    }
}
