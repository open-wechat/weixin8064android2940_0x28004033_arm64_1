package bk2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f16665d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f16666e;

    public a(b bVar, ViewGroup viewGroup) {
        this.f16665d = bVar;
        this.f16666e = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f16665d.v0()) {
            ViewGroup viewGroup = this.f16666e;
            if (viewGroup.getLayoutParams() == null || !(viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() + is4.a.b(viewGroup.getContext(), 16));
        }
    }
}
