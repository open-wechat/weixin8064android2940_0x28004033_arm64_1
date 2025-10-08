package cq2;

import com.tencent.mm.autogen.events.CloseFingerPrintEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g3;

/* loaded from: classes10.dex */
public class b extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public CloseFingerPrintEvent f205269d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f205270e;

    public b() {
        super(0);
        this.f205270e = false;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CloseFingerPrintEvent closeFingerPrintEvent = (CloseFingerPrintEvent) iEvent;
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.CloseFingerPrintEventListener", "CloseFingerPrintEvent account is not ready", null);
            return false;
        }
        this.f205270e = false;
        if (!(closeFingerPrintEvent instanceof CloseFingerPrintEvent)) {
            return false;
        }
        this.f205269d = closeFingerPrintEvent;
        m2.j("MicroMsg.CloseFingerPrintEventListener", "handle CloseFingerPrintEvent", null);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(385, this);
        eq2.d dVar = new eq2.d(closeFingerPrintEvent.f51413g.f212782a);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(dVar);
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof eq2.d) {
            g3 g3Var = new g3();
            m2.j("MicroMsg.CloseFingerPrintEventListener", "NetSceneTenpayCloseTouchPay doscene return errcode " + i17 + " errmsg" + str, null);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.CloseFingerPrintEventListener", "NetSceneTenpayCloseTouchPay doscene is success", null);
                g3Var.f212901a = 0;
            } else {
                m2.j("MicroMsg.CloseFingerPrintEventListener", "NetSceneTenpayCloseTouchPay doscene is fail", null);
                g3Var.f212901a = i17;
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.s(385, this);
            CloseFingerPrintEvent closeFingerPrintEvent = this.f205269d;
            closeFingerPrintEvent.f51414h = g3Var;
            this.f205270e = true;
            Runnable runnable = closeFingerPrintEvent.f181874d;
            if (runnable != null) {
                runnable.run();
            }
            if (this.f205270e) {
                this.f205269d = null;
            }
        }
    }
}
