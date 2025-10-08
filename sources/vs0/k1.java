package vs0;

import android.content.Context;
import android.view.TextureView;
import androidx.compose.ui.platform.b4;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.n3;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import com.tencent.mm.mj_template.sns.compose.widget.l7;
import com.tencent.mm.mj_template.sns.compose.widget.z6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import j1.c2;
import j1.d5;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import o2.d2;
import w0.q1;
import z0.a2;
import z0.e3;
import z0.n2;
import z0.o2;
import z0.q2;

/* loaded from: classes12.dex */
public abstract class k1 {

    /* renamed from: a */
    public static final int f385814a = nk.h(a3.f181960a);

    public static final void a(boolean z16, int i16, di5.p pVar, di5.p pVar2, di5.p pVar3, di5.r rVar, j1.o oVar, int i17) {
        int i18;
        j1.y0 y0Var;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(182379130);
        if ((i17 & 14) == 0) {
            i18 = (y0Var2.f(z16) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 112) == 0) {
            i18 |= y0Var2.c(i16) ? 32 : 16;
        }
        if ((i17 & y61.h.CTRL_INDEX) == 0) {
            i18 |= y0Var2.e(pVar) ? 256 : 128;
        }
        if ((i17 & 7168) == 0) {
            i18 |= y0Var2.e(pVar2) ? 2048 : 1024;
        }
        if ((57344 & i17) == 0) {
            i18 |= y0Var2.e(pVar3) ? 16384 : 8192;
        }
        if ((458752 & i17) == 0) {
            i18 |= y0Var2.e(rVar) ? 131072 : 65536;
        }
        if ((i18 & 374491) == 74898 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            float fA = is4.a.a(a3.f181960a, is4.a.c(a3.f181960a, is4.a.f(a3.f181960a, R.dimen.db)));
            y0Var2.U(-660025282);
            Object objY = y0Var2.y();
            int i19 = j1.o.f275753a;
            Object obj2 = j1.n.f275719a;
            if (objY == obj2) {
                objY = r4.c(0, null, 2, null);
                y0Var2.g0(objY);
            }
            u2 u2Var = (u2) objY;
            y0Var2.o(false);
            y0Var2.U(-660025229);
            boolean zE = y0Var2.e(pVar) | y0Var2.e(pVar2) | y0Var2.e(u2Var) | y0Var2.c(i16) | y0Var2.b(fA) | y0Var2.e(rVar) | y0Var2.e(pVar3) | y0Var2.f(z16);
            Object objY2 = y0Var2.y();
            if (zE || objY2 == obj2) {
                y0Var = y0Var2;
                n nVar = new n(u2Var, i16, fA, rVar, pVar, pVar2, pVar3, z16);
                y0Var.g0(nVar);
                objY2 = nVar;
            } else {
                y0Var = y0Var2;
            }
            y0Var.o(false);
            d2.b(null, (di5.p) objY2, y0Var, 0, 1);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new o(z16, i16, pVar, pVar2, pVar3, rVar, i17);
        }
    }

