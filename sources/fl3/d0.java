package fl3;

import android.view.View;

/* loaded from: classes3.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f231336d;

    public d0(View view) {
        this.f231336d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f231336d;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
    }
}
