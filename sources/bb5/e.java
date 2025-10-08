package bb5;

import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f14104d;

    public e(g gVar) {
        this.f14104d = gVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        o.g(v16, "v");
        this.f14104d.getClass();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        o.g(v16, "v");
        this.f14104d.getClass();
    }
}
