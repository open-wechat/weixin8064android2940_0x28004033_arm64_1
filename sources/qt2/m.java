package qt2;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f339924d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f339925e;

    public m(n nVar, View view, View view2) {
        this.f339924d = view;
        this.f339925e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        View view = this.f339924d;
        view.getHitRect(rect);
        rect.left -= is4.a.b(view.getContext(), 20);
        rect.top -= is4.a.b(view.getContext(), 20);
        rect.right += is4.a.b(view.getContext(), 20);
        rect.bottom += is4.a.b(view.getContext(), 20);
        this.f339925e.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
