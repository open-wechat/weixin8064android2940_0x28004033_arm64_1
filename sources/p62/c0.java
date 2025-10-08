package p62;

import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class c0 implements s65.v1 {

    /* renamed from: d */
    public final WeakReference f324663d;

    /* renamed from: e */
    public final /* synthetic */ i0 f324664e;

    public c0(i0 i0Var, i0 viewCallback) {
        kotlin.jvm.internal.o.g(viewCallback, "viewCallback");
        this.f324664e = i0Var;
        this.f324663d = new WeakReference(viewCallback);
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        i0 i0Var = (i0) this.f324663d.get();
        boolean z16 = i0Var == null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f324664e.f324817m, "onAnimationEnd emptyViewCallback:" + z16, null);
        if (i0Var != null) {
            iv ivVar = i0Var.f324814g;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(ivVar, kotlinx.coroutines.internal.b0.f293133a, null, new b0(i0Var, this, null), 2, null);
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
