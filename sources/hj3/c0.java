package hj3;

import android.view.View;

/* loaded from: classes.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f262151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f262152e;

    public c0(View view, int i16) {
        this.f262151d = view;
        this.f262152e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f262151d;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.f262152e);
        view.requestLayout();
    }
}
