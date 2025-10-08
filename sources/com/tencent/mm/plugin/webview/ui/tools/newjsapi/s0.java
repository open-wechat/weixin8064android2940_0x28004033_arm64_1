package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/s0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class s0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).getClass();
        boolean z16 = com.tencent.mm.wallet_core.ui.r1.v() == 1;
        boolean z17 = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).da() == 1;
        u0 u0Var = u0.f176416d;
        StringBuilder sb6 = new StringBuilder("start IPCAsyncInvokeTask, readModeEnable: ");
        sb6.append(z16);
        sb6.append(" , isRisk\uff1a ");
        boolean z18 = !z17;
        sb6.append(z18);
        af0.c.b("MicroMsg.JsApiGetAccessibilitySecureRiskInfo", sb6.toString(), new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_readmode_enable", z16);
        bundle.putBoolean("is_risk", z18);
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
