package uq0;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class q implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f374775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f374776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f374777f;

    public q(View view, int i16, View view2) {
        this.f374775d = view;
        this.f374776e = i16;
        this.f374777f = view2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        Rect rect = new Rect();
        View view2 = this.f374775d;
        view2.getHitRect(rect);
        int i36 = rect.top;
        int i37 = this.f374776e;
        rect.top = i36 - i37;
        rect.left -= i37;
        rect.bottom += i37;
        rect.right += i37;
        this.f374777f.setTouchDelegate(new TouchDelegate(rect, view2));
    }
}
