package pk0;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f327919a;

    public l(c0 c0Var) {
        this.f327919a = c0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        c0 c0Var = this.f327919a;
        m2.j(c0Var.f327863y, "run pending exceptionListener", null);
        di5.a aVar = c0Var.K;
        if (aVar != null) {
            ((p) aVar).invoke();
        }
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
