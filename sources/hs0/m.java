package hs0;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x;
import gt0.d0;
import gt0.f0;
import gt0.w;
import i3.q;
import i3.r;
import i3.s;
import j1.c2;
import j1.e1;
import j1.e4;
import j1.g3;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.r4;
import j1.u2;
import j1.y0;
import java.util.List;
import o2.f1;
import o2.s0;
import v1.p;
import v1.t;
import z0.a0;
import z0.a3;
import z0.v1;
import z0.y;

/* loaded from: classes12.dex */
public abstract class m {
    public static final void a(List imagePathList, t tVar, int i16, j1.o oVar, int i17, int i18) {
        int i19;
        boolean z16;
        kotlin.jvm.internal.o.g(imagePathList, "imagePathList");
        y0 y0Var = (y0) oVar;
        y0Var.V(-1804522395);
        int i26 = i18 & 2;
        p pVar = p.f377778d;
        t tVar2 = i26 != 0 ? pVar : tVar;
        int i27 = (i18 & 4) != 0 ? -1 : i16;
        Object obj = e1.f275590a;
        d0 d0VarA = f0.a(0, y0Var, 0, 1);
        y0Var.U(-1687182853);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = r4.c(Float.valueOf(0.0f), null, 2, null);
            y0Var.g0(objY);
        }
        u2 u2Var = (u2) objY;
        y0Var.o(false);
        y0Var.U(-1687182789);
        Object objY2 = y0Var.y();
        if (objY2 == obj2) {
            objY2 = r4.c(new q(r.a(0, 0)), null, 2, null);
            y0Var.g0(objY2);
        }
        u2 u2Var2 = (u2) objY2;
        y0Var.o(false);
        c2.c(imagePathList, new h(imagePathList, u2Var, null), y0Var, 72);
        long j16 = ((q) u2Var2.getValue()).f266512a;
        float fFloatValue = ((Number) u2Var.getValue()).floatValue();
        y0Var.U(-1687182554);
        boolean zD = y0Var.d(j16) | y0Var.b(fFloatValue);
        Object objY3 = y0Var.y();
        if (zD || objY3 == obj2) {
            float fFloatValue2 = ((Number) u2Var.getValue()).floatValue() * ((int) (((q) u2Var2.getValue()).f266512a >> 32));
            objY3 = Integer.valueOf((((float) q.b(((q) u2Var2.getValue()).f266512a)) > fFloatValue2 ? Float.valueOf(((q.b(((q) u2Var2.getValue()).f266512a) - fFloatValue2) / 2) + fFloatValue2) : Integer.valueOf(q.b(((q) u2Var2.getValue()).f266512a))).intValue());
            y0Var.g0(objY3);
        }
        int iIntValue = ((Number) objY3).intValue();
        y0Var.o(false);
        int i28 = (i17 >> 3) & 14;
        y0Var.U(733328855);
        int i29 = i28 >> 3;
        s0 s0VarC = y.c(v1.a.f377748a, false, y0Var, (i29 & 112) | (i29 & 14));
        y0Var.U(-1323940314);
        g3 g3Var = m2.f6320e;
        i3.f fVar = (i3.f) y0Var.i(g3Var);
        s sVar = (s) y0Var.i(m2.f6326k);
        q4 q4Var = (q4) y0Var.i(m2.f6330o);
        q2.g.P0.getClass();
        di5.a aVar = q2.f.f332387b;
        di5.q qVarA = o2.f0.a(tVar2);
        int i36 = ((((i28 << 3) & 112) << 9) & 7168) | 6;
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
        ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, Integer.valueOf((i36 >> 3) & 112));
        y0Var.U(2058660585);
        y0Var.U(-2137368960);
        if (((i36 >> 9) & 14 & 11) == 2 && y0Var.v()) {
            y0Var.O();
            i19 = i27;
            z16 = false;
        } else {
            a0 a0Var = a0.f440726a;
            int size = imagePathList.size();
            t tVarE = a3.e(pVar, 0.0f, 1, null);
            y0Var.U(1648959028);
            boolean zE = y0Var.e(u2Var2);
            Object objY4 = y0Var.y();
            if (zE || objY4 == obj2) {
                objY4 = new i(u2Var2);
                y0Var.g0(objY4);
            }
            y0Var.o(false);
            i19 = i27;
            w.a(size, f1.a(tVarE, (di5.l) objY4), d0VarA, false, 0.0f, null, null, null, null, q1.i.b(y0Var, -2075819460, true, new j(a0Var, imagePathList)), y0Var, 805306416, 504);
            y0Var.U(-1687181427);
            if (iIntValue <= 0 || i19 <= 0) {
                z16 = false;
            } else {
                float fA = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36550dv)));
                y0Var.U(1648959803);
                boolean zC = y0Var.c(i19) | y0Var.c(iIntValue);
                Object objY5 = y0Var.y();
                if (zC || objY5 == obj2) {
                    float f16 = 3 * fA;
                    float f17 = iIntValue + f16;
                    float f18 = i19 - f16;
                    if (f17 > f18) {
                        f17 = f18;
                    }
                    objY5 = Float.valueOf(f17);
                    y0Var.g0(objY5);
                }
                float fFloatValue3 = ((Number) objY5).floatValue();
                z16 = false;
                y0Var.o(false);
                b(d0VarA, v1.a(pVar, 0, ((int) fFloatValue3) / ((i3.f) y0Var.i(g3Var)).getDensity()), y0Var, 0, 0);
            }
            y0Var.o(z16);
        }
        y0Var.o(z16);
        y0Var.o(z16);
        y0Var.o(true);
        y0Var.o(z16);
        y0Var.o(z16);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new k(imagePathList, tVar2, i19, i17, i18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(gt0.d0 r25, v1.t r26, j1.o r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hs0.m.b(gt0.d0, v1.t, j1.o, int, int):void");
    }

    public static final float c(String str) throws Throwable {
        Point point = new Point();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        x.F(str, options);
        point.x = options.outWidth;
        point.y = options.outHeight;
        if (com.tencent.mm.sdk.platformtools.l.a(str) % 180 != 0) {
            int i16 = point.y;
            point.y = point.x;
            point.x = i16;
        }
        float f16 = point.y;
        Integer numValueOf = Integer.valueOf(point.x);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        return f16 / (numValueOf != null ? numValueOf.intValue() : 1);
    }
}
