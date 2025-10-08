package j03;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f275304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f275305e;

    public g(h hVar, View view, View view2) {
        this.f275304d = view;
        this.f275305e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        View view = this.f275304d;
        view.getHitRect(rect);
        rect.left -= is4.a.b(view.getContext(), 20);
        rect.top -= is4.a.b(view.getContext(), 20);
        rect.right += is4.a.b(view.getContext(), 20);
        rect.bottom += is4.a.b(view.getContext(), 20);
        this.f275305e.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
