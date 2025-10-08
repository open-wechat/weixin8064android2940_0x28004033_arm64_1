package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class m4 implements n4 {

    /* renamed from: b, reason: collision with root package name */
    public static final m4 f6334b = new m4();

    @Override // androidx.compose.ui.platform.n4
    public di5.a a(AbstractComposeView view) {
        kotlin.jvm.internal.o.g(view, "view");
        if (!view.isAttachedToWindow()) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            l4 l4Var = new l4(view, h0Var);
            view.addOnAttachStateChangeListener(l4Var);
            h0Var.f292782d = new j4(view, l4Var);
            return new k4(h0Var);
        }
        androidx.lifecycle.y yVarA = androidx.lifecycle.n1.a(view);
        if (yVarA != null) {
            androidx.lifecycle.o lifecycle = yVarA.getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "lco.lifecycle");
            return o4.a(view, lifecycle);
        }
        throw new IllegalStateException(("View tree for " + view + " has no ViewTreeLifecycleOwner").toString());
    }
}
