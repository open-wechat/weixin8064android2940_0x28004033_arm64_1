package ou;

import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class x extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f322455a;

    public x(c0 c0Var) {
        this.f322455a = c0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MicroMsg.MagicEcsTLBaseBiz", "run pending exceptionListener", null);
        c0 c0Var = this.f322455a;
        c0Var.getClass();
        di5.a aVar = c0Var.B;
        if (aVar != null) {
            aVar.invoke();
        }
        ProcessUIResumedStateOwner.INSTANCE.removeLifecycleCallback(this);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
