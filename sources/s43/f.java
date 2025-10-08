package s43;

import android.graphics.Matrix;
import android.view.View;
import com.tencent.mm.ui.base.MultiTouchImageView;
import hl.a1;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements z43.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f351778a;

    public f(g gVar) {
        this.f351778a = gVar;
    }

    @Override // z43.c
    public Matrix a() {
        a1 a1Var = this.f351778a.f351779o;
        if (a1Var != null) {
            return a1Var.d().getMainMatrix();
        }
        o.o("rootVB");
        throw null;
    }

    @Override // z43.c
    public View getView() {
        g gVar = this.f351778a;
        a1 a1Var = gVar.f351779o;
        if (a1Var == null) {
            o.o("rootVB");
            throw null;
        }
        View activeView = a1Var.i().getActiveView();
        if (activeView != null) {
            return activeView;
        }
        a1 a1Var2 = gVar.f351779o;
        if (a1Var2 == null) {
            o.o("rootVB");
            throw null;
        }
        MultiTouchImageView multiTouchImageViewG = a1Var2.g();
        o.f(multiTouchImageViewG, "getNormalImage(...)");
        return multiTouchImageViewG;
    }
}
