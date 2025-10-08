package j42;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f276628d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276629e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f276630f;

    public m(View view, int i16, int i17) {
        this.f276628d = view;
        this.f276629e = i16;
        this.f276630f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f276628d;
        view.getHitRect(rect);
        rect.inset(-this.f276629e, -this.f276630f);
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