    public static final void b(boolean z16, TextureView textureView, d5 videoRatio, u2 bottomSheetShowState, float f16, di5.a onNextClick, di5.a onBackClick, di5.l onBottomSheetStateUpdate, l7 templateListState, com.tencent.mm.mj_template.sns.compose.widget.c1 moreTemplateBottomSheetState, es0.b1 musicState, MusicV2State musicV2State, com.tencent.mm.mj_template.sns.compose.widget.y clipSegmentState, di5.a clipSegmentViewGetter, di5.l lVar, com.tencent.mm.mj_template.sns.compose.widget.t0 t0Var, rs0.i previewMatrixCalculateData, di5.l bottomSheetTotalExpandHeightGetter, kotlinx.coroutines.x0 scope, j1.o oVar, int i16, int i17) {
        float f17;
        di5.l lVar2;
        u2 u2Var;
        boolean z17;
        boolean z18;
        kotlin.jvm.internal.o.g(videoRatio, "videoRatio");
        kotlin.jvm.internal.o.g(bottomSheetShowState, "bottomSheetShowState");
        kotlin.jvm.internal.o.g(onNextClick, "onNextClick");
        kotlin.jvm.internal.o.g(onBackClick, "onBackClick");
        kotlin.jvm.internal.o.g(onBottomSheetStateUpdate, "onBottomSheetStateUpdate");
        kotlin.jvm.internal.o.g(templateListState, "templateListState");
        kotlin.jvm.internal.o.g(moreTemplateBottomSheetState, "moreTemplateBottomSheetState");
        kotlin.jvm.internal.o.g(musicState, "musicState");
        kotlin.jvm.internal.o.g(musicV2State, "musicV2State");
        kotlin.jvm.internal.o.g(clipSegmentState, "clipSegmentState");
        kotlin.jvm.internal.o.g(clipSegmentViewGetter, "clipSegmentViewGetter");
        kotlin.jvm.internal.o.g(previewMatrixCalculateData, "previewMatrixCalculateData");
        kotlin.jvm.internal.o.g(bottomSheetTotalExpandHeightGetter, "bottomSheetTotalExpandHeightGetter");
        kotlin.jvm.internal.o.g(scope, "scope");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1786446064);
        Object obj = j1.e1.f275590a;
        y0Var.U(162401594);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = r4.c(a.f385690h, null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var2 = (u2) objY;
        y0Var.o(false);
        y0Var.U(162401737);
        Object objY2 = y0Var.y();
        if (objY2 == obj2) {
            objY2 = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY2);
        }
        u2 u2Var3 = (u2) objY2;
        y0Var.o(false);
        y0Var.U(162401843);
        Object objY3 = y0Var.y();
        if (objY3 == obj2) {
            objY3 = r4.c(Integer.valueOf(nk.b(a3.f181960a).y), null, 2, null);
            y0Var.g0(objY3);
        }
        u2 u2Var4 = (u2) objY3;
        y0Var.o(false);
        y0Var.U(162401982);
        Object objY4 = y0Var.y();
        if (objY4 == obj2) {
            objY4 = r4.a(new h1(u2Var4));
            y0Var.g0(objY4);
        }
        d5 d5Var = (d5) objY4;
        y0Var.o(false);
        previewMatrixCalculateData.f348903j = textureView;
        previewMatrixCalculateData.f348900g = ((Number) videoRatio.getValue()).doubleValue();
        if (c(bottomSheetShowState)) {
            previewMatrixCalculateData.f348898e = ((Number) bottomSheetTotalExpandHeightGetter.invoke((a) u2Var2.getValue())).intValue();
        }
        if (((a) u2Var2.getValue()).f385699g) {
            previewMatrixCalculateData.f348899f = ((Number) d5Var.getValue()).intValue();
            if (previewMatrixCalculateData.f348901h > 0 && (previewMatrixCalculateData.f348896c > 0 || previewMatrixCalculateData.f348897d > 0)) {
                previewMatrixCalculateData.b();
            }
        }
        i1 i1Var = new i1(onBottomSheetStateUpdate, t0Var, bottomSheetShowState, u2Var2);
        b4 b4VarA = n3.f6346a.a(y0Var, 0);
        c2.c(templateListState, new v(templateListState, moreTemplateBottomSheetState, clipSegmentState, onBottomSheetStateUpdate, u2Var2, bottomSheetShowState, i1Var, null), y0Var, 72);
        boolean z19 = c(bottomSheetShowState) && !((a) u2Var2.getValue()).f385697e;
        y0Var.U(162404573);
        boolean zE = y0Var.e(i1Var);
        Object objY5 = y0Var.y();
        if (zE || objY5 == obj2) {
            objY5 = new w(i1Var);
            y0Var.g0(objY5);
        }
        y0Var.o(false);
        c0.f.a(z19, (di5.a) objY5, y0Var, 0, 0);
        v1.p pVar = v1.p.f377778d;
        int i18 = a2.y.f778k;
        v1.t tVarC = w0.b.c(pVar, z16 ? a2.y.f769b : a2.y.f776i, null, 2, null);
        y0Var.U(733328855);
        o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.g.P0.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVarC);
        if (!(y0Var.f275858b instanceof j1.e)) {
            j1.l.a();
            throw null;
        }
        y0Var.X();
        if (y0Var.L) {
            y0Var.j(aVar);
        } else {
            y0Var.i0();
        }
        y0Var.f275881y = false;
        h5.a(y0Var, s0VarC, q2.f.f332390e);
        h5.a(y0Var, fVar, q2.f.f332389d);
        h5.a(y0Var, sVar, q2.f.f332391f);
        h5.a(y0Var, q4Var, q2.f.f332392g);
        y0Var.n();
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-2137368960);
        a(z16, is4.a.a(a3.f181960a, f16), q1.i.b(y0Var, 1098183105, true, new k0(z16, bottomSheetShowState, onNextClick, onBackClick, musicState, templateListState)), q1.i.b(y0Var, -739299198, true, new s0(z16, templateListState, f16)), q1.i.b(y0Var, 1718185795, true, new v0(textureView)), new w0(previewMatrixCalculateData), y0Var, (i16 & 14) | 28032);
        boolean z26 = c(bottomSheetShowState) && !((a) u2Var2.getValue()).f385696d;
        u0.r0 r0VarC = u0.q0.c(v0.p.d(300, 0, null, 6, null), x0.f385871d);
        u0.t0 t0VarD = u0.q0.d(v0.p.d(300, 0, null, 6, null), y0.f385874d);
        y0Var.U(1658421130);
        Object objY6 = y0Var.y();
        if (objY6 == obj2) {
            objY6 = new y0.p();
            y0Var.g0(objY6);
        }
        y0.o oVar2 = (y0.o) objY6;
        y0Var.o(false);
        y0Var.U(1658421232);
        boolean zE2 = y0Var.e(u2Var2) | y0Var.e(i1Var) | y0Var.e(b4VarA);
        Object objY7 = y0Var.y();
        if (zE2 || objY7 == obj2) {
            objY7 = new z0(i1Var, b4VarA, u2Var2);
            y0Var.g0(objY7);
        }
        y0Var.o(false);
        u0.o.b(z26, w0.d0.c(pVar, oVar2, null, false, null, null, (di5.a) objY7, 28, null), r0VarC, t0VarD, null, q1.i.b(y0Var, 461316814, true, new f1(f16, scope, t0Var, i1Var, u2Var2, musicState, onBottomSheetStateUpdate, u2Var3, bottomSheetShowState)), y0Var, 200064, 16);
        y0Var.U(1658424384);
        if (((a) u2Var2.getValue()) == a.f385691i) {
            f17 = f16;
            is4.a.a(a3.f181960a, f17);
            boolean zC = c(bottomSheetShowState);
            q1.a aVarB = q1.i.b(y0Var, -716711342, true, new a0(moreTemplateBottomSheetState));
            y0Var.U(1658424963);
            lVar2 = bottomSheetTotalExpandHeightGetter;
            boolean zE3 = y0Var.e(lVar2) | y0Var.e(u2Var2);
            Object objY8 = y0Var.y();
            if (zE3 || objY8 == obj2) {
                objY8 = new b0(lVar2, u2Var2);
                y0Var.g0(objY8);
            }
            di5.a aVar2 = (di5.a) objY8;
            y0Var.o(false);
            c0 c0Var = c0.f385716d;
            y0Var.U(1658425130);
            int i19 = moreTemplateBottomSheetState.f65786s;
            boolean zC2 = y0Var.c(i19);
            Object objY9 = y0Var.y();
            if (zC2 || objY9 == obj2) {
                objY9 = new d0(i19);
                y0Var.g0(objY9);
            }
            di5.a aVar3 = (di5.a) objY9;
            y0Var.o(false);
            e0 e0Var = new e0(moreTemplateBottomSheetState, templateListState);
            f0 f0Var = new f0(moreTemplateBottomSheetState);
            y0Var.U(1658426199);
            u2Var = u2Var4;
            boolean zE4 = y0Var.e(u2Var);
            Object objY10 = y0Var.y();
            if (zE4 || objY10 == obj2) {
                objY10 = new g0(u2Var);
                y0Var.g0(objY10);
            }
            y0Var.o(false);
            com.tencent.mm.mj_template.sns.compose.widget.p.a(f17, new com.tencent.mm.mj_template.sns.compose.widget.q(aVarB, aVar2, c0Var, aVar3, zC, 300, e0Var, f0Var, (di5.l) objY10, null, 512, null), y0Var, (i16 >> 12) & 14);
        } else {
            f17 = f16;
            lVar2 = bottomSheetTotalExpandHeightGetter;
            u2Var = u2Var4;
        }
        y0Var.o(false);
        y0Var.U(1658426351);
        if (((a) u2Var2.getValue()) == a.f385693n) {
            int i26 = nk.b(a3.f181960a).y;
            is4.a.a(a3.f181960a, f17);
            boolean zC3 = c(bottomSheetShowState);
            q1.a aVarB2 = q1.i.b(y0Var, 1117082825, true, new h0(clipSegmentState, clipSegmentViewGetter, lVar));
            y0Var.U(1658427138);
            boolean zE5 = y0Var.e(lVar2) | y0Var.e(u2Var2);
            Object objY11 = y0Var.y();
            if (zE5 || objY11 == obj2) {
                objY11 = new i0(lVar2, u2Var2);
                y0Var.g0(objY11);
            }
            di5.a aVar4 = (di5.a) objY11;
            y0Var.o(false);
            j0 j0Var = j0.f385802d;
            y0Var.U(1658427323);
            boolean zC4 = y0Var.c(i26);
            Object objY12 = y0Var.y();
            if (zC4 || objY12 == obj2) {
                objY12 = new m0(i26);
                y0Var.g0(objY12);
            }
            di5.a aVar5 = (di5.a) objY12;
            y0Var.o(false);
            n0 n0Var = new n0(clipSegmentState);
            o0 o0Var = new o0(clipSegmentState);
            y0Var.U(1658428271);
            boolean zE6 = y0Var.e(u2Var);
            Object objY13 = y0Var.y();
            if (zE6 || objY13 == obj2) {
                objY13 = new p0(u2Var);
                y0Var.g0(objY13);
            }
            y0Var.o(false);
            z17 = true;
            com.tencent.mm.mj_template.sns.compose.widget.p.a(f17, new com.tencent.mm.mj_template.sns.compose.widget.q(aVarB2, aVar4, j0Var, aVar5, zC3, 300, n0Var, o0Var, (di5.l) objY13, null, 512, null), y0Var, (i16 >> 12) & 14);
        } else {
            z17 = true;
        }
        y0Var.o(false);
        y0Var.U(162413689);
        if (((a) u2Var2.getValue()) == a.f385694o) {
            z18 = z17;
            c2.c(Boolean.valueOf(c(bottomSheetShowState)), new r0(musicV2State, bottomSheetShowState, i1Var, null), y0Var, 64);
        } else {
            z18 = z17;
        }
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(z18);
        y0Var.o(false);
        y0Var.o(false);
        Object obj3 = j1.e1.f275590a;
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new g1(z16, textureView, videoRatio, bottomSheetShowState, f16, onNextClick, onBackClick, onBottomSheetStateUpdate, templateListState, moreTemplateBottomSheetState, musicState, musicV2State, clipSegmentState, clipSegmentViewGetter, lVar, t0Var, previewMatrixCalculateData, bottomSheetTotalExpandHeightGetter, scope, i16, i17);
        }
    }

    public static final boolean c(u2 u2Var) {
        return ((Boolean) u2Var.getValue()).booleanValue();
    }

    public static final void d(l7 l7Var, float f16, j1.o oVar, int i16) {
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1876533774);
        Object obj = j1.e1.f275590a;
        a1.f1 f1VarA = a1.h1.a(0, 0, y0Var, 0, 3);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        v1.t tVarC = w0.b.c(pVar, ct0.a.b(R.color.t, context), null, 2, null);
        y0Var.U(-483455358);
        z0.l lVar = z0.p.f440847d;
        int i18 = v1.d.f377760a;
        o2.s0 s0VarA = z0.j0.a(lVar, v1.a.f377758k, y0Var, 0);
        y0Var.U(-1323940314);
        i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
        i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.g.P0.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVarC);
        if (!(y0Var.f275858b instanceof j1.e)) {
            j1.l.a();
            throw null;
        }
        y0Var.X();
        if (y0Var.L) {
            y0Var.j(aVar);
        } else {
            y0Var.i0();
        }
        y0Var.f275881y = false;
        h5.a(y0Var, s0VarA, q2.f.f332390e);
        h5.a(y0Var, fVar, q2.f.f332389d);
        h5.a(y0Var, sVar, q2.f.f332391f);
        h5.a(y0Var, q4Var, q2.f.f332392g);
        y0Var.n();
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
        y0Var.U(2058660585);
        y0Var.U(-1163856341);
        z6.h(l7Var, f1VarA, null, y0Var, 8, 4);
        e3.a(z0.a3.g(pVar, ((float) 2.5d) * 8), y0Var, 6);
        e3.a(z0.a3.g(pVar, f16), y0Var, 0);
        y0Var.o(false);
        y0Var.o(false);
        y0Var.o(true);
        y0Var.o(false);
        y0Var.o(false);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new p(l7Var, f16, i16);
        }
    }

    public static final a e(u2 u2Var) {
        return (a) u2Var.getValue();
    }

    public static final void f(di5.a aVar, di5.a aVar2, di5.p pVar, j1.o oVar, int i16) {
        int i17;
        di5.p pVar2;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1405667406);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(aVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(aVar2) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(pVar) ? 256 : 128;
        }
        int i18 = i17;
        if ((i18 & 731) == 146 && y0Var.v()) {
            y0Var.O();
            pVar2 = pVar;
        } else {
            Object obj = j1.e1.f275590a;
            int i19 = v1.t.f377779a1;
            v1.p pVar3 = v1.p.f377778d;
            v1.t tVarF = z0.a3.f(pVar3, 0.0f, 1, null);
            a2.q qVar = a2.r.f743a;
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            a2.y yVar = new a2.y(ct0.a.b(R.color.BW_0_Alpha_0_5, context));
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            v1.t tVarA = w0.b.a(tVarF, a2.q.a(qVar, ph5.c0.i(yVar, new a2.y(ct0.a.b(R.color.a9e, context2))), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null);
            y0Var.U(733328855);
            int i26 = v1.d.f377760a;
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            g3 g3Var = m2.f6320e;
            i3.f fVar = (i3.f) y0Var.i(g3Var);
            g3 g3Var2 = m2.f6326k;
            i3.s sVar = (i3.s) y0Var.i(g3Var2);
            g3 g3Var3 = m2.f6330o;
            q4 q4Var = (q4) y0Var.i(g3Var3);
            q2.g.P0.getClass();
            di5.a aVar3 = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarA);
            boolean z16 = y0Var.f275858b instanceof j1.e;
            if (!z16) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar3);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            di5.p pVar4 = q2.f.f332390e;
            h5.a(y0Var, s0VarC, pVar4);
            di5.p pVar5 = q2.f.f332389d;
            h5.a(y0Var, fVar, pVar5);
            di5.p pVar6 = q2.f.f332391f;
            h5.a(y0Var, sVar, pVar6);
            di5.p pVar7 = q2.f.f332392g;
            h5.a(y0Var, q4Var, pVar7);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            v1.c cVar = v1.a.f377757j;
            float f16 = 8;
            v1.t tVarI = a2.i(a2.g(z0.a3.f(pVar3, 0.0f, 1, null), 2 * f16, 0.0f, 2, null), 0.0f, 34, 0.0f, 0.0f, 13, null);
            y0Var.U(693286680);
            o2.s0 s0VarA = n2.a(z0.p.f440845b, cVar, y0Var, 48);
            y0Var.U(-1323940314);
            i3.f fVar2 = (i3.f) y0Var.i(g3Var);
            i3.s sVar2 = (i3.s) y0Var.i(g3Var2);
            q4 q4Var2 = (q4) y0Var.i(g3Var3);
            di5.q qVarA2 = o2.f0.a(tVarI);
            if (!z16) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar3);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            h5.a(y0Var, s0VarA, pVar4);
            h5.a(y0Var, fVar2, pVar5);
            h5.a(y0Var, sVar2, pVar6);
            h5.a(y0Var, q4Var2, pVar7);
            y0Var.n();
            ((q1.h) qVarA2).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-678309503);
            q2 q2Var = q2.f440859a;
            q1.a(ct0.a.a(R.raw.icons_filled_previous2, a2.y.f773f, y0Var, 48), a3.j(R.string.ig), w0.d0.d(a2.g(z0.a3.j(z0.a3.g(pVar3, 4 * f16), 6 * f16), 1 * f16, 0.0f, 2, null), false, a3.j(R.string.ig), null, aVar2, 5, null), null, null, 0.0f, null, y0Var, 8, 120);
            e3.a(o2.a(q2Var, pVar3, 1.0f, false, 2, null), y0Var, 0);
            Integer numValueOf = Integer.valueOf((i18 >> 6) & 14);
            pVar2 = pVar;
            pVar2.invoke(y0Var, numValueOf);
            e3.a(o2.a(q2Var, pVar3, 1.0f, false, 2, null), y0Var, 0);
            et0.f fVar3 = et0.f.f223735e;
            String strJ = a3.j(R.string.v5);
            kotlin.jvm.internal.o.f(strJ, "<get-str>(...)");
            et0.c.a(aVar, null, fVar3, null, false, strJ, null, y0Var, (i18 & 14) | 0, 90);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new j1(aVar, aVar2, pVar2, i16);
        }
    }
}
