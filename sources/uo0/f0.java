package uo0;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class f0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public MJTimeRange A;
    public pq0.f B;
    public final List C;
    public final Map D;
    public MJTime E;
    public final r F;
    public final a0 G;
    public final s H;
    public final c0 I;

    /* renamed from: J, reason: collision with root package name */
    public final o f374570J;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f374571y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f374572z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f374571y = oh5.h.a(new d0(this));
        this.f374572z = oh5.h.a(new e0(this));
        this.A = MJTimeRange.ZeroTimeRange;
        this.C = new ArrayList();
        this.D = new LinkedHashMap();
        this.F = new r(this);
        this.G = new a0(this);
        this.H = new s(this);
        this.I = new c0(this);
        this.f374570J = new o(this);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a(getContext());
    }

    public final DurationModifyTimelineView e4() {
        Object value = ((oh5.n) this.f374571y).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (DurationModifyTimelineView) value;
    }

    public final pq0.a0 f4() {
        return L3().f348262w;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /* renamed from: g4, reason: merged with bridge method [inline-methods] */
    public void U3(a panel) {
        pq0.f fVar;
        androidx.lifecycle.j0 j0Var;
        androidx.lifecycle.j0 j0Var2;
        kotlin.jvm.internal.o.g(panel, "panel");
        pq0.a0 a0VarF4 = f4();
        if (a0VarF4 == null) {
            return;
        }
        Object objP3 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(this, "key_dest_segment_id", null, 2, null);
        MJID mjid = objP3 instanceof MJID ? (MJID) objP3 : null;
        if (mjid == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            mjid = null;
        }
        if (mjid == null) {
            return;
        }
        pq0.r rVarK = a0VarF4.K(mjid);
        pq0.f fVar2 = rVarK instanceof pq0.f ? (pq0.f) rVarK : null;
        if (fVar2 == null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(this, false, 1, null);
            return;
        }
        this.B = fVar2;
        this.A = new MJTimeRange(fVar2.h(), fVar2.g());
        pq0.a0 a0VarF42 = f4();
        if (a0VarF42 != null) {
            ArrayList arrayList = (ArrayList) this.C;
            arrayList.clear();
            ((LinkedHashMap) this.D).clear();
            Iterator it = ((ArrayList) a0VarF42.f329777g.f329858f).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                if (!rVar.l() && (rVar instanceof pq0.f)) {
                    MJID mjid2 = rVar.f329848b;
                    if (!kotlin.jvm.internal.o.b(mjid2, fVar2.f329848b) && !(rVar instanceof pq0.o)) {
                        if (rVar instanceof pq0.q) {
                            h4(a0VarF42, (pq0.f) rVar, ((pq0.q) rVar).F());
                        } else if (rVar instanceof pq0.b) {
                            pq0.f fVar3 = (pq0.f) rVar;
                            pq0.b bVar = (pq0.b) rVar;
                            h4(a0VarF42, fVar3, bVar.y(bVar.A()));
                        } else {
                            arrayList.add(new o0(rVar.h(), true));
                            MJTime endTime = rVar.i().getEndTime();
                            kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
                            arrayList.add(new o0(endTime, false));
                            i4(rVar.h().getFlicks(), mjid2);
                            i4(rVar.i().getEndTime().getFlicks(), mjid2);
                        }
                    }
                }
            }
        }
        oh5.g gVar = this.f374572z;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setOnClickListener(new g(this));
        a aVar = (a) this.f65158w;
        if (aVar != null) {
            Object value2 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z.b(aVar, (TextView) value2, null);
        }
        f4();
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        pq0.a0 a0VarF43 = f4();
        if (a0VarF43 != null) {
            e4().post(new h(this, a0VarF43, mjid));
        }
        pq0.a0 a0VarF44 = f4();
        if (a0VarF44 != null) {
            pq0.i0.m(a0VarF44);
        }
        pq0.a0 a0VarF45 = f4();
        if (a0VarF45 != null) {
            a0VarF45.H();
        }
        pq0.a0 a0VarF46 = f4();
        if (a0VarF46 != null && (j0Var2 = a0VarF46.f329795y) != null) {
            j0Var2.observe(Q3(), new d(this));
        }
        pq0.a0 a0VarF47 = f4();
        if (a0VarF47 != null && (j0Var = a0VarF47.A) != null) {
            j0Var.observe(Q3(), new e(this));
        }
        I3().f347884f.observe(Q3(), new f(this));
        pq0.a0 a0VarF48 = f4();
        if (a0VarF48 != null && (fVar = this.B) != null) {
            pq0.r rVarN = a0VarF48.n();
            if (!kotlin.jvm.internal.o.b(rVarN != null ? rVarN.f329848b : null, fVar.f329848b)) {
                pq0.i0.k(a0VarF48, fVar);
            }
            if (a0VarF48.r() != lq0.e.f299260i) {
                pq0.i0.m(a0VarF48);
                pq0.i0.k(a0VarF48, fVar);
            }
        }
        panel.H();
        panel.I(new j(this), new l(this));
    }

    public final void h4(pq0.a0 a0Var, pq0.f fVar, List list) {
        MJTime mJTimeH = fVar.h();
        MJTime endTime = fVar.i().getEndTime();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CaptionItem captionItem = (CaptionItem) it.next();
            MJTime mJTimeB = a0Var.f329772b.b(captionItem.getTimeRange().getStartTime().add(mJTimeH));
            kotlin.jvm.internal.o.f(mJTimeB, "alignTimeToVideoFrameBoundaryForward(...)");
            MJTime mJTimeA = ao0.v.a(mJTimeB, mJTimeH);
            kotlin.jvm.internal.o.d(endTime);
            MJTime mJTimeB2 = ao0.v.b(mJTimeA, endTime);
            MJTime mJTimeB3 = a0Var.f329772b.b(captionItem.getTimeRange().getEndTime().add(mJTimeH));
            kotlin.jvm.internal.o.f(mJTimeB3, "alignTimeToVideoFrameBoundaryForward(...)");
            MJTime mJTimeB4 = ao0.v.b(ao0.v.a(mJTimeB3, mJTimeH), endTime);
            List list2 = this.C;
            ((ArrayList) list2).add(new o0(mJTimeB2, true));
            ((ArrayList) list2).add(new o0(mJTimeB4, false));
            long flicks = mJTimeB2.getFlicks();
            MJID mjid = fVar.f329848b;
            i4(flicks, mjid);
            i4(mJTimeB4.getFlicks(), mjid);
        }
    }

    public final void i4(long j16, MJID mjid) {
        Map map = this.D;
        List list = (List) ((LinkedHashMap) map).get(Long.valueOf(j16));
        if (list == null) {
            map.put(Long.valueOf(j16), ph5.c0.k(mjid));
        } else {
            list.add(mjid);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j4(com.tencent.maas.model.time.MJTime r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            com.tencent.maas.model.time.MJTime r2 = r0.E
            if (r2 == 0) goto L10
            boolean r2 = r2.equalsTo(r1)
            r3 = 1
            if (r2 != r3) goto L10
            goto L11
        L10:
            r3 = 0
        L11:
            if (r3 == 0) goto L14
            return
        L14:
            r0.E = r1
            java.util.Map r2 = r0.D
            long r3 = r18.getFlicks()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Led
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L33:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r1.next()
            com.tencent.maas.base.MJID r3 = (com.tencent.maas.base.MJID) r3
            pq0.a0 r4 = r17.f4()
            if (r4 == 0) goto L4e
            pq0.r r3 = r4.K(r3)
            if (r3 == 0) goto L4e
            com.tencent.maas.moviecomposing.segments.Segment r3 = r3.f329847a
            goto L4f
        L4e:
            r3 = 0
        L4f:
            if (r3 == 0) goto L33
            r2.add(r3)
            goto L33
        L55:
            rq0.u0 r1 = r17.C3()
            com.tencent.maas.moviecomposing.PlaybackSession r1 = r1.X3()
            if (r1 == 0) goto L62
            r1.removeAllDecorationBoxes()
        L62:
            rq0.u0 r1 = r17.C3()
            r1.getClass()
            android.app.Activity r3 = r1.getContext()
            android.content.res.Resources r3 = js4.m.a(r3)
            r4 = 2131167255(0x7f070817, float:1.7948778E38)
            float r7 = r3.getDimension(r4)
            com.tencent.maas.handlebox.model.MJDashLineStyle r10 = new com.tencent.maas.handlebox.model.MJDashLineStyle
            r3 = 2
            float[] r3 = new float[r3]
            r3 = {x00ee: FILL_ARRAY_DATA , data: [1077936128, 1077936128} // fill-array
            r4 = 0
            r10.<init>(r3, r4)
            com.tencent.maas.handlebox.model.MJHandleBoxBorderStyle r3 = new com.tencent.maas.handlebox.model.MJHandleBoxBorderStyle
            com.tencent.maas.model.MJColor r6 = new com.tencent.maas.model.MJColor
            r5 = 1065353216(0x3f800000, float:1.0)
            r8 = 1061339843(0x3f42c2c3, float:0.7607843)
            r9 = 1041536149(0x3e149495, float:0.14509805)
            r6.<init>(r5, r8, r9, r5)
            com.tencent.maas.model.MJColor r8 = new com.tencent.maas.model.MJColor
            r5 = 1036831949(0x3dcccccd, float:0.1)
            r8.<init>(r4, r4, r4, r5)
            r9 = 0
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = ph5.d0.q(r2, r5)
            r4.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        Laf:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Le4
            java.lang.Object r5 = r2.next()
            com.tencent.maas.moviecomposing.segments.Segment r5 = (com.tencent.maas.moviecomposing.segments.Segment) r5
            android.app.Activity r6 = r1.getContext()
            com.tencent.maas.model.MJEdgeInsets r15 = no0.g.b(r5, r6)
            com.tencent.maas.moviecomposing.DecorationBoxConfig r6 = new com.tencent.maas.moviecomposing.DecorationBoxConfig
            com.tencent.maas.base.MJID r7 = r5.f29972a
            java.lang.String r12 = r7.value()
            ph5.p0 r13 = ph5.p0.f327427d
            bg.m r5 = r5.C()
            java.lang.String r7 = "getSegmentType(...)"
            kotlin.jvm.internal.o.f(r5, r7)
            java.util.List r14 = r1.V3(r5)
            r11 = r6
            r16 = r3
            r11.<init>(r12, r13, r14, r15, r16)
            r4.add(r6)
            goto Laf
        Le4:
            com.tencent.maas.moviecomposing.PlaybackSession r1 = r1.X3()
            if (r1 == 0) goto Led
            r1.addDecorationBoxes(r4)
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uo0.f0.j4(com.tencent.maas.model.time.MJTime):void");
    }
}
