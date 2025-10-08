package fj3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a */
    public float f229798a;

    /* renamed from: b */
    public gj3.c f229799b;

    /* renamed from: c */
    public gj3.c f229800c;

    /* renamed from: d */
    public gj3.c f229801d;

    /* renamed from: e */
    public final Set f229802e = new HashSet();

    /* renamed from: f */
    public final FrameLayout.LayoutParams f229803f = new FrameLayout.LayoutParams(-1, -1);

    /* renamed from: g */
    public final List f229804g = new ArrayList();

    /* renamed from: h */
    public final int f229805h = 2;

    public final f a(gj3.i callbackComponent) {
        kotlin.jvm.internal.o.g(callbackComponent, "callbackComponent");
        ((HashSet) this.f229802e).add(callbackComponent);
        return this;
    }

    public final u b(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (this.f229798a == 0.0f) {
            throw new IllegalStateException("expandHeight should not be zero");
        }
        u uVar = new u(context, this);
        root.removeView(uVar);
        root.addView(uVar);
        return uVar;
    }
}
