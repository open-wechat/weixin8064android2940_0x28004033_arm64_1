package q03;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.ext.ui.SwipeBackLayout;

/* loaded from: classes6.dex */
public final class e extends wh1.a {

    /* renamed from: m, reason: collision with root package name */
    public final Activity f332057m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f332057m = activity;
    }

    @Override // wh1.t, wh1.w
    public Bitmap getBitmap() {
        return w.b(w.f332088a, getMaskView(), Integer.valueOf(getMaskView().getWidth()), Integer.valueOf(getMaskView().getHeight()), null, 8, null);
    }

    @Override // wh1.t, wh1.w
    public View getContentView() {
        Activity activity = this.f332057m;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ext.ui.SwipeBackActivity");
        SwipeBackLayout swipeBackLayout = ((SwipeBackActivity) activity).f61854e;
        kotlin.jvm.internal.o.f(swipeBackLayout, "getSwipeBackLayout(...)");
        return swipeBackLayout;
    }

    @Override // wh1.t, wh1.w
    public View getMaskView() {
        ViewGroup viewGroupA = a();
        kotlin.jvm.internal.o.f(viewGroupA, "getRootView(...)");
        return viewGroupA;
    }

    @Override // wh1.t, wh1.w
    public boolean p() {
        return true;
    }

    @Override // wh1.t, wh1.w
    public boolean t() {
        return true;
    }
}
