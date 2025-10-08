package rq0;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.model.MJSpatialInfo;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class u0 extends ao0.p {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public View D;
    public View E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public final Rect f348364J;
    public final Rect K;
    public final Vec2 L;
    public MJTimeRange M;

    /* renamed from: w */
    public final Map f348365w;

    /* renamed from: x */
    public final no0.j f348366x;

    /* renamed from: y */
    public final oh5.g f348367y;

    /* renamed from: z */
    public final oh5.g f348368z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348365w = new LinkedHashMap();
        no0.i iVar = no0.g.f312950a;
        no0.e eVar = no0.e.f312946d;
        no0.e eVar2 = no0.e.f312945c;
        this.f348366x = new no0.j(eVar, eVar, eVar2);
        this.f348367y = oh5.h.a(new n0(this));
        this.f348368z = oh5.h.a(new t0(this));
        this.A = oh5.h.a(new r0(this));
        this.B = oh5.h.a(new o0(this));
        this.C = oh5.h.a(new h0(this));
        this.F = oh5.h.a(new k0(this));
        this.G = oh5.h.a(new j0(this));
        this.H = oh5.h.a(new p0(this));
        this.I = oh5.h.a(new i0(this));
        this.f348364J = new Rect();
        this.K = new Rect();
        this.L = new Vec2();
        for (Map.Entry entry : ((LinkedHashMap) ph5.c1.k(new oh5.l(bg.m.ContentDesc, new no0.j(eVar, eVar2, eVar2)), new oh5.l(bg.m.MovieTitle, new no0.j(eVar, eVar2, eVar2)), new oh5.l(bg.m.FancyText, new no0.j(eVar, eVar, eVar2)), new oh5.l(bg.m.WhenWhere, new no0.j(eVar, eVar, eVar2)), new oh5.l(bg.m.Music, new no0.j(eVar, eVar, eVar2)), new oh5.l(bg.m.Narration, new no0.j(eVar, eVar2, eVar2)), new oh5.l(bg.m.Caption, new no0.j(eVar, eVar2, eVar2)))).entrySet()) {
            bg.m segmentType = (bg.m) entry.getKey();
            no0.j options = (no0.j) entry.getValue();
            kotlin.jvm.internal.o.g(segmentType, "segmentType");
            kotlin.jvm.internal.o.g(options, "options");
            this.f348365w.put(segmentType, options);
        }
    }

    public static final void O3(u0 u0Var, Segment segment, boolean z16) {
        no0.e eVar;
        no0.e eVar2;
        no0.e eVar3;
        PlaybackSession playbackSessionX3 = u0Var.X3();
        if (playbackSessionX3 == null) {
            return;
        }
        d0 d0VarB3 = u0Var.B3();
        bg.m mVarC = segment.C();
        kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
        d0VarB3.getClass();
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q qVar = (com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q) d0VarB3.R3().k4().f438117b.j();
        boolean z17 = (qVar == null ? false : qVar instanceof com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.r) && com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.a(qVar);
        boolean z18 = (qVar != null ? qVar.getPanelLevel() : null) == kq0.d.f293555g;
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "getHandleBoxShowOptionsForSegment: isInEditing = " + z17 + ", isFirstPanelShown = " + z18, null);
        if (z17) {
            u0 u0VarC3 = d0VarB3.C3();
            u0VarC3.getClass();
            no0.j jVar = (no0.j) ((LinkedHashMap) u0VarC3.f348365w).get(mVarC);
            if (jVar == null || (eVar2 = jVar.f312956c) == null) {
                eVar = u0VarC3.f348366x.f312956c;
                eVar3 = eVar;
            }
            eVar3 = eVar2;
        } else if (z17 || !z18) {
            u0 u0VarC32 = d0VarB3.C3();
            u0VarC32.getClass();
            no0.j jVar2 = (no0.j) ((LinkedHashMap) u0VarC32.f348365w).get(mVarC);
            if (jVar2 == null || (eVar2 = jVar2.f312954a) == null) {
                eVar = u0VarC32.f348366x.f312954a;
                eVar3 = eVar;
            }
            eVar3 = eVar2;
        } else {
            u0 u0VarC33 = d0VarB3.C3();
            u0VarC33.getClass();
            no0.j jVar3 = (no0.j) ((LinkedHashMap) u0VarC33.f348365w).get(mVarC);
            if (jVar3 == null || (eVar2 = jVar3.f312955b) == null) {
                eVar = u0VarC33.f348366x.f312955b;
                eVar3 = eVar;
            }
            eVar3 = eVar2;
        }
        if (segment.y() && segment.x()) {
            kotlinx.coroutines.l.d(u0Var.getMainScope(), null, null, new q0(z16, u0Var, eVar3, segment, playbackSessionX3, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(rq0.u0 r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof rq0.s0
            if (r0 == 0) goto L16
            r0 = r12
            rq0.s0 r0 = (rq0.s0) r0
            int r1 = r0.f348323g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f348323g = r1
            goto L1b
        L16:
            rq0.s0 r0 = new rq0.s0
            r0.<init>(r10, r12)
        L1b:
            r7 = r0
            java.lang.Object r12 = r7.f348321e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f348323g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r10 = r7.f348320d
            rq0.u0 r10 = (rq0.u0) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L72
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.throwOnFailure(r12)
            jq0.k r12 = r10.T3()
            r12.e()
            com.tencent.maas.moviecomposing.PlaybackSession r12 = r10.X3()
            if (r12 == 0) goto L4a
            r12.disableHandleBox()
        L4a:
            com.tencent.maas.moviecomposing.PlaybackSession r12 = r10.X3()
            if (r12 == 0) goto L53
            r12.removeHandleBox()
        L53:
            if (r11 == 0) goto L72
            rq0.y8 r1 = r10.G3()
            java.lang.String r11 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r1, r11)
            r11 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 31
            r9 = 0
            r7.f348320d = r10
            r7.f348323g = r2
            r2 = r11
            java.lang.Object r11 = rq0.y8.i4(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r11 != r0) goto L72
            goto L77
        L72:
            r11 = 0
            r10.M = r11
            oh5.f0 r0 = oh5.f0.f319900a
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.u0.P3(rq0.u0, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void Q3(u0 u0Var) {
        if (u0Var.W3().u4()) {
            yo0.e.b((yo0.e) ((oh5.n) u0Var.W3().B).getValue(), false, 1, null);
        }
    }

    public static /* synthetic */ void c4(u0 u0Var, MJID mjid, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        if ((i16 & 4) != 0) {
            z17 = true;
        }
        u0Var.b4(mjid, z16, z17);
    }

    public final void R3(boolean z16) {
        if (U3().d()) {
            S3().e(z16);
        }
    }

    public final no0.c S3() {
        return (no0.c) ((oh5.n) this.I).getValue();
    }

    public final jq0.k T3() {
        return (jq0.k) ((oh5.n) this.G).getValue();
    }

    public final g0 U3() {
        return (g0) ((oh5.n) this.F).getValue();
    }

    public final List V3(bg.m type) {
        Vec2 vec2C = U3().c();
        no0.i iVar = no0.g.f312950a;
        MJSpatialInfo mJSpatialInfo = new MJSpatialInfo(1.0f, 0.0f, new Vec2(0.0f, 11.0f), new Vec2(0.5f, 0.5f));
        mJSpatialInfo.setPosition(new Vec2(mJSpatialInfo.getPosition().f29312x, mJSpatialInfo.getPosition().f29313y / vec2C.f29313y));
        float f16 = 9.0f / vec2C.f29312x;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(type, "type");
        switch (type) {
            case None:
            case Transition:
            case MovieClip:
            case VideoClip:
            case ImageClip:
            case Emoticon:
                return ph5.p0.f327427d;
            case MovieTitle:
                return no0.g.d(no0.g.c(context, R.string.m_i), mJSpatialInfo, f16);
            case ContentDesc:
                return no0.g.d(no0.g.c(context, R.string.m_g), mJSpatialInfo, f16);
            case FancyText:
                return no0.g.d(no0.g.c(context, R.string.m_h), mJSpatialInfo, f16);
            case WhenWhere:
                return no0.g.d(no0.g.c(context, R.string.m_l), mJSpatialInfo, f16);
            case Music:
                return no0.g.d(no0.g.c(context, R.string.m_j), mJSpatialInfo, f16);
            case Narration:
                return no0.g.d(no0.g.c(context, R.string.m_k), mJSpatialInfo, f16);
            case Caption:
                return no0.g.d(no0.g.c(context, R.string.m_f), mJSpatialInfo, f16);
            default:
                throw new oh5.j();
        }
    }

    public final c5 W3() {
        return (c5) ((oh5.n) this.f348367y).getValue();
    }

    public final PlaybackSession X3() {
        return G3().b4();
    }

    public final boolean Y3(MJID segmentID) {
        Object next;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        no0.c cVarS3 = S3();
        cVarS3.getClass();
        ArrayList arrayList = cVarS3.f312944d;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((no0.a) next).f312936a.f29972a, segmentID)) {
                break;
            }
        }
        return next != null;
    }

    public final void a4() {
        no0.c cVarS3;
        no0.a aVarH;
        ElementSegment elementSegment;
        if (!U3().d() || (aVarH = (cVarS3 = S3()).h()) == null || (elementSegment = aVarH.f312936a) == null) {
            return;
        }
        cVarS3.n(elementSegment);
        g0 g0Var = (g0) cVarS3.f312941a;
        g0Var.getClass();
        O3(g0Var.f347947a, elementSegment, false);
    }

    public final void b4(MJID segmentId, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(segmentId, "segmentId");
        no0.c cVarS3 = S3();
        cVarS3.getClass();
        cVarS3.r(segmentId, null, z16, z17);
    }

    public final void d4(MJID segmentID, boolean z16) {
        pq0.v vVar;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var == null || (vVar = a0Var.f329777g) == null || !vVar.b(segmentID) || Y3(segmentID)) {
            return;
        }
        b4(segmentID, false, z16);
    }

    @Override // ao0.p, com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        this.E = contentView.findViewById(R.id.s3j);
        this.D = contentView.findViewById(R.id.q8q);
        G3().F.observe(getActivity(), new l0(this));
        G3().A.observe(getActivity(), new m0(this));
    }
}
