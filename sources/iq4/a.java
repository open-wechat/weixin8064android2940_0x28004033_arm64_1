package iq4;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f272024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f272025e;

    public a(View view, View view2) {
        this.f272024d = view;
        this.f272025e = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f272024d;
        view.getHitRect(rect);
        rect.left -= is4.a.b(view.getContext(), 20);
        rect.top -= is4.a.b(view.getContext(), 20);
        rect.right += is4.a.b(view.getContext(), 20);
        rect.bottom += is4.a.b(view.getContext(), 20);
        this.f272025e.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
