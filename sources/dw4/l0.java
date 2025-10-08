package dw4;

import android.view.View;

/* loaded from: classes6.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f216901d = new l0();

    public l0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = it.getTag();
        if (kotlin.jvm.internal.o.b(tag, 1)) {
            xc3.p view = xc3.p.f422363g;
            kotlin.jvm.internal.o.g(view, "view");
            return new xc3.q(view, 1);
        }
        if (kotlin.jvm.internal.o.b(tag, 2)) {
            xc3.p view2 = xc3.p.f422364h;
            kotlin.jvm.internal.o.g(view2, "view");
            return new xc3.q(view2, 1);
        }
        if (kotlin.jvm.internal.o.b(tag, 3)) {
            xc3.p view3 = xc3.p.f422365i;
            kotlin.jvm.internal.o.g(view3, "view");
            return new xc3.q(view3, 1);
        }
        xc3.p view4 = xc3.p.f422371r;
        kotlin.jvm.internal.o.g(view4, "view");
        return new xc3.q(view4, 1);
    }
}
