package rq2;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import kotlinx.coroutines.y0;

/* loaded from: classes11.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f348578d;

    public k(o oVar) {
        this.f348578d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f348578d;
        boolean z16 = oVar.f348586e && (ProcessExplicitBackgroundOwner.INSTANCE.isBackground() || ProcessDeepBackgroundOwner.INSTANCE.isBackground());
        if (oVar.f348584c || z16) {
            kotlinx.coroutines.l.d(y0.b(), null, null, new f(oVar, null), 3, null);
        } else {
            ah0.v.V(new j(oVar));
        }
    }
}
