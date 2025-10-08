package cp2;

import android.view.View;

/* loaded from: classes3.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f205199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f205200e;

    public x(View view, float f16) {
        this.f205199d = view;
        this.f205200e = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f205199d;
        float f16 = this.f205200e;
        view.setScaleX(f16);
        view.setScaleY(f16);
        view.setPivotX(0.0f);
    }
}
