package gv;

import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f256318a;

    public p0(v0 v0Var) {
        this.f256318a = v0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MicroMsg.MagicBrandBaseBiz", "run pending exceptionListener", null);
        v0 v0Var = this.f256318a;
        v0Var.getClass();
        ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandDisconnectWhenAttach", 1, v0Var.L(), 1.0f);
        di5.a aVar = v0Var.B;
        if (aVar != null) {
            aVar.invoke();
        }
        ProcessUIResumedStateOwner.INSTANCE.removeLifecycleCallback(this);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
    }
}
