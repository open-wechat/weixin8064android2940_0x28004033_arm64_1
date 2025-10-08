package wa2;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f390126d;

    public g(ViewGroup viewGroup) {
        this.f390126d = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewGroup viewGroup = this.f390126d;
        viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        viewGroup.setTranslationY(viewGroup.getHeight() / 2.0f);
    }
}
