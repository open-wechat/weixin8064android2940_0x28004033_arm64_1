package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a7 f361292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f361293e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(a7 a7Var, int i16) {
        super(1);
        this.f361292d = a7Var;
        this.f361293e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        c75.s0 s0Var;
        int i16;
        int i17;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        a7 a7Var = this.f361292d;
        a7Var.getClass();
        y42.l0 l0Var = observer.f12658g;
        if (l0Var != null && (view = observer.f12655d) != null && (s0Var = observer.f12659h) != null) {
            int i18 = this.f361293e;
            observer.y(s0Var, view, l0Var, i18);
            if (l0Var.B == 1 && !observer.f12665q) {
                if (i18 < l0Var.E || (i18 >= (i17 = l0Var.F) && i17 != 0)) {
                    if (view.getVisibility() == 0 && (i16 = l0Var.F) != 0) {
                        b52.h hVar = l0Var.f429613d;
                        if (i18 == i16) {
                            observer.c(s0Var, view, l0Var, true, new t6(hVar, a7Var, s0Var));
                        } else {
                            b52.k.b(observer, s0Var, view, l0Var, false, null, 16, null);
                        }
                    }
                } else if (view.getVisibility() == 8) {
                    if (i18 != l0Var.E) {
                        b52.k.a(observer, s0Var, view, l0Var, false, null, 16, null);
                        di5.l lVar = a7Var.f360777n;
                        if (lVar != null) {
                            lVar.invoke(s0Var);
                        }
                    } else if (!l0Var.D) {
                        b52.k.a(observer, s0Var, view, l0Var, true, null, 16, null);
                        di5.l lVar2 = a7Var.f360777n;
                        if (lVar2 != null) {
                            lVar2.invoke(s0Var);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
