package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.tencent.mm.autogen.events.RefreshLuckyMoneyEnvelopeListEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/g0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class g0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            boolean z16 = bundle.getBoolean("shouldShowRedDot");
            boolean z17 = bundle.getBoolean("isNeedRefresh");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetRedPacketDone", "get red packet: " + z16 + ", " + z17, null);
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Hb(z16, z17);
            RefreshLuckyMoneyEnvelopeListEvent refreshLuckyMoneyEnvelopeListEvent = new RefreshLuckyMoneyEnvelopeListEvent();
            refreshLuckyMoneyEnvelopeListEvent.f52018g.getClass();
            refreshLuckyMoneyEnvelopeListEvent.e();
        }
        return IPCVoid.f64407d;
    }
}
