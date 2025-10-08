package rg2;

import android.view.View;

/* loaded from: classes2.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f345722d = new j0();

    public j0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        return Boolean.valueOf(!cg2.a.f23645a.b(1, view, 0.5f));
    }
}
