package n6;

import a2.a0;
import a2.g0;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.platform.h3;
import j1.c2;
import j1.e4;
import j1.k3;
import j1.o1;
import j1.p4;
import j1.u2;
import j1.y0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public abstract class x {
    public static final s a(v6.j request, k6.j imageLoader, e eVar, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(imageLoader, "imageLoader");
        y0 y0Var = (y0) oVar;
        y0Var.U(604402625);
        if ((i17 & 4) != 0) {
            int i18 = e.f309075a;
            eVar = d.f309074b;
        }
        Object obj = request.f379181b;
        if (obj instanceof g0) {
            c("ImageBitmap");
            throw null;
        }
        if (obj instanceof e2.e) {
            c("ImageVector");
            throw null;
        }
        if (obj instanceof d2.c) {
            c("Painter");
            throw null;
        }
        if (!(request.f379182c == null)) {
            throw new IllegalArgumentException("request.target must be null.".toString());
        }
        y0Var.U(-723524056);
        y0Var.U(-3687241);
        Object objY = y0Var.y();
        int i19 = j1.o.f275753a;
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            o0 o0Var = p1.f293214a;
            o1 o1Var = new o1(c2.h(((yk5.a) b0.f293133a).f437514h, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        x0 x0Var = ((o1) objY).f275755d;
        y0Var.o(false);
        y0Var.U(-3686930);
        boolean zE = y0Var.e(x0Var);
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj2) {
            objY2 = new s(x0Var, request, imageLoader);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        s sVar = (s) objY2;
        sVar.getClass();
        ((p4) sVar.f309109v).setValue(request);
        ((p4) sVar.f309110w).setValue(imageLoader);
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        sVar.f309106s = eVar;
        sVar.f309107t = ((Boolean) y0Var.i(h3.f6258a)).booleanValue();
        d(sVar, request, imageLoader, y0Var, 576);
        y0Var.o(false);
        return sVar;
    }

    public static final d2.c b(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            kotlin.jvm.internal.o.f(bitmap, "bitmap");
            return new d2.a(a2.e.b(bitmap), 0L, 0L, 6, null);
        }
        if (drawable instanceof ColorDrawable) {
            return new d2.b(a0.b(((ColorDrawable) drawable).getColor()), null);
        }
        Drawable drawableMutate = drawable.mutate();
        kotlin.jvm.internal.o.f(drawableMutate, "mutate()");
        return new b8.c(drawableMutate);
    }

    public static final Void c(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". If you wish to display this " + str + ", use androidx.compose.foundation.Image.");
    }

    public static final void d(s sVar, v6.j jVar, k6.j jVar2, j1.o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.V(-234146095);
        boolean z16 = sVar.f309107t;
        u2 u2Var = sVar.f309105r;
        if (z16) {
            Drawable drawableC = z6.h.c(jVar, jVar.B, jVar.A, jVar.H.f379130g);
            ((p4) u2Var).setValue(drawableC != null ? b(drawableC) : null);
            e4 e4VarQ = y0Var.q();
            if (e4VarQ == null) {
                return;
            }
            ((k3) e4VarQ).f275697d = new t(sVar, jVar, jVar2, i16);
            return;
        }
        k key = (k) ((p4) sVar.f309108u).getValue();
        y0Var.U(-3686930);
        boolean zE = y0Var.e(key);
        Object objY = y0Var.y();
        Object obj = j1.n.f275719a;
        if (zE || objY == obj) {
            objY = key.a();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        d2.c cVar = (d2.c) objY;
        y6.e eVar = jVar.G.f379140e;
        if (eVar == null) {
            eVar = ((k6.p) jVar2).f286574c.f379125b;
        }
        if (!(eVar instanceof y6.c)) {
            ((p4) u2Var).setValue(cVar);
            e4 e4VarQ2 = y0Var.q();
            if (e4VarQ2 == null) {
                return;
            }
            ((k3) e4VarQ2).f275697d = new u(sVar, jVar, jVar2, i16);
            return;
        }
        y0Var.U(-3686930);
        boolean zE2 = y0Var.e(jVar);
        Object objY2 = y0Var.y();
        if (zE2 || objY2 == obj) {
            objY2 = new z(null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        z zVar = (z) objY2;
        if (key instanceof i) {
            zVar.f309128a = key.a();
        }
        if (key instanceof j) {
            v6.k kVar = ((j) key).f309084b.f379216c;
            if (kVar.f379208c != o6.d.MEMORY_CACHE) {
                d2.c cVar2 = (d2.c) zVar.f309128a;
                w6.g gVar = jVar.G.f379138c;
                if (gVar == null) {
                    gVar = w6.g.FIT;
                }
                w6.g gVar2 = gVar;
                int i17 = ((y6.c) eVar).f430135b;
                boolean z17 = !kVar.f379209d;
                kotlin.jvm.internal.o.g(key, "key");
                y0Var.U(-1764073009);
                y0Var.U(-3686930);
                boolean zE3 = y0Var.e(key);
                Object objY3 = y0Var.y();
                if (zE3 || objY3 == obj) {
                    objY3 = new a(cVar2, cVar, gVar2, i17, z17);
                    y0Var.g0(objY3);
                }
                y0Var.o(false);
                y0Var.o(false);
                ((p4) u2Var).setValue((a) objY3);
                e4 e4VarQ3 = y0Var.q();
                if (e4VarQ3 == null) {
                    return;
                }
                ((k3) e4VarQ3).f275697d = new w(sVar, jVar, jVar2, i16);
                return;
            }
        }
        ((p4) u2Var).setValue(cVar);
        e4 e4VarQ4 = y0Var.q();
        if (e4VarQ4 == null) {
            return;
        }
        ((k3) e4VarQ4).f275697d = new v(sVar, jVar, jVar2, i16);
    }
}
