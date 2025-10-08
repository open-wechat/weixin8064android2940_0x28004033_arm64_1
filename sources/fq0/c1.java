package fq0;

import android.content.res.Resources;
import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ElementSegment;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.List;
import js0.m7;
import js0.y4;
import js0.z3;
import kotlinx.coroutines.q2;
import rq0.gb;
import rq0.k9;
import rq0.p5;
import rq0.pb;

/* loaded from: classes6.dex */
public final class c1 extends zo0.c implements s {
    public final boolean E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J */
    public boolean f232712J;
    public boolean K;
    public boolean L;
    public final oh5.g M;
    public q2 N;
    public final r3 P;
    public final int Q;
    public final x0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c1(androidx.appcompat.app.AppCompatActivity r8) {
        /*
            r7 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r8, r0)
            r7.<init>(r8)
            java.lang.Class<zj0.h0> r8 = zj0.h0.class
            bv4.m r0 = bv4.n0.c(r8)
            zj0.h0 r0 = (zj0.h0) r0
            js0.m0 r0 = (js0.m0) r0
            r0.getClass()
            r1 = 0
            r2 = 1
            r3 = 0
            boolean r0 = zj0.h0.na(r0, r1, r2, r3)
            java.lang.Class<iw1.e0> r4 = iw1.e0.class
            if (r0 != 0) goto L21
            goto L36
        L21:
            bv4.m r0 = bv4.n0.c(r4)
            iw1.e0 r0 = (iw1.e0) r0
            com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTextAnimEnable r5 = new com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTextAnimEnable
            r5.<init>()
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.Ta(r5)
            if (r0 != r2) goto L36
            r0 = r2
            goto L37
        L36:
            r0 = r1
        L37:
            r7.E = r0
            fq0.j0 r0 = new fq0.j0
            r0.<init>(r7)
            oh5.g r0 = oh5.h.a(r0)
            r7.F = r0
            fq0.y0 r0 = new fq0.y0
            r0.<init>(r7)
            oh5.g r0 = oh5.h.a(r0)
            r7.G = r0
            fq0.u0 r0 = new fq0.u0
            r0.<init>(r7)
            oh5.g r0 = oh5.h.a(r0)
            r7.H = r0
            fq0.r0 r0 = new fq0.r0
            r0.<init>(r7)
            oh5.g r0 = oh5.h.a(r0)
            r7.I = r0
            fq0.b0 r0 = new fq0.b0
            r0.<init>(r7)
            oh5.g r0 = oh5.h.a(r0)
            r7.M = r0
            android.app.Activity r0 = r7.getContext()
            android.app.Activity r5 = r7.getContext()
            r6 = 2131771458(0x7f104042, float:1.9174248E38)
            java.lang.String r5 = js4.m.b(r5, r6)
            com.tencent.mm.ui.widget.dialog.r3 r0 = com.tencent.mm.ui.widget.dialog.r3.d(r0, r5, r1, r1, r3)
            r7.P = r0
            bv4.m r8 = bv4.n0.c(r8)
            zj0.h0 r8 = (zj0.h0) r8
            js0.m0 r8 = (js0.m0) r8
            r8.getClass()
            boolean r8 = zj0.h0.na(r8, r1, r2, r3)
            if (r8 != 0) goto L97
            goto La8
        L97:
            bv4.m r8 = bv4.n0.c(r4)
            iw1.e0 r8 = (iw1.e0) r8
            com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTitleMaxLength r0 = new com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingTitleMaxLength
            r0.<init>()
            oy1.e r8 = (oy1.e) r8
            int r1 = r8.Ta(r0)
        La8:
            r7.Q = r1
            fq0.x0 r8 = new fq0.x0
            r8.<init>(r7, r1)
            r7.R = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.c1.<init>(androidx.appcompat.app.AppCompatActivity):void");
    }

    public final void A4() {
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        this.B = movieTitleSegmentE4 != null ? s4(movieTitleSegmentE4) : this.A;
    }

    @Override // gq0.d0
    public void P0() {
        dq0.e eVar = (dq0.e) o4().f271980l.getValue();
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
        p5 p5VarE3 = E3();
        MJMaterialInfo mJMaterialInfo = data.f215428a;
        String str = mJMaterialInfo.f29674b;
        kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
        p5VarE3.getClass();
        m7 m7Var = (m7) p5VarE3.O3();
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new z3(m7Var, str, null), 3, null);
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 != null && kotlin.jvm.internal.o.b(movieTitleSegmentE4.g0(), mJMaterialInfo.f29674b)) {
            d05.e.launchUI$default(this, null, null, new v0(this, movieTitleSegmentE4, null), 3, null);
            return;
        }
        iq0.r rVarO4 = o4();
        rVarO4.getClass();
        kotlinx.coroutines.l.d(rVarO4.f271971c, null, null, new iq0.h(rVarO4, data, null), 3, null);
    }

    @Override // gq0.d0
    public void S2() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new o0(this, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a0(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        androidx.lifecycle.j0 j0Var;
        a0 panel = (a0) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        this.K = L3().k4();
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        this.A = movieTitleSegmentE4 != null ? s4(movieTitleSegmentE4) : null;
        panel.setInputMethodChangeCallback(new l0(this, panel));
        panel.setRecommendTitleSelector(this);
        panel.setTextFilter$plugin_mj_template_release(this.R);
        A4();
        o4().f271984p.observe(Q3(), new d0(panel, this));
        o4().f271986r.observe(Q3(), new e0(panel, this));
        o4().f271988t.observe(Q3(), new f0(panel, this));
        o4().f271980l.observe(Q3(), new g0(panel, this));
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var != null && (j0Var = a0Var.f329795y) != null) {
            j0Var.observe(Q3(), new h0(this));
        }
        I3().f347884f.observe(Q3(), new i0(this));
        gb gbVarM3 = M3();
        t0 t0Var = new t0(this);
        gbVarM3.getClass();
        gbVarM3.R.addFirst(t0Var);
        if (((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Ka()) {
            this.N = kotlinx.coroutines.l.d(getMainScope(), null, null, new p0(this, null), 3, null);
        }
    }

    @Override // gq0.d0
    public void V() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new n0(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x004f  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.c1.V3():void");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        MJTime mJTimeA4;
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 != null) {
            MJTimeRange mJTimeRangeB = movieTitleSegmentE4.B();
            kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
            mJTimeA4 = ao0.t.a(this, mJTimeRangeB);
        } else {
            mJTimeA4 = G3().a4();
        }
        J3().R3(mJTimeA4);
        m7 m7Var = (m7) E3().O3();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new y4(m7Var, null), 3, null);
    }

    @Override // gq0.d0
    public void Y0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().v(data);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        M3().R.p();
        if (t4().R3()) {
            return;
        }
        k9 k9VarJ3 = J3();
        a0 a0Var = (a0) this.f65158w;
        if (a0Var == null || (panelLevel = a0Var.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // zo0.i0
    public String g4() throws Resources.NotFoundException {
        String string = js4.m.a(getContext()).getString(R.string.ln8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // zo0.i0
    public void j4(CharSequence charSequence) {
        String string;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        if (this.L) {
            x4(string);
            if (string.length() == 0) {
                a0 a0Var = (a0) this.f65158w;
                if (a0Var != null) {
                    a0Var.J();
                }
            } else {
                a0 a0Var2 = (a0) this.f65158w;
                if (a0Var2 != null) {
                    a0Var2.Q();
                }
            }
        }
        if (((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Ka()) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new z0(this, string, null), 3, null);
        }
    }

    @Override // zo0.c
    public boolean m4() {
        return this.E;
    }

    @Override // gq0.d0
    public void n0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().u(data);
    }

    @Override // zo0.c
    public bg.m n4() {
        return bg.m.MovieTitle;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o4().s();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.base.MJID r4(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 1
            r7.f232712J = r0
            rq0.k9 r1 = r7.J3()
            bg.m r2 = bg.m.MovieTitle
            com.tencent.maas.model.time.MJTimeRange r1 = r1.T3(r2)
            rq0.pb r2 = r7.L3()
            r2.getClass()
            java.lang.String r3 = "materialID"
            kotlin.jvm.internal.o.g(r8, r3)
            pq0.a0 r2 = r2.f348262w
            r3 = 0
            if (r2 != 0) goto L1f
            goto L34
        L1f:
            com.tencent.maas.model.time.MJTime r4 = r1.getStartTime()
            com.tencent.maas.model.time.MJTime r5 = r1.getDuration()
            com.tencent.maas.moviecomposing.Timeline r6 = r2.f329772b
            com.tencent.maas.base.MJID r8 = r6.f(r8, r4, r5, r0)
            if (r8 != 0) goto L32
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z.f182616a
            r8 = r3
        L32:
            if (r8 != 0) goto L36
        L34:
            r8 = r3
            goto L41
        L36:
            nq0.d r0 = nq0.d.f313321f
            nq0.d r4 = nq0.d.f313320e
            java.util.EnumSet r0 = r0.a(r4)
            r2.J(r0, r3)
        L41:
            if (r8 != 0) goto L46
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z.f182616a
            r8 = r3
        L46:
            if (r8 != 0) goto L49
            return r3
        L49:
            rq0.pb r0 = r7.L3()
            pq0.l r0 = r0.f4(r8)
            if (r0 != 0) goto L56
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            r0 = r3
        L56:
            if (r0 != 0) goto L59
            return r3
        L59:
            rq0.y8 r2 = r7.G3()
            java.lang.String r4 = "<get-playbackControlUIC>(...)"
            kotlin.jvm.internal.o.f(r2, r4)
            rq0.pb r4 = r7.L3()
            java.lang.String r5 = "<get-timelineUIC>(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            oh5.g r5 = r7.F
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            rq0.c5 r5 = (rq0.c5) r5
            android.util.SizeF r5 = r5.t4()
            ao0.l0.a(r0, r2, r4, r5)
            r8.toString()
            rq0.k9 r2 = r7.J3()
            com.tencent.maas.moviecomposing.segments.Segment r0 = r0.f329847a
            r2.P3(r0, r1, r3)
            r0 = 0
            r7.f232712J = r0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: fq0.c1.r4(java.lang.String):com.tencent.maas.base.MJID");
    }

    public final dq0.b s4(MovieTitleSegment movieTitleSegment) {
        String strP0 = movieTitleSegment.P0();
        kotlin.jvm.internal.o.f(strP0, "getTitle(...)");
        Timeline timelineD = movieTitleSegment.D();
        String strK0 = timelineD != null ? MovieTitleSegment.K0(movieTitleSegment, timelineD) : "";
        Timeline timelineD2 = movieTitleSegment.D();
        String strW0 = timelineD2 != null ? MovieTitleSegment.w0(movieTitleSegment, timelineD2) : "";
        Timeline timelineD3 = movieTitleSegment.D();
        return new dq0.b(strP0, strK0, strW0, timelineD3 != null ? MovieTitleSegment.M0(movieTitleSegment, timelineD3) : "", movieTitleSegment.g0());
    }

    public final zp0.v0 t4() {
        return (zp0.v0) ((oh5.n) this.G).getValue();
    }

    public final void u4(dq0.e eVar) {
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 == null) {
            return;
        }
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            pb pbVarL3 = L3();
            MJID mjid = movieTitleSegmentE4.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            pq0.l lVarF4 = pbVarL3.f4(mjid);
            if (lVarF4 != null) {
                kotlin.jvm.internal.o.d(str);
                boolean zB = kotlin.jvm.internal.o.b(str, "EMPTY_ANIM_PRESET_ID");
                ElementSegment elementSegment = lVarF4.f329810f;
                if (zB) {
                    elementSegment.getClass();
                    Timeline timelineD = elementSegment.D();
                    if (timelineD != null) {
                        ElementSegment.S(elementSegment, timelineD);
                    }
                    Timeline timelineD2 = elementSegment.D();
                    if (timelineD2 != null) {
                        ElementSegment.P(elementSegment, timelineD2);
                    }
                } else if (kotlin.jvm.internal.o.b(str, "BUILTIN_ANIM_PRESET_ID")) {
                    elementSegment.getClass();
                    Timeline timelineD3 = elementSegment.D();
                    if (timelineD3 != null) {
                        ElementSegment.M(elementSegment, timelineD3);
                    }
                    Timeline timelineD4 = elementSegment.D();
                    if (timelineD4 != null) {
                        ElementSegment.P(elementSegment, timelineD4);
                    }
                } else {
                    elementSegment.getClass();
                    Timeline timelineD5 = elementSegment.D();
                    if (timelineD5 != null) {
                        ElementSegment.S(elementSegment, timelineD5);
                    }
                    Timeline timelineD6 = elementSegment.D();
                    if (timelineD6 != null) {
                        ElementSegment.c0(elementSegment, str, timelineD6);
                    }
                }
            }
            dq0.b bVar = this.B;
            this.B = bVar != null ? dq0.b.a(bVar, null, null, null, null, str, 15, null) : null;
            J3().Q3(movieTitleSegmentE4, new a1(this, movieTitleSegmentE4));
        }
    }

    public final void v4(dq0.e eVar) {
        dq0.b bVarA;
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 == null) {
            return;
        }
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            pb pbVarL3 = L3();
            MJID mjid = movieTitleSegmentE4.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            pq0.l lVarF4 = pbVarL3.f4(mjid);
            if (lVarF4 != null) {
                kotlin.jvm.internal.o.d(str);
                lVarF4.x(str);
            }
            dq0.b bVar = this.B;
            if (bVar != null) {
                kotlin.jvm.internal.o.d(str);
                bVarA = dq0.b.a(bVar, null, null, str, null, null, 27, null);
            } else {
                bVarA = null;
            }
            this.B = bVarA;
            J3().Q3(movieTitleSegmentE4, null);
        }
    }

    public final void w4(dq0.e eVar) {
        dq0.b bVarA;
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        if (movieTitleSegmentE4 == null) {
            return;
        }
        dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            pb pbVarL3 = L3();
            MJID mjid = movieTitleSegmentE4.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            pq0.l lVarF4 = pbVarL3.f4(mjid);
            if (lVarF4 != null) {
                kotlin.jvm.internal.o.d(str);
                MovieTitleSegment movieTitleSegment = lVarF4.f329826p;
                movieTitleSegment.getClass();
                Boolean boolB0 = Boolean.FALSE;
                Timeline timelineD = movieTitleSegment.D();
                if (timelineD != null) {
                    boolB0 = MovieTitleSegment.B0(movieTitleSegment, str, timelineD);
                }
                boolB0.booleanValue();
            }
            dq0.b bVar = this.B;
            if (bVar != null) {
                kotlin.jvm.internal.o.d(str);
                bVarA = dq0.b.a(bVar, null, null, null, str, null, 23, null);
            } else {
                bVarA = null;
            }
            this.B = bVarA;
            J3().Q3(movieTitleSegmentE4, null);
        }
    }

    public final void x4(String str) {
        MovieTitleSegment movieTitleSegmentE4 = L3().e4();
        MJID mjid = null;
        dq0.b bVarA = null;
        MJID mjid2 = movieTitleSegmentE4 != null ? movieTitleSegmentE4.f29972a : null;
        if (mjid2 != null) {
            z4(mjid2, str);
            A4();
            return;
        }
        if (this.f232712J) {
            return;
        }
        if (o4().f271973e) {
            dq0.e eVar = (dq0.e) o4().f271980l.getValue();
            if (eVar != null) {
                dq0.d dVar = (dq0.d) ph5.n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
                if (dVar == null || lo0.i.f298887f != dVar.f215429b) {
                    return;
                }
                String str2 = dVar.f215428a.f29674b;
                kotlin.jvm.internal.o.f(str2, "getMaterialID(...)");
                MJID mjidR4 = r4(str2);
                if (mjidR4 == null) {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                } else {
                    mjid = mjidR4;
                }
                if (mjid == null) {
                    return;
                }
                dq0.e eVar2 = (dq0.e) o4().f271986r.getValue();
                if (eVar2 != null) {
                    v4(eVar2);
                }
                dq0.e eVar3 = (dq0.e) o4().f271984p.getValue();
                if (eVar3 != null) {
                    w4(eVar3);
                }
                dq0.e eVar4 = (dq0.e) o4().f271988t.getValue();
                if (eVar4 != null) {
                    u4(eVar4);
                }
                z4(mjid, str);
                return;
            }
            return;
        }
        iq0.r rVarO4 = o4();
        String str4 = rVarO4.f271975g.f29674b;
        kotlin.jvm.internal.o.f(str4, "getMaterialID(...)");
        if (rVarO4.f271969a.Q3(str4)) {
            String str5 = o4().f271975g.f29674b;
            kotlin.jvm.internal.o.d(str5);
            r4(str5);
            MovieTitleSegment movieTitleSegmentE42 = L3().e4();
            if (movieTitleSegmentE42 == null) {
                return;
            }
            iq0.r rVarO42 = o4();
            String str6 = rVarO42.f271975g.f29674b;
            kotlin.jvm.internal.o.f(str6, "getMaterialID(...)");
            List listP3 = rVarO42.f271969a.P3(str6);
            Integer num = 0;
            ArrayList arrayList = new ArrayList(ph5.d0.q(listP3, 10));
            int i16 = 0;
            for (Object obj : listP3) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                MJMaterialInfo mJMaterialInfo = (MJMaterialInfo) obj;
                boolean z16 = i16 == 0;
                kotlin.jvm.internal.o.f(mJMaterialInfo.f29674b, "getMaterialID(...)");
                arrayList.add(new dq0.d(mJMaterialInfo, lo0.i.f298887f, z16, null));
                i16 = i17;
            }
            dq0.d dVar2 = (dq0.d) ph5.n0.Y(arrayList, num.intValue());
            if (dVar2 != null) {
                pb pbVarL3 = L3();
                MJID mjid3 = movieTitleSegmentE42.f29972a;
                kotlin.jvm.internal.o.f(mjid3, "getSegmentID(...)");
                pq0.l lVarF4 = pbVarL3.f4(mjid3);
                MJMaterialInfo mJMaterialInfo2 = dVar2.f215428a;
                if (lVarF4 != null) {
                    String str7 = mJMaterialInfo2.f29674b;
                    kotlin.jvm.internal.o.f(str7, "getMaterialID(...)");
                    lVarF4.x(str7);
                }
                dq0.b bVar = this.B;
                if (bVar != null) {
                    String str8 = mJMaterialInfo2.f29674b;
                    kotlin.jvm.internal.o.f(str8, "getMaterialID(...)");
                    bVarA = dq0.b.a(bVar, null, null, str8, null, null, 27, null);
                }
                this.B = bVarA;
            }
            dq0.e eVar5 = (dq0.e) o4().f271984p.getValue();
            if (eVar5 != null) {
                w4(eVar5);
            }
            A4();
            x4(str);
        }
    }

    public final void z4(MJID mjid, String text) {
        pq0.l lVarF4;
        if (getContext().isFinishing() || getContext().isDestroyed() || G3().b4() == null || (lVarF4 = L3().f4(mjid)) == null) {
            return;
        }
        kotlin.jvm.internal.o.g(text, "text");
        MovieTitleSegment movieTitleSegment = lVarF4.f329826p;
        movieTitleSegment.getClass();
        Boolean boolI0 = Boolean.FALSE;
        Timeline timelineD = movieTitleSegment.D();
        if (timelineD != null) {
            boolI0 = MovieTitleSegment.I0(movieTitleSegment, text, timelineD);
        }
        boolI0.booleanValue();
        MJTimeRange mJTimeRangeB = lVarF4.f329847a.B();
        kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
        ao0.t.a(this, mJTimeRangeB);
        zp0.v0 v0VarT4 = t4();
        v0VarT4.getClass();
        zp0.g gVar = (zp0.g) v0VarT4.f65158w;
        if (gVar != null) {
            gVar.setTitle(text);
        }
        kotlinx.coroutines.l.d(getMainScope(), null, null, new b1(this, null), 3, null);
    }
}
