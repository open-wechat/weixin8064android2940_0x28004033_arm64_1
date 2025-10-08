package cb3;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f21765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f21766e;

    public f(View view, View view2) {
        this.f21765d = view;
        this.f21766e = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f21765d;
        view.getHitRect(rect);
        rect.left -= is4.a.b(view.getContext(), 20);
        rect.top -= is4.a.b(view.getContext(), 20);
        rect.right += is4.a.b(view.getContext(), 20);
        rect.bottom += is4.a.b(view.getContext(), 20);
        this.f21766e.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
