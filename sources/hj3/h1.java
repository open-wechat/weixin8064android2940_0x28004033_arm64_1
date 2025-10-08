package hj3;

import android.view.View;

/* loaded from: classes.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f262195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f262196e;

    public h1(View view, int i16) {
        this.f262195d = view;
        this.f262196e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f262195d;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), this.f262196e);
        view.requestLayout();
    }
}
