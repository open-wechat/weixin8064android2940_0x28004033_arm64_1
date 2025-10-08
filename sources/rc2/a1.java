package rc2;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f344146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f344147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f344148f;

    public a1(View view, e1 e1Var, float f16) {
        this.f344146d = view;
        this.f344147e = e1Var;
        this.f344148f = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator duration = this.f344146d.animate().setDuration(this.f344147e.f344189t);
        float f16 = this.f344148f;
        duration.scaleX(f16).scaleY(f16).start();
    }
}
