package q2;

import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes12.dex */
public final class c2 extends j1.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(w root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
    }

    @Override // j1.e
    public void b(int i16, int i17) {
        ((w) this.f275528c).F(i16, i17);
    }

    @Override // j1.a, j1.e
    public void c() {
        r1 r1Var = ((w) this.f275526a).f332488m;
        if (r1Var != null) {
            ((AndroidComposeView) r1Var).l();
        }
    }

    @Override // j1.e
    public void e(int i16, int i17, int i18) {
        ((w) this.f275528c).B(i16, i17, i18);
    }

    @Override // j1.e
    public void f(int i16, Object obj) {
        w instance = (w) obj;
        kotlin.jvm.internal.o.g(instance, "instance");
    }

    @Override // j1.e
    public void g(int i16, Object obj) {
        w instance = (w) obj;
        kotlin.jvm.internal.o.g(instance, "instance");
        ((w) this.f275528c).t(i16, instance);
    }

    @Override // j1.a
    public void j() {
        ((w) this.f275526a).E();
    }
}
