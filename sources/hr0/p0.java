package hr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f264483a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f264484b;

    /* renamed from: c, reason: collision with root package name */
    public final float f264485c;

    public p0(s0 flashPlugin, xq0.z controller) {
        kotlin.jvm.internal.o.g(flashPlugin, "flashPlugin");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f264483a = new WeakReference(flashPlugin);
        this.f264484b = new WeakReference(controller);
        this.f264485c = ((Number) ((oh5.n) flashPlugin.f264499o).getValue()).floatValue();
    }
}
