package vz4;

import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f387659d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b holder = (b) obj;
        kotlin.jvm.internal.o.g(holder, "holder");
        LinearLayout linearLayout = holder.f387598b;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
