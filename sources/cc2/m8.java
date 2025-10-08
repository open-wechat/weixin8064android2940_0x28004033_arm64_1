package cc2;

import com.tencent.mm.plugin.finder.live.view.kc;
import y62.xu;

/* loaded from: classes.dex */
public final class m8 implements d7 {

    /* renamed from: a */
    public final /* synthetic */ xu f22446a;

    public m8(xu xuVar) {
        this.f22446a = xuVar;
    }

    public void b(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f22446a.K3(callback);
    }

    public kotlinx.coroutines.x0 c() {
        kc kcVar = this.f22446a.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            return k0Var.getViewScope();
        }
        return null;
    }
}
