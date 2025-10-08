package md2;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f304047d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304048e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f304049f;

    public g3(View view, int i16, int i17) {
        this.f304047d = view;
        this.f304048e = i16;
        this.f304049f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f304047d;
        view.getHitRect(rect);
        rect.inset(-this.f304048e, -this.f304049f);
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
