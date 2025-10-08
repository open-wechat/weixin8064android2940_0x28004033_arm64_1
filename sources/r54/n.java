package r54;

import android.R;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342567d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a0 a0Var) {
        super(0);
        this.f342567d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) ((View) ((oh5.n) this.f342567d.F1).getValue()).findViewById(R.id.content);
    }
}
