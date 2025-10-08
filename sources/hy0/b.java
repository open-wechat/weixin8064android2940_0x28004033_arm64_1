package hy0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.particles.ConfettiView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f265610a;

    public b(ViewGroup viewGroup) {
        this.f265610a = viewGroup;
    }

    @Override // hy0.a
    public void a(View confettiView) {
        o.g(confettiView, "confettiView");
        confettiView.invalidate();
    }

    @Override // hy0.a
    public void b(ConfettiView confettiView) {
        o.g(confettiView, "confettiView");
        if (confettiView.f68184e) {
            return;
        }
        confettiView.f68184e = true;
        ViewParent parent = confettiView.getParent();
        if (parent != null) {
            parent.requestLayout();
        }
    }

    @Override // hy0.a
    public void c(View confettiView) {
        o.g(confettiView, "confettiView");
        ViewParent parent = confettiView.getParent();
        ViewGroup viewGroup = this.f265610a;
        if (parent != null && !o.b(parent, viewGroup)) {
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(confettiView);
            }
        }
        if (viewGroup != null) {
            viewGroup.addView(confettiView);
        }
    }

    @Override // hy0.a
    public int getHeight() {
        ViewGroup viewGroup = this.f265610a;
        if (viewGroup != null) {
            return viewGroup.getHeight();
        }
        return 0;
    }

    @Override // hy0.a
    public int getWidth() {
        ViewGroup viewGroup = this.f265610a;
        if (viewGroup != null) {
            return viewGroup.getWidth();
        }
        return 0;
    }
}
