package p43;

import android.widget.FrameLayout;
import hl.y0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i f324369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(1);
        this.f324369d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n43.b visibility = (n43.b) obj;
        kotlin.jvm.internal.o.g(visibility, "$this$visibility");
        i iVar = this.f324369d;
        y0 y0Var = iVar.f324370v;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutC = y0Var.c();
        kotlin.jvm.internal.o.f(frameLayoutC, "getBtnShare(...)");
        visibility.b(frameLayoutC);
        y0 y0Var2 = iVar.f324370v;
        if (y0Var2 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutB = y0Var2.b();
        kotlin.jvm.internal.o.f(frameLayoutB, "getBtnSave(...)");
        visibility.b(frameLayoutB);
        y0 y0Var3 = iVar.f324370v;
        if (y0Var3 == null) {
            kotlin.jvm.internal.o.o("rootVB");
            throw null;
        }
        FrameLayout frameLayoutA = y0Var3.a();
        kotlin.jvm.internal.o.f(frameLayoutA, "getBtnMore(...)");
        visibility.b(frameLayoutA);
        return f0.f319900a;
    }
}
