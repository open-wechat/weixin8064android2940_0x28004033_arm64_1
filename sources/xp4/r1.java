package xp4;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes7.dex */
public class r1 implements zw.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t1 f426098a;

    public r1(t1 t1Var) {
        this.f426098a = t1Var;
    }

    public void a(ViewGroup viewGroup, View view, int i16) {
        u1 u1Var;
        t1 t1Var = this.f426098a;
        c2 c2Var = t1Var.f426122i;
        if (c2Var == null || (u1Var = t1Var.f426119f) == null) {
            return;
        }
        boolean z16 = u1Var.f426149w;
        if (!z16 ? u1Var.f426138i || i16 != u1Var.f426147u + 1 : u1Var.f426138i || i16 != u1Var.f426147u + 2) {
            c2Var.b(viewGroup, view, i16);
            return;
        }
        boolean z17 = u1Var.f426138i;
        if (!z17 && i16 == u1Var.f426147u) {
            if (u1Var.f426150x) {
                c2Var.c(viewGroup, view, i16);
                return;
            }
            return;
        }
        if (!z17 && i16 == u1Var.f426147u + 1) {
            if (z16) {
                if (com.tencent.mm.storage.d3.E4(t1Var.f426123j)) {
                    t1Var.f426122i.a(viewGroup, view, i16);
                    return;
                } else {
                    t1Var.f426119f.a(0);
                    return;
                }
            }
            return;
        }
        if (z17 && u1Var.g(i16)) {
            t1Var.f426122i.a(viewGroup, view, i16);
            return;
        }
        u1 u1Var2 = t1Var.f426119f;
        if (u1Var2.f426138i && !u1Var2.g(i16)) {
            t1Var.f426122i.d(viewGroup, view, i16);
            return;
        }
        u1 u1Var3 = t1Var.f426119f;
        if (u1Var3.f426138i || !u1Var3.g(i16)) {
            return;
        }
        t1Var.f426122i.e(viewGroup, view, i16);
    }
}
