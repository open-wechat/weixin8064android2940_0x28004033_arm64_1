package fq0;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.ContentDescSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.widget.dialog.r3;
import rq0.k9;
import rq0.pb;

/* loaded from: classes6.dex */
public final class r extends zo0.c {
    public final oh5.g E;
    public final oh5.g F;
    public boolean G;
    public ClipSegment H;
    public boolean I;

    /* renamed from: J */
    public final r3 f232784J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.E = oh5.h.a(new h(this));
        this.F = oh5.h.a(new m(this));
        this.f232784J = r3.d(getContext(), js4.m.b(getContext(), R.string.lli), false, 0, null);
    }

    public final void A4(dq0.e eVar) {
        dq0.b bVarA;
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            for (ContentDescSegment contentDescSegment : L3().V3()) {
                pb pbVarL3 = L3();
                MJID mjid = contentDescSegment.f29972a;
                kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
                pq0.d dVarA4 = pbVarL3.a4(mjid);
                if (dVarA4 != null) {
                    kotlin.jvm.internal.o.d(str);
                    ContentDescSegment contentDescSegment2 = dVarA4.f329801p;
                    contentDescSegment2.getClass();
                    Boolean boolO0 = Boolean.FALSE;
                    Timeline timelineD = contentDescSegment2.D();
                    if (timelineD != null) {
                        boolO0 = ContentDescSegment.O0(contentDescSegment2, str, timelineD);
                    }
                    boolO0.booleanValue();
                }
            }
            dq0.b bVar = this.B;
            if (bVar != null) {
                kotlin.jvm.internal.o.d(str);
                bVarA = dq0.b.a(bVar, null, null, null, str, null, 23, null);
            } else {
                bVarA = null;
            }
            this.B = bVarA;
            kotlinx.coroutines.l.d(getMainScope(), null, null, new q(this, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B4() {
        /*
            r5 = this;
            rq0.pb r0 = r5.L3()
            pq0.a0 r0 = r0.f348262w
            r1 = 0
            if (r0 == 0) goto L34
            pq0.v r0 = r0.f329777g
            java.util.List r0 = r0.f329858f
            if (r0 == 0) goto L34
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r0.next()
            r3 = r2
            pq0.r r3 = (pq0.r) r3
            bg.m r3 = r3.f329849c
            bg.m r4 = bg.m.ContentDesc
            if (r3 != r4) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            if (r3 == 0) goto L13
            goto L2d
        L2c:
            r2 = r1
        L2d:
            pq0.r r2 = (pq0.r) r2
            if (r2 == 0) goto L34
            com.tencent.maas.moviecomposing.segments.Segment r0 = r2.f329847a
            goto L35
        L34:
            r0 = r1
        L35:
            boolean r2 = r0 instanceof com.tencent.maas.moviecomposing.segments.ContentDescSegment
            if (r2 == 0) goto L3c
            r1 = r0
            com.tencent.maas.moviecomposing.segments.ContentDescSegment r1 = (com.tencent.maas.moviecomposing.segments.ContentDescSegment) r1
        L3c:
            if (r1 == 0) goto L43
            dq0.b r0 = r5.s4(r1)
            goto L45
        L43:
            dq0.b r0 = r5.A
        L45:
            r5.B = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.r.B4():void");
    }

    @Override // gq0.d0
    public void P0() {
        dq0.e eVar = (dq0.e) o4().f271982n.getValue();
        if (eVar == null) {
            return;
        }
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (dVar == null) {
            return;
        }
        iq0.r rVarO4 = o4();
        dq0.b bVar = this.B;
        rVarO4.l(dVar, bVar != null ? bVar.f215422c : null, true);
    }

    @Override // gq0.d0
    public void S0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // gq0.d0
    public void S2() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new l(this, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        a panel = (a) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        a aVar = (a) this.f65158w;
        MJID mjid = aVar != null ? (MJID) BaseComposingPanel.k(aVar, "key_belonging_segment_id", null, 2, null) : null;
        if (mjid != null) {
            pq0.c cVarX3 = L3().X3(mjid);
            Segment segment = cVarX3 != null ? cVarX3.f329847a : null;
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null) {
                u4(panel, clipSegment);
            }
        }
        if (this.H == null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(this, false, 1, null);
            return;
        }
        panel.setInputMethodChangeCallback(new j(this, panel));
        if (!o4().f271974f) {
            r3 r3Var = this.f232784J;
            if (!r3Var.isShowing()) {
                r3Var.show();
            }
        }
        o4().f271984p.observe(Q3(), new b(panel, this));
        o4().f271986r.observe(Q3(), new c(panel, this));
        o4().f271982n.observe(Q3(), new e(panel, this));
        I3().f347884f.observe(Q3(), new f(this, panel));
    }

    @Override // gq0.d0
    public void V() {
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() throws Resources.NotFoundException {
        ContentDescSegment contentDescSegmentH0;
        w4();
        ClipSegment clipSegment = this.H;
        if (clipSegment != null && (contentDescSegmentH0 = clipSegment.h0()) != null) {
            String strP0 = contentDescSegmentH0.P0();
            kotlin.jvm.internal.o.f(strP0, "getText(...)");
            if (strP0.length() == 0) {
                k9 k9VarJ3 = J3();
                MJID mjid = contentDescSegmentH0.f29972a;
                kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
                k9.X3(k9VarJ3, mjid, false, false, 6, null);
            }
            if (p4()) {
                B3().O3(qo0.d.f338336o, contentDescSegmentH0, new k(this));
            }
        }
        o4().t();
        this.G = false;
        this.A = null;
        this.B = null;
        this.H = null;
        this.I = false;
    }

    @Override // gq0.d0
    public void Y0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().v(data);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        if (t4().R3()) {
            return;
        }
        k9 k9VarJ3 = J3();
        a aVar = (a) this.f65158w;
        if (aVar == null || (panelLevel = aVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // zo0.i0
    public String g4() throws Resources.NotFoundException {
        String string = js4.m.a(getContext()).getString(R.string.ln7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // zo0.i0
    public void j4(CharSequence charSequence) {
        String string;
        if (this.H == null) {
            return;
        }
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        z4(string);
        if (string.length() == 0) {
            a aVar = (a) this.f65158w;
            if (aVar != null) {
                aVar.J();
                return;
            }
            return;
        }
        a aVar2 = (a) this.f65158w;
        if (aVar2 != null) {
            aVar2.Q();
        }
    }

    @Override // gq0.d0
    public void n0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.C = true;
        o4().u(data);
    }

    @Override // zo0.c
    public bg.m n4() {
        return bg.m.ContentDesc;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o4().s();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r4(dq0.d r7) {
        /*
            r6 = this;
            rq0.pb r0 = r6.L3()
            java.util.List r0 = r0.V3()
            java.lang.Object r0 = ph5.n0.X(r0)
            com.tencent.maas.moviecomposing.segments.ContentDescSegment r0 = (com.tencent.maas.moviecomposing.segments.ContentDescSegment) r0
            com.tencent.maas.moviecomposing.segments.ClipSegment r1 = r6.H
            if (r1 == 0) goto Ldd
            bg.m r2 = r1.C()
            bg.m r3 = bg.m.MovieClip
            if (r2 == r3) goto L24
            bg.m r2 = r1.C()
            bg.m r3 = bg.m.ImageClip
            if (r2 == r3) goto L24
            goto Ldd
        L24:
            r2 = 1
            r6.I = r2
            rq0.pb r3 = r6.L3()
            com.tencent.maas.material.MJMaterialInfo r7 = r7.f215428a
            java.lang.String r7 = r7.f29674b
            java.lang.String r4 = "getMaterialID(...)"
            kotlin.jvm.internal.o.f(r7, r4)
            com.tencent.maas.base.MJID r1 = r1.f29972a
            java.lang.String r4 = "getSegmentID(...)"
            kotlin.jvm.internal.o.f(r1, r4)
            r3.getClass()
            pq0.a0 r3 = r3.f348262w
            r4 = 0
            if (r3 != 0) goto L44
            goto L51
        L44:
            com.tencent.maas.moviecomposing.Timeline r5 = r3.f329772b
            com.tencent.maas.base.MJID r7 = r5.c(r7, r1, r2)
            if (r7 != 0) goto L4f
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.z.f182616a
            r7 = r4
        L4f:
            if (r7 != 0) goto L53
        L51:
            r7 = r4
            goto L5e
        L53:
            nq0.d r1 = nq0.d.f313321f
            nq0.d r2 = nq0.d.f313320e
            java.util.EnumSet r1 = r1.a(r2)
            r3.J(r1, r4)
        L5e:
            if (r7 != 0) goto L63
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.z.f182616a
            r7 = r4
        L63:
            r1 = 0
            if (r7 != 0) goto L69
            r6.I = r1
            return
        L69:
            rq0.pb r2 = r6.L3()
            pq0.d r7 = r2.a4(r7)
            if (r7 != 0) goto L76
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.z.f182616a
            r7 = r4
        L76:
            rq0.y8 r2 = r6.G3()
            com.tencent.maas.moviecomposing.PlaybackSession r2 = r2.b4()
            if (r7 == 0) goto Ldb
            if (r2 != 0) goto L83
            goto Ldb
        L83:
            if (r0 != 0) goto La9
            rq0.y8 r0 = r6.G3()
            java.lang.String r2 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            rq0.pb r2 = r6.L3()
            java.lang.String r3 = "<get-timelineUIC>(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            oh5.g r3 = r6.E
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            rq0.c5 r3 = (rq0.c5) r3
            android.util.SizeF r3 = r3.t4()
            ao0.l0.a(r7, r0, r2, r3)
            goto Lc8
        La9:
            android.graphics.PointF r2 = r0.m0()
            java.lang.String r3 = "getLayerPosition(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            float r3 = r0.n0()
            android.graphics.PointF r0 = r0.o0()
            java.lang.String r5 = "getLayerScale(...)"
            kotlin.jvm.internal.o.f(r0, r5)
            r7.o(r2)
            r7.p(r3)
            r7.q(r0)
        Lc8:
            rq0.k9 r0 = r6.J3()
            com.tencent.maas.model.time.MJTimeRange r2 = com.tencent.maas.model.time.MJTimeRange.InvalidTimeRange
            java.lang.String r3 = "InvalidTimeRange"
            kotlin.jvm.internal.o.f(r2, r3)
            com.tencent.maas.moviecomposing.segments.Segment r7 = r7.f329847a
            r0.P3(r7, r2, r4)
            r6.I = r1
            return
        Ldb:
            r6.I = r1
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.r.r4(dq0.d):void");
    }

    public final dq0.b s4(ContentDescSegment contentDescSegment) {
        String strP0 = contentDescSegment.P0();
        kotlin.jvm.internal.o.f(strP0, "getText(...)");
        Timeline timelineD = contentDescSegment.D();
        String strI0 = timelineD != null ? ContentDescSegment.I0(contentDescSegment, timelineD) : "";
        Timeline timelineD2 = contentDescSegment.D();
        String strF0 = timelineD2 != null ? ContentDescSegment.F0(contentDescSegment, timelineD2) : "";
        Timeline timelineD3 = contentDescSegment.D();
        return new dq0.b(strP0, strI0, strF0, timelineD3 != null ? ContentDescSegment.z0(contentDescSegment, timelineD3) : "", contentDescSegment.g0());
    }

    public final zp0.v0 t4() {
        return (zp0.v0) ((oh5.n) this.F).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u4(fq0.a r7, com.tencent.maas.moviecomposing.segments.ClipSegment r8) {
        /*
            r6 = this;
            r6.H = r8
            com.tencent.maas.moviecomposing.segments.ContentDescSegment r0 = r8.h0()
            r1 = 0
            if (r0 == 0) goto Le
            dq0.b r0 = r6.s4(r0)
            goto Lf
        Le:
            r0 = r1
        Lf:
            r6.A = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.tencent.maas.moviecomposing.Timeline r2 = r8.D()
            if (r2 == 0) goto L1d
            java.lang.Boolean r0 = com.tencent.maas.moviecomposing.segments.ElementSegment.Y(r8, r2)
        L1d:
            boolean r0 = r0.booleanValue()
            r6.G = r0
            dq0.b r0 = r6.A
            java.util.Objects.toString(r0)
            r6.B4()
            com.tencent.maas.moviecomposing.Timeline r0 = r8.D()
            if (r0 == 0) goto L36
            com.tencent.maas.base.MJID r0 = com.tencent.maas.moviecomposing.segments.ElementSegment.N(r8, r0)
            goto L37
        L36:
            r0 = r1
        L37:
            rq0.pb r2 = r6.L3()
            pq0.a0 r2 = r2.f348262w
            if (r2 == 0) goto L42
            pq0.v r2 = r2.f329777g
            goto L43
        L42:
            r2 = r1
        L43:
            java.lang.String r3 = ""
            r4 = 0
            if (r0 == 0) goto L78
            if (r2 == 0) goto L52
            boolean r2 = r2.b(r0)
            r5 = 1
            if (r2 != r5) goto L52
            goto L53
        L52:
            r5 = r4
        L53:
            if (r5 == 0) goto L78
            rq0.pb r2 = r6.L3()
            pq0.d r0 = r2.a4(r0)
            if (r0 == 0) goto L62
            com.tencent.maas.moviecomposing.segments.Segment r0 = r0.f329847a
            goto L63
        L62:
            r0 = r1
        L63:
            boolean r2 = r0 instanceof com.tencent.maas.moviecomposing.segments.ContentDescSegment
            if (r2 == 0) goto L6a
            r1 = r0
            com.tencent.maas.moviecomposing.segments.ContentDescSegment r1 = (com.tencent.maas.moviecomposing.segments.ContentDescSegment) r1
        L6a:
            if (r1 == 0) goto L74
            java.lang.String r0 = r1.P0()
            if (r0 != 0) goto L73
            goto L74
        L73:
            r3 = r0
        L74:
            r6.k4(r3)
            goto L7b
        L78:
            r6.k4(r3)
        L7b:
            rq0.pb r0 = r6.L3()
            com.tencent.maas.moviecomposing.segments.ClipSegment r0 = r0.S3(r8)
            boolean r8 = kotlin.jvm.internal.o.b(r0, r8)
            if (r8 == 0) goto L93
            android.widget.TextView r7 = r7.getNextBtn()
            r8 = 8
            r7.setVisibility(r8)
            goto L9a
        L93:
            android.widget.TextView r7 = r7.getNextBtn()
            r7.setVisibility(r4)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.r.u4(fq0.a, com.tencent.maas.moviecomposing.segments.ClipSegment):void");
    }

    @Override // zo0.c
    /* renamed from: v4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void q4(a panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        super.q4(panel);
        panel.getNextBtn().setOnClickListener(new g(this, panel));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w4() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.tencent.maas.moviecomposing.segments.ClipSegment r0 = r4.H
            r1 = 0
            if (r0 == 0) goto La
            com.tencent.maas.moviecomposing.segments.ContentDescSegment r0 = r0.h0()
            goto Lb
        La:
            r0 = r1
        Lb:
            boolean r2 = r4.G
            r3 = 2131771516(0x7f10407c, float:1.9174365E38)
            if (r2 == 0) goto L2c
            if (r0 == 0) goto L2c
            dq0.b r0 = r4.B
            dq0.b r2 = r4.A
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            if (r0 == 0) goto L1f
            goto L51
        L1f:
            android.app.Activity r0 = r4.getContext()
            android.content.res.Resources r0 = js4.m.a(r0)
            java.lang.String r0 = r0.getString(r3)
            goto L52
        L2c:
            if (r2 != 0) goto L40
            if (r0 == 0) goto L40
            android.app.Activity r0 = r4.getContext()
            android.content.res.Resources r0 = js4.m.a(r0)
            r2 = 2131771498(0x7f10406a, float:1.9174329E38)
            java.lang.String r0 = r0.getString(r2)
            goto L52
        L40:
            if (r2 == 0) goto L51
            if (r0 != 0) goto L51
            android.app.Activity r0 = r4.getContext()
            android.content.res.Resources r0 = js4.m.a(r0)
            java.lang.String r0 = r0.getString(r3)
            goto L52
        L51:
            r0 = r1
        L52:
            if (r0 == 0) goto L63
            rq0.pb r2 = r4.L3()
            com.tencent.maas.moviecomposing.segments.ClipSegment r3 = r4.H
            if (r3 == 0) goto L60
            com.tencent.maas.model.time.MJTime r1 = r3.A()
        L60:
            r2.l4(r0, r1)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.r.w4():void");
    }

    public final void x4(dq0.e eVar) {
        dq0.b bVarA;
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            for (ContentDescSegment contentDescSegment : L3().V3()) {
                pb pbVarL3 = L3();
                MJID mjid = contentDescSegment.f29972a;
                kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
                pq0.d dVarA4 = pbVarL3.a4(mjid);
                if (dVarA4 != null) {
                    kotlin.jvm.internal.o.d(str);
                    ContentDescSegment contentDescSegment2 = dVarA4.f329801p;
                    contentDescSegment2.getClass();
                    Boolean boolB0 = Boolean.FALSE;
                    Timeline timelineD = contentDescSegment2.D();
                    if (timelineD != null) {
                        boolB0 = ContentDescSegment.B0(contentDescSegment2, str, timelineD);
                    }
                    boolB0.booleanValue();
                }
            }
            dq0.b bVar = this.B;
            if (bVar != null) {
                kotlin.jvm.internal.o.d(str);
                bVarA = dq0.b.a(bVar, null, null, str, null, null, 27, null);
            } else {
                bVarA = null;
            }
            this.B = bVarA;
            kotlinx.coroutines.l.d(getMainScope(), null, null, new n(this, null), 3, null);
            ClipSegment clipSegment = this.H;
            if (clipSegment != null) {
                MJTimeRange mJTimeRangeB = clipSegment.B();
                kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
                ao0.t.a(this, mJTimeRangeB);
            }
        }
    }

    public final void z4(String text) {
        dq0.e eVar;
        ContentDescSegment contentDescSegmentH0;
        ClipSegment clipSegment = this.H;
        MJID mjid = (clipSegment == null || (contentDescSegmentH0 = clipSegment.h0()) == null) ? null : contentDescSegmentH0.f29972a;
        if (mjid == null) {
            if (this.I || (eVar = (dq0.e) o4().f271982n.getValue()) == null) {
                return;
            }
            dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            if (dVar == null || lo0.i.f298887f != dVar.f215429b) {
                return;
            }
            r4(dVar);
            dq0.e eVar2 = (dq0.e) o4().f271986r.getValue();
            if (eVar2 != null) {
                x4(eVar2);
            }
            dq0.e eVar3 = (dq0.e) o4().f271984p.getValue();
            if (eVar3 != null) {
                A4(eVar3);
            }
            z4(text);
            return;
        }
        pq0.d dVarA4 = L3().a4(mjid);
        if (dVarA4 != null) {
            kotlin.jvm.internal.o.g(text, "text");
            ContentDescSegment contentDescSegment = dVarA4.f329801p;
            contentDescSegment.getClass();
            Boolean boolM0 = Boolean.FALSE;
            Timeline timelineD = contentDescSegment.D();
            if (timelineD != null) {
                boolM0 = ContentDescSegment.M0(contentDescSegment, text, timelineD);
            }
            boolM0.booleanValue();
        }
        B4();
        kotlinx.coroutines.l.d(getMainScope(), null, null, new o(this, null), 3, null);
        ClipSegment clipSegment2 = this.H;
        if (clipSegment2 != null) {
            MJTimeRange mJTimeRangeB = clipSegment2.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            ao0.t.a(this, mJTimeRangeB);
        }
    }
}
