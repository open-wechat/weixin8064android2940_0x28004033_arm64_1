package rr0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import cp0.k0;
import cp0.l0;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import pq0.a0;
import pq0.i0;
import pq0.r;
import sr0.y2;
import sr0.z2;

/* loaded from: classes12.dex */
public final class q extends m2 implements qr0.m {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final int E;
    public float F;
    public mq0.c G;
    public final PointF H;
    public final PointF I;

    /* renamed from: J */
    public final PointF f348676J;
    public boolean K;
    public boolean L;
    public MJID M;
    public MJID N;
    public final RectF P;
    public final RectF Q;
    public final oh5.g R;
    public boolean S;

    /* renamed from: d */
    public final Context f348677d;

    /* renamed from: e */
    public final BaseTimelineView f348678e;

    /* renamed from: f */
    public final a0 f348679f;

    /* renamed from: g */
    public final mq0.h f348680g;

    /* renamed from: h */
    public i f348681h;

    /* renamed from: i */
    public f f348682i;

    /* renamed from: m */
    public j f348683m;

    /* renamed from: n */
    public h f348684n;

    /* renamed from: o */
    public final oh5.g f348685o;

    /* renamed from: p */
    public final ArrayList f348686p;

    /* renamed from: q */
    public final Rect f348687q;

    /* renamed from: r */
    public final Rect f348688r;

    /* renamed from: s */
    public final oh5.g f348689s;

    /* renamed from: t */
    public di5.l f348690t;

    /* renamed from: u */
    public boolean f348691u;

    /* renamed from: v */
    public MJID f348692v;

    /* renamed from: w */
    public long f348693w;

    /* renamed from: x */
    public final int f348694x;

    /* renamed from: y */
    public final d f348695y;

    /* renamed from: z */
    public final List f348696z;

    public q(Context context, BaseTimelineView timelineView, a0 timelineVM, mq0.h layoutCalc, e autoScrolledListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(timelineView, "timelineView");
        kotlin.jvm.internal.o.g(timelineVM, "timelineVM");
        kotlin.jvm.internal.o.g(layoutCalc, "layoutCalc");
        kotlin.jvm.internal.o.g(autoScrolledListener, "autoScrolledListener");
        this.f348677d = context;
        this.f348678e = timelineView;
        this.f348679f = timelineVM;
        this.f348680g = layoutCalc;
        this.f348685o = oh5.h.a(new o(this));
        this.f348686p = new ArrayList();
        this.f348687q = new Rect();
        this.f348688r = new Rect();
        this.f348689s = oh5.h.a(new n(this));
        this.f348693w = -1L;
        this.f348694x = ViewConfiguration.getDoubleTapTimeout();
        this.f348695y = new d(timelineView, 50.0d, new l(this), layoutCalc);
        this.f348696z = new ArrayList();
        this.E = (int) (js4.m.a(a3.f181960a).getDisplayMetrics().density * 30);
        this.F = -1.0f;
        this.H = new PointF();
        this.I = new PointF();
        this.f348676J = new PointF();
        this.P = new RectF();
        this.Q = new RectF();
        this.R = oh5.h.a(new p(this));
    }

    @Override // androidx.recyclerview.widget.m2
    public void g(Canvas c16, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        BaseTimelineView baseTimelineView = this.f348678e;
        this.f348688r.set((int) baseTimelineView.getScrolledX(), 0, ((int) baseTimelineView.getScrolledX()) + l(), baseTimelineView.getHeight());
        a0 a0Var = this.f348679f;
        pq0.o oVarO = a0Var.o();
        BaseTimelineView baseTimelineView2 = this.f348678e;
        z2 z2Var = new z2(baseTimelineView2, this.f348679f, this.f348680g, this.f348688r, mq0.b.b(baseTimelineView2.getInsets().f419668a, baseTimelineView.getInsets().f419669b, (baseTimelineView.getTimelineViewContentWidth() - baseTimelineView.getInsets().f419668a) - baseTimelineView.getInsets().f419670c, baseTimelineView.getStorylineHeight()), oVarO);
        mq0.h hVar = this.f348680g;
        float f16 = -((float) hVar.f306224f);
        int iSave = c16.save();
        c16.translate(f16, 0.0f);
        try {
            Iterator it = this.f348686p.iterator();
            while (it.hasNext()) {
                ((tr0.c) it.next()).c(c16, z2Var);
            }
            c16.restoreToCount(iSave);
            r rVarN = a0Var.n();
            if (rVarN == null || !a0Var.A()) {
                return;
            }
            Rect rectD = hVar.d(rVarN.f329848b, rVarN.f329850d);
            int iWidth = rectD.width();
            float f17 = rectD.left;
            float f18 = rectD.right;
            float f19 = rectD.top;
            float f26 = rectD.bottom;
            RectF rectF = this.P;
            float fM = f17 - m();
            float fM2 = f19 - m();
            int iM = m();
            int i16 = iWidth / 2;
            if (iM > i16) {
                iM = i16;
            }
            rectF.set(fM, fM2, f17 + iM, m() + f26);
            RectF rectF2 = this.Q;
            int iM2 = m();
            if (iM2 <= i16) {
                i16 = iM2;
            }
            rectF2.set(f18 - i16, f19 - m(), f18 + m(), f26 + m());
        } catch (Throwable th6) {
            c16.restoreToCount(iSave);
            throw th6;
        }
    }

