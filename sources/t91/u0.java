package t91;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class u0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f362705a;

    public u0(x0 x0Var) {
        this.f362705a = x0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        x0 x0Var = this.f362705a;
        m2.j(x0Var.A, "run pending exceptionListener", null);
        di5.a aVar = x0Var.F;
        if (aVar != null) {
            aVar.invoke();
        }
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
