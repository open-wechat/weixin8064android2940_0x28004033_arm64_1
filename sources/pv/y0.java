package pv;

import com.tencent.pigeon.biz.NotifyMsgCallbackApi;

/* loaded from: classes12.dex */
public final class y0 implements com.tencent.mm.storage.f1 {

    /* renamed from: a */
    public final /* synthetic */ z0 f331031a;

    public y0(z0 z0Var) {
        this.f331031a = z0Var;
    }

    @Override // com.tencent.mm.storage.f1
    public final void a(Object obj, com.tencent.mm.storage.d1 d1Var) {
        com.tencent.mm.storage.y0 info;
        z0 z0Var;
        NotifyMsgCallbackApi notifyMsgCallbackApi;
        if (d1Var == null || d1Var.f183308a != com.tencent.mm.storage.e1.INSERT || (info = d1Var.f183309b) == null || (notifyMsgCallbackApi = (z0Var = this.f331031a).f331040e) == null) {
            return;
        }
        kotlin.jvm.internal.o.f(info, "info");
        notifyMsgCallbackApi.onNewMsg(z0Var.a(info), x0.f331024d);
    }
}
