package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.os.Bundle;
import b45.u5;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import p53.s1;
import yt.y2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/p;", "Lcom/tencent/mm/ipcinvoker/i;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class p implements com.tencent.mm.ipcinvoker.i<Bundle, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null && rVar != null) {
            rVar.a(new IPCVoid());
        }
        String userName = bundle != null ? bundle.getString("be_send_card_name", "") : null;
        String target = bundle != null ? bundle.getString("received_card_name", "") : null;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("Is_Chatroom", false)) : null;
        String customText = bundle != null ? bundle.getString("custom_send_text", "") : null;
        m2.j("MicroMsg.JsApiHandleBrandPersonalCenterAction", "SendBizCardToChatting " + userName + ", " + target + ", " + boolValueOf + ", " + customText, null);
        ((av.m) ((y2) bv4.n0.c(y2.class))).getClass();
        boolean zBooleanValue = boolValueOf.booleanValue();
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(customText, "customText");
        if (av.k.f9439b == null) {
            m2.s("BizProfileDraftDataUtil", "bizNameCard null", null);
        }
        ((u5) s1.a()).ga(userName, target, zBooleanValue, av.k.f9439b);
        ((u5) s1.a()).ma(customText, target);
    }
}
