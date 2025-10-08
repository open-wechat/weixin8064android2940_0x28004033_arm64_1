package cp0;

import android.content.Intent;
import android.content.res.Configuration;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import js0.m7;

/* loaded from: classes6.dex */
public final class i1 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public kp0.f0 E;
    public final oh5.g F;
    public final List G;

    /* renamed from: y */
    public final oh5.g f204845y;

    /* renamed from: z */
    public final oh5.g f204846z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f204845y = oh5.h.a(new o(this));
        this.f204846z = oh5.h.a(new z0(this));
        this.A = oh5.h.a(new l(this));
        this.B = oh5.h.a(new m(this));
        this.C = oh5.h.a(new n(this));
        this.D = oh5.h.a(new g1(this));
        this.F = oh5.h.a(new f1(this));
        this.G = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e4(cp0.i1 r9, cp0.t6 r10, kotlin.coroutines.Continuation r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof cp0.k
            if (r0 == 0) goto L16
            r0 = r11
            cp0.k r0 = (cp0.k) r0
            int r1 = r0.f204874h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f204874h = r1
            goto L1b
        L16:
            cp0.k r0 = new cp0.k
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f204872f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f204874h
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L54
            if (r2 == r6) goto L47
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            kotlin.ResultKt.throwOnFailure(r11)
            goto L88
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            java.lang.Object r9 = r0.f204871e
            cp0.t6 r9 = (cp0.t6) r9
            java.lang.Object r10 = r0.f204870d
            cp0.i1 r10 = (cp0.i1) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L82
        L47:
            java.lang.Object r9 = r0.f204871e
            r10 = r9
            cp0.t6 r10 = (cp0.t6) r10
            java.lang.Object r9 = r0.f204870d
            cp0.i1 r9 = (cp0.i1) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L68
        L54:
            kotlin.ResultKt.throwOnFailure(r11)
            rq0.y8 r11 = r9.G3()
            r0.f204870d = r9
            r0.f204871e = r10
            r0.f204874h = r6
            java.lang.Object r11 = r11.U3(r0)
            if (r11 != r1) goto L68
            goto Lae
        L68:
            rq0.y8 r11 = r9.G3()
            java.lang.String r2 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r11, r2)
            r0.f204870d = r9
            r0.f204871e = r10
            r0.f204874h = r5
            r2 = 0
            java.lang.Object r11 = rq0.y8.k4(r11, r2, r0, r6, r7)
            if (r11 != r1) goto L7f
            goto Lae
        L7f:
            r8 = r10
            r10 = r9
            r9 = r8
        L82:
            pq0.a0 r11 = r10.k4()
            if (r11 != 0) goto L8a
        L88:
            r1 = r3
            goto Lae
        L8a:
            pq0.r r11 = r11.n()
            if (r11 != 0) goto L91
            goto L88
        L91:
            com.tencent.maas.moviecomposing.segments.Segment r11 = r11.f329847a
            boolean r2 = r11 instanceof com.tencent.maas.moviecomposing.segments.ClipSegment
            if (r2 == 0) goto L9a
            com.tencent.maas.moviecomposing.segments.ClipSegment r11 = (com.tencent.maas.moviecomposing.segments.ClipSegment) r11
            goto L9b
        L9a:
            r11 = r7
        L9b:
            if (r11 != 0) goto L9e
            goto L88
        L9e:
            rq0.y8 r10 = r10.G3()
            r0.f204870d = r7
            r0.f204871e = r7
            r0.f204874h = r4
            java.lang.Object r9 = r10.P3(r11, r9, r0)
            if (r9 != r1) goto L88
        Lae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.i1.e4(cp0.i1, cp0.t6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f4(cp0.i1 r4, java.util.List r5, kotlin.coroutines.Continuation r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof cp0.d1
            if (r0 == 0) goto L16
            r0 = r6
            cp0.d1 r0 = (cp0.d1) r0
            int r1 = r0.f204765f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f204765f = r1
            goto L1b
        L16:
            cp0.d1 r0 = new cp0.d1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.f204763d
            uh5.a r6 = uh5.a.f373049d
            int r1 = r0.f204765f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L46
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293216c
            cp0.e1 r1 = new cp0.e1
            r3 = 0
            r1.<init>(r5, r3)
            r0.f204765f = r2
            java.lang.Object r4 = kotlinx.coroutines.l.g(r4, r1, r0)
            if (r4 != r6) goto L46
            goto L4d
        L46:
            java.lang.String r5 = "withContext(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            r6 = r4
        L4d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.i1.f4(cp0.i1, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void l4(i1 i1Var, pq0.a0 a0Var, MJTime mJTime, int i16, Object obj) {
        pq0.v vVar;
        List list;
        if ((i16 & 2) != 0) {
            mJTime = null;
        }
        int i17 = (int) (i1Var.getContext().getResources().getDisplayMetrics().widthPixels * 0.5f);
        float f16 = 48;
        i1Var.j4().b(a0Var, new mq0.j(x3.d.a(i17, (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16), i17, 0), (int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * f16)), i1Var.getMainScope());
        i1Var.j4().setPlaybackStateListener(new e0(i1Var));
        i1Var.j4().setTimelineScaleListener(new g0(i1Var));
        i1Var.j4().setScrollTimeChangedListener(new j0(i1Var, a0Var));
        i1Var.j4().setTimelineDecorationButtonClickListener(new l0(i1Var));
        i1Var.j4().setLongPressSegmentListener(new n0(i1Var));
        i1Var.j4().setTimelineItemDecorationTrimListener(new s0(i1Var, a0Var));
        i1Var.j4().setScrollStateChangeListener(new v0(i1Var));
        i1Var.j4().setTapSelectSegmentListener(new w0(i1Var, a0Var));
        ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
        kotlinx.coroutines.x0 mainScope = i1Var.getMainScope();
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        pq0.a0 timelineVM = clipTimelineViewJ4.getTimelineVM();
        if (timelineVM != null && (vVar = timelineVM.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                clipTimelineViewJ4.getThumbnailProviderManager().d(rVar.f329848b);
                if (rVar.f329849c != bg.m.Transition) {
                    kotlinx.coroutines.l.d(mainScope, null, null, new jp0.l(clipTimelineViewJ4, rVar, null), 3, null);
                }
            }
        }
        i1Var.j4().setTransitionTappedCallback(new x0(a0Var, i1Var));
        i1Var.j4().setTransitionShadowedChecker$plugin_mj_template_release(new d0(a0Var, i1Var));
        if (mJTime != null) {
            i1Var.r4(mJTime);
        } else {
            i1Var.n4(i1Var.M3().R3());
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        j jVar = new j(getActivity());
        jVar.setShouldShowAssetAddingEntry(i4().m4().f65262f.f64647e);
        return jVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        j panel = (j) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        pq0.a0 a0VarK4 = k4();
        if (a0VarK4 == null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(this, false, 1, null);
        } else if (j4().getWidth() <= 0) {
            j4().getViewTreeObserver().addOnGlobalLayoutListener(new y0(this, a0VarK4));
        } else {
            l4(this, a0VarK4, null, 2, null);
        }
        panel.setOnEditOperationClickListener(new r(this));
        I3().f347884f.observe(Q3(), new s(this));
        pq0.a0 a0VarK42 = k4();
        if (a0VarK42 != null) {
            pq0.i0.m(a0VarK42);
            androidx.lifecycle.j0 j0Var = a0VarK42.f329796z;
            j0Var.setValue(null);
            j0Var.observe(Q3(), new v(this, panel, a0VarK42));
            a0VarK42.H();
            androidx.lifecycle.j0 j0Var2 = a0VarK42.f329795y;
            j0Var2.observe(Q3(), new x(this, a0VarK42));
            a0VarK42.A.observe(Q3(), new y(this));
            ((kp0.y) ((oh5.n) this.D).getValue()).f293469c.observe(Q3(), new z(this));
            a0VarK42.f329786p.observe(Q3(), new a0(panel));
            a0VarK42.f329785o.observe(Q3(), new b0(this, panel, a0VarK42));
            j0Var2.observe(Q3(), new c0(panel));
            a0VarK42.f329794x.observe(Q3(), new q(a0VarK42, this));
        }
        pq0.a0 a0VarK43 = k4();
        if (a0VarK43 == null) {
            return;
        }
        panel.setTimelineViewModel(a0VarK43);
        panel.J(a0VarK43.y());
        panel.F();
        if (k4() == null) {
            return;
        }
        double dS = r6.s(j4().getTimelineLayoutType()) * G3().G3().a4().toSeconds();
        j jVar = (j) this.f65158w;
        if (jVar != null) {
            jVar.B((int) dS);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        Timeline timelineI4 = L3().i4();
        if (timelineI4 != null) {
            rq0.p5 p5VarE3 = E3();
            int iB4 = L3().b4();
            int iD4 = L3().d4();
            p5VarE3.getClass();
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.g1(m7Var, timelineI4, iB4, iD4, null), 3, null);
        }
        i4().o4().c(jq0.q.f282086h);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        kq0.b entrance;
        j jVar = (j) this.f65158w;
        if (jVar != null && (entrance = jVar.getEntrance()) != null) {
            rq0.p5 p5VarE3 = E3();
            p5VarE3.getClass();
            String entryType = entrance.f293552d;
            kotlin.jvm.internal.o.g(entryType, "entryType");
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.o1(m7Var, entryType, null), 3, null);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new b1(this, null), 3, null);
    }

    public final lp0.f g4() {
        return (lp0.f) ((oh5.n) this.f204845y).getValue();
    }

    public final pq0.r h4() {
        pq0.a0 a0VarK4 = k4();
        if (a0VarK4 != null) {
            return a0VarK4.n();
        }
        return null;
    }

    public final rq0.c5 i4() {
        return (rq0.c5) ((oh5.n) this.f204846z).getValue();
    }

    public final ClipTimelineView j4() {
        Object value = ((oh5.n) this.F).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ClipTimelineView) value;
    }

    public final pq0.a0 k4() {
        return L3().f348262w;
    }

    public final boolean m4(Segment segment) {
        if ((segment != null ? segment.C() : null) != bg.m.ImageClip) {
            if ((segment != null ? segment.C() : null) != bg.m.MovieClip) {
                return false;
            }
        }
        return true;
    }

    public final void n4(MJTime currentTime) {
        kotlin.jvm.internal.o.g(currentTime, "currentTime");
        q4(currentTime);
        r4(currentTime);
        p4();
    }

    public final void o4() {
        G3().f4();
        pq0.a0 a0VarK4 = k4();
        pq0.r rVarN = a0VarK4 != null ? a0VarK4.n() : null;
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar == null) {
            return;
        }
        int iOrdinal = fVar.f329814j.ordinal();
        MJTime mJTimeA4 = iOrdinal != 1 ? iOrdinal != 2 ? G3().a4() : fVar.i().getEndTime() : fVar.h();
        MJTime mJTime = (MJTime) G3().D.getValue();
        if (mJTime == null) {
            mJTime = MJTime.InvalidTime;
        }
        if (mJTimeA4.isValid() && mJTime.isValid()) {
            M3().Y3(mJTimeA4, mJTime);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (2222 == i16 && i17 == -1) {
            ArrayList parcelableArrayListExtra = intent != null ? intent.getParcelableArrayListExtra("key_select_mix_media_list") : null;
            if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                return;
            }
            kotlinx.coroutines.l.d(getMainScope(), null, null, new p(this, parcelableArrayListExtra, null), 3, null);
        }
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        lp0.f fVarG4 = g4();
        kotlinx.coroutines.y0.d(fVarG4.f299027b, fVarG4 + " onCleared.", null, 2, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        pq0.a0 a0VarK4;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!R3() || (a0VarK4 = k4()) == null) {
            return;
        }
        l4(this, a0VarK4, null, 2, null);
    }

    public final void p4() {
        BaseTimelineView.i(j4(), false, 1, null);
    }

    public final void q4(MJTime mJTime) {
        pq0.a0 a0VarK4;
        pq0.a0 a0VarK42 = k4();
        if (a0VarK42 == null) {
            return;
        }
        a0VarK42.N(mJTime, true);
        pq0.r rVarN = a0VarK42.n();
        if ((rVarN != null ? rVarN.f329849c : null) != bg.m.Transition && (a0VarK4 = k4()) != null) {
            pq0.i0.a(a0VarK4, mJTime);
        }
        mJTime.toSeconds();
    }

    public final void r4(MJTime currentTime) {
        pq0.a0 a0VarK4;
        kotlin.jvm.internal.o.g(currentTime, "currentTime");
        if (currentTime.isNumeric() && (a0VarK4 = k4()) != null) {
            j4().g(a0VarK4.s(j4().getTimelineLayoutType()) * currentTime.toSeconds());
        }
    }
}
