package ne;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes8.dex */
public final class m1 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f310617d;

    public m1(di5.l lVar) {
        this.f310617d = lVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View v16, WindowInsets insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        this.f310617d.invoke("onApplyWindowInsets");
        return insets;
    }
}
