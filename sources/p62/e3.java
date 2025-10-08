package p62;

import com.tencent.mm.plugin.finder.live.plugin.iv;
import com.tencent.mm.view.MMPAGView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class e3 implements s65.v1 {

    /* renamed from: d */
    public final WeakReference f324711d;

    /* renamed from: e */
    public final /* synthetic */ j3 f324712e;

    public e3(j3 j3Var, j3 viewCallback) {
        kotlin.jvm.internal.o.g(viewCallback, "viewCallback");
        this.f324712e = j3Var;
        this.f324711d = new WeakReference(viewCallback);
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        j3 j3Var = (j3) this.f324711d.get();
        boolean z16 = j3Var == null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f324712e.f324851h, "onAnimationEnd emptyViewCallback:" + z16, null);
        if (j3Var != null) {
            iv ivVar = j3Var.f324847d;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ld2.u.n(ivVar, kotlinx.coroutines.internal.b0.f293133a, null, new d3(j3Var, this, null), 2, null);
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
