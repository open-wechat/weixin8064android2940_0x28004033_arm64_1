package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p2 f361154d = new p2();

    public p2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view;
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        if (observer.f12661m == 39) {
            u2 u2Var = observer instanceof u2 ? (u2) observer : null;
            if (u2Var != null && (view = u2Var.f12655d) != null) {
                view.post(new o2(observer));
            }
        }
        return oh5.f0.f319900a;
    }
}
