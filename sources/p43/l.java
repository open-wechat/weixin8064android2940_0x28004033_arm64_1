package p43;

import android.graphics.Matrix;
import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;
import hl.x0;

/* loaded from: classes3.dex */
public final class l implements z43.c {

    /* renamed from: a */
    public final /* synthetic */ n f324372a;

    public l(n nVar) {
        this.f324372a = nVar;
    }

    @Override // z43.c
    public Matrix a() {
        x0 x0Var = this.f324372a.f324375p;
        if (x0Var != null) {
            return x0Var.a().getMainMatrix();
        }
        kotlin.jvm.internal.o.o("rootVB");
        throw null;
    }

    @Override // z43.c
    public View getView() {
        x0 x0Var = this.f324372a.f324375p;
        if (x0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        MultiTouchImageView multiTouchImageViewB = x0Var.b();
        kotlin.jvm.internal.o.f(multiTouchImageViewB, "getNormalImage(...)");
        return multiTouchImageViewB;
    }
}
