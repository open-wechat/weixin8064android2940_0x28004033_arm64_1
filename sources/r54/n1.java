package r54;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class n1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final WeakReference f342569d;

    public n1(com.tencent.mm.modelbase.u0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        this.f342569d = new WeakReference(obj);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.modelbase.u0 u0Var = (com.tencent.mm.modelbase.u0) this.f342569d.get();
        if (u0Var != null) {
            u0Var.onSceneEnd(i16, i17, str, n1Var);
        }
    }
}
