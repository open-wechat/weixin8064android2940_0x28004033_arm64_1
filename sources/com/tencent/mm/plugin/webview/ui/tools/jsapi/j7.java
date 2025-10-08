package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import wq4.a13;

/* loaded from: classes.dex */
public class j7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175095e;

    public j7(y0 y0Var, gj4.y2 y2Var) {
        this.f175095e = y0Var;
        this.f175094d = y2Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        gj4.y2 y2Var = this.f175094d;
        y0 y0Var = this.f175095e;
        if (i16 == 0 && i17 == 0) {
            HashMap map = new HashMap();
            map.put("ticket", ((a13) ((com.tencent.mm.plugin.webview.model.y0) n1Var).f173140e.f66621b.f66604a).f394359d);
            y0Var.j5(y2Var, "get_wechat_verify_ticket:ok ticket", map);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doGetWechatVerifyTicket, errType = " + i16 + ", errCode = " + i17, null);
            y0Var.j5(y2Var, "get_wechat_verify_ticket:fail ticket", null);
        }
        rg0.j1.d().s(1097, this);
    }
}