    public final boolean h(float f16, MJID mjid) {
        a0 timelineViewModel = this.f348679f;
        r rVarN = timelineViewModel.n();
        r rVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (rVar == null) {
            return false;
        }
        int iOrdinal = rVar.f329849c.ordinal();
        mq0.h layoutCalc = this.f348680g;
        switch (iOrdinal) {
            case 1:
            case 2:
            case 3:
            case 4:
                return false;
            case 5:
            case 7:
            case 8:
            case 9:
                Rect rectB = layoutCalc.b(mjid, false);
                if (rectB.isEmpty()) {
                    return false;
                }
                mq0.f fVar = layoutCalc.f306222d;
                return (((f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) < 0 && rectB.left <= fVar.f306211r.f419668a) || ((f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) > 0 && rectB.right >= layoutCalc.e() - fVar.f306211r.f419670c)) ? false : true;
            case 6:
            case 10:
            default:
                return true;
            case 11:
                pq0.q qVar = rVar instanceof pq0.q ? (pq0.q) rVar : null;
                if (qVar == null) {
                    return false;
                }
                kotlin.jvm.internal.o.g(timelineViewModel, "timelineViewModel");
                kotlin.jvm.internal.o.g(layoutCalc, "layoutCalc");
                Rect rectB2 = layoutCalc.b(qVar.f329848b, false);
                Rect rect = new Rect();
                if (rectB2.isEmpty()) {
                    return false;
                }
                int i16 = (int) f16;
                rect.set(rectB2.left + i16, rectB2.top, rectB2.right + i16, rectB2.bottom);
                mq0.f fVar2 = layoutCalc.f306222d;
                boolean z16 = f16 < 0.0f && rectB2.left <= fVar2.f306211r.f419668a;
                boolean z17 = f16 > 0.0f && rectB2.right >= layoutCalc.e() - fVar2.f306211r.f419670c;
                if (qVar.G(timelineViewModel)) {
                    if (z16 || z17) {
                        return false;
                    }
                } else if (z16 || z17 || qVar.H(rect, timelineViewModel, layoutCalc)) {
                    return false;
                }
                return true;
            case 12:
                pq0.b bVar = rVar instanceof pq0.b ? (pq0.b) rVar : null;
                if (bVar == null) {
                    return false;
                }
                kotlin.jvm.internal.o.g(timelineViewModel, "timelineViewModel");
                kotlin.jvm.internal.o.g(layoutCalc, "layoutCalc");
                Rect rectB3 = layoutCalc.b(bVar.f329848b, false);
                Rect rect2 = new Rect();
                if (rectB3.isEmpty()) {
                    return false;
                }
                int i17 = (int) f16;
                rect2.set(rectB3.left + i17, rectB3.top, rectB3.right + i17, rectB3.bottom);
                mq0.f fVar3 = layoutCalc.f306222d;
                boolean z18 = f16 < 0.0f && rectB3.left <= fVar3.f306211r.f419668a;
                boolean z19 = f16 > 0.0f && rectB3.right >= layoutCalc.e() - fVar3.f306211r.f419670c;
                if (bVar.D(timelineViewModel)) {
                    if (z18 || z19) {
                        return false;
                    }
                } else if (z18 || z19 || bVar.E(rect2, timelineViewModel, layoutCalc)) {
                    return false;
                }
                return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x032f A[PHI: r10
  0x032f: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v3 boolean), (r10v3 boolean) binds: [B:425:0x0324, B:427:0x032a, B:406:0x02d1, B:408:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v3, types: [pq0.f] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(float r17) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rr0.q.i(float):boolean");
    }

    public final void j(MJID mjid, float f16, g moveType) {
        pq0.f fVar;
        Rect rectB;
        mq0.c cVar = this.G;
        if (cVar == null || (fVar = cVar.f306186f) == null || !h(f16, mjid)) {
            return;
        }
        mq0.c cVar2 = this.G;
        mq0.h hVar = this.f348680g;
        if (cVar2 == null || (rectB = cVar2.f306182b) == null) {
            rectB = hVar.b(mjid, false);
        }
        float f17 = hVar.f306222d.f306211r.f419668a;
        float fE = hVar.e() - hVar.f306222d.f306211r.f419670c;
        int iWidth = rectB.width();
        this.f348691u = true;
        float f18 = rectB.left + (this.f348676J.x - this.H.x);
        a0 a0Var = this.f348679f;
        MJTime startTime = f18 <= f17 ? a0Var.q().getStartTime() : ((float) iWidth) + f18 >= fE ? a0Var.q().getEndTime().sub(fVar.g()) : MJTime.fromSeconds((f18 - f17) / a0Var.s(this.f348678e.getTimelineLayoutType()));
        kotlin.jvm.internal.o.d(startTime);
        r rVarN = a0Var.n();
        Segment segment = rVarN != null ? rVarN.f329847a : null;
        ElementSegment elementSegment = segment instanceof ElementSegment ? (ElementSegment) segment : null;
        if (elementSegment != null) {
            MJID mjid2 = this.N;
            MJID mjid3 = elementSegment.f29972a;
            if (kotlin.jvm.internal.o.b(mjid3, mjid2)) {
                kotlin.jvm.internal.o.f(mjid3, "getSegmentID(...)");
                kotlin.jvm.internal.o.g(moveType, "moveType");
                a0Var.f329772b.u(mjid3, null, startTime);
                int iOrdinal = moveType.ordinal();
                if (iOrdinal == 0) {
                    EnumSet enumSetOf = EnumSet.of(nq0.d.f313321f);
                    kotlin.jvm.internal.o.f(enumSetOf, "of(...)");
                    a0Var.J(enumSetOf, null);
                } else if (iOrdinal == 1) {
                    EnumSet enumSetOf2 = EnumSet.of(nq0.d.f313321f);
                    kotlin.jvm.internal.o.f(enumSetOf2, "of(...)");
                    a0Var.J(enumSetOf2, nq0.e.f313326g);
                }
            }
        }
        j jVar = this.f348683m;
        if (jVar != null) {
            jVar.d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0065 A[PHI: r2
  0x0065: PHI (r2v55 float) = (r2v54 float), (r2v59 float) binds: [B:202:0x0063, B:199:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x03ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(mq0.c r20, com.tencent.maas.moviecomposing.segments.ElementSegment r21, float r22, rr0.k r23) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rr0.q.k(mq0.c, com.tencent.maas.moviecomposing.segments.ElementSegment, float, rr0.k):void");
    }

    public final int l() {
        return ((Number) ((oh5.n) this.f348689s).getValue()).intValue();
    }

    public final int m() {
        return ((Number) ((oh5.n) this.R).getValue()).intValue();
    }

    public boolean n(MotionEvent e16) {
        MJID mjid;
        y2 y2Var;
        MJID mjid2;
        i iVar;
        kotlin.jvm.internal.o.g(e16, "e");
        if (!this.A) {
            return false;
        }
        double x16 = e16.getX();
        BaseTimelineView baseTimelineView = this.f348678e;
        int scrolledX = (int) (x16 + baseTimelineView.getScrolledX());
        int y16 = (int) e16.getY();
        boolean z16 = this.K;
        mq0.h hVar = this.f348680g;
        if (!z16 && !this.L) {
            ConcurrentHashMap concurrentHashMap = hVar.f306223e;
            if (concurrentHashMap.isEmpty()) {
                y2Var = null;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (((RectF) entry.getValue()).contains(scrolledX, y16)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                y2Var = (y2) n0.W(linkedHashMap.keySet());
            }
            if (y2Var != null && (iVar = this.f348681h) != null) {
                l0 l0Var = (l0) iVar;
                if (k0.f204875a[y2Var.ordinal()] == 1) {
                    l0Var.f204892a.F3().V3(kq0.b.f293544e);
                }
                return true;
            }
            Iterator it = ((LinkedHashMap) hVar.f306222d.f306208o).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    mjid2 = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                mjid2 = ((Rect) entry2.getValue()).contains(scrolledX, y16) ? (MJID) entry2.getKey() : null;
                if (mjid2 != null) {
                    break;
                }
            }
            if (mjid2 != null && this.f348690t != null) {
                h hVar2 = this.f348684n;
                if (hVar2 != null) {
                    hVar2.a(mjid2);
                }
                di5.l lVar = this.f348690t;
                if (lVar != null) {
                    lVar.invoke(mjid2);
                }
                return true;
            }
        }
        Iterator it5 = ((LinkedHashMap) hVar.f306222d.f306207n).entrySet().iterator();
        while (true) {
            if (!it5.hasNext()) {
                mjid = null;
                break;
            }
            Map.Entry entry3 = (Map.Entry) it5.next();
            mjid = ((Rect) entry3.getValue()).contains(scrolledX, y16) ? (MJID) entry3.getKey() : null;
            if (mjid != null) {
                break;
            }
        }
        a0 a0Var = this.f348679f;
        r rVarK = a0Var.K(mjid);
        if ((rVarK != null ? rVarK.f329849c : null) == bg.m.Transition) {
            return true;
        }
        if (this.D && rVarK != null) {
            bg.m mVar = bg.m.ImageClip;
            bg.m mVar2 = rVarK.f329849c;
            if (mVar2 == mVar || mVar2 == bg.m.MovieClip) {
                mjid = null;
            }
        }
        if (mjid != null) {
            mjid.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!kotlin.jvm.internal.o.b(mjid, this.f348692v) || jCurrentTimeMillis - this.f348693w >= this.f348694x) {
                this.f348692v = mjid;
                this.f348693w = jCurrentTimeMillis;
                if (!this.K && !this.L) {
                    i0.j(a0Var, mjid);
                    h hVar3 = this.f348684n;
                    if (hVar3 != null) {
                        hVar3.a(mjid);
                    }
                }
            } else {
                this.f348692v = null;
                this.f348693w = -1L;
                h hVar4 = this.f348684n;
                if (hVar4 != null) {
                    hVar4.b(mjid);
                }
            }
        } else if (!this.K && !this.L) {
            i0.l(a0Var);
        }
        baseTimelineView.post(new m(this));
        return true;
    }

    public void o(MotionEvent e16) {
        j jVar;
        kotlin.jvm.internal.o.g(e16, "e");
        this.f348695y.f348663f = false;
        a0 a0Var = this.f348679f;
        int iOrdinal = a0Var.r().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) {
            a0Var.n();
            String str = z.f182616a;
            boolean z16 = this.K;
            if (z16 || this.L) {
                j jVar2 = this.f348683m;
                if (jVar2 != null) {
                    jVar2.b(z16, this.f348691u);
                }
                i0.i(a0Var);
                j jVar3 = this.f348683m;
                if (jVar3 != null) {
                    jVar3.f();
                }
            }
            if (this.N != null && (jVar = this.f348683m) != null) {
                jVar.a(this.f348691u);
            }
            this.f348678e.post(new m(this));
        }
        this.f348691u = false;
        this.G = null;
        this.K = false;
        this.L = false;
        this.N = null;
        this.M = null;
    }

    public final void p(List timelineDrawerList) {
        kotlin.jvm.internal.o.g(timelineDrawerList, "timelineDrawerList");
        ArrayList arrayList = this.f348686p;
        arrayList.clear();
        arrayList.addAll(timelineDrawerList);
    }

    public final void q(r rVar) {
        boolean zL = rVar.l();
        MJID mjid = rVar.f329848b;
        if (zL) {
            this.M = mjid;
            return;
        }
        a0 a0Var = this.f348679f;
        r rVarN = a0Var.n();
        if (kotlin.jvm.internal.o.b(mjid, rVarN != null ? rVarN.f329848b : null)) {
            r rVarN2 = a0Var.n();
            if ((rVarN2 != null ? rVarN2.f329851e : null) == lq0.b.f299245e) {
                this.M = mjid;
            }
        }
    }

    public boolean r() {
        return this.K || this.L || this.N != null;
    }

    public final void s(b direction, c touchType) {
        Objects.toString(direction);
        Objects.toString(touchType);
        BaseTimelineView baseTimelineView = this.f348678e;
        baseTimelineView.getScrolledX();
        baseTimelineView.getTimelineViewContentWidth();
        l();
        baseTimelineView.getTimelineViewContentWidth();
        d dVar = this.f348695y;
        dVar.getClass();
        kotlin.jvm.internal.o.g(direction, "direction");
        kotlin.jvm.internal.o.g(touchType, "touchType");
        dVar.f348664g = direction;
        dVar.f348663f = true;
        qr0.k.b(dVar);
    }
}
