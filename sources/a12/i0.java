package a12;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f458e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f459f;

    public i0(View view, int i16, View view2) {
        this.f457d = view;
        this.f458e = i16;
        this.f459f = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f457d;
        view.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f458e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f459f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
