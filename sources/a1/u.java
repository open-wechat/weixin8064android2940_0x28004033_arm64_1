package a1;

import j1.d5;
import j1.e4;
import j1.k3;
import java.util.Map;

/* loaded from: classes12.dex */
public final class u implements s {

    /* renamed from: a, reason: collision with root package name */
    public final d5 f321a;

    /* renamed from: b, reason: collision with root package name */
    public final h f322b;

    public u(d5 itemsSnapshot) {
        kotlin.jvm.internal.o.g(itemsSnapshot, "itemsSnapshot");
        this.f321a = itemsSnapshot;
        this.f322b = new h();
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    public Object a(int i16) {
        androidx.compose.foundation.lazy.layout.c cVarB = ((a0) this.f321a.getValue()).b(i16);
        return ((m) cVarB.f6073c).f262b.invoke(Integer.valueOf(i16 - cVarB.f6071a));
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    public Map b() {
        return ((a0) this.f321a.getValue()).f110d;
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    public Object c(int i16) {
        androidx.compose.foundation.lazy.layout.c cVarB = ((a0) this.f321a.getValue()).b(i16);
        int i17 = i16 - cVarB.f6071a;
        di5.l lVar = ((m) cVarB.f6073c).f261a;
        Object objInvoke = lVar != null ? lVar.invoke(Integer.valueOf(i17)) : null;
        return objInvoke == null ? androidx.compose.foundation.lazy.layout.a0.a(i16) : objInvoke;
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    public void d(int i16, j1.o oVar, int i17) {
        int i18;
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1704733014);
        if ((i17 & 14) == 0) {
            i18 = (y0Var.c(i16) ? 4 : 2) | i17;
        } else {
            i18 = i17;
        }
        if ((i17 & 112) == 0) {
            i18 |= y0Var.e(this) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            ((a0) this.f321a.getValue()).a(this.f322b, i16, y0Var, ((i18 << 3) & 112) | 512);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new t(this, i16, i17);
    }

    @Override // androidx.compose.foundation.lazy.layout.l
    public int e() {
        return ((androidx.compose.foundation.lazy.layout.b0) ((a0) this.f321a.getValue()).f107a).f6070c;
    }
}
