package com.tencent.mm.ui.chatting;

import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class pd implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a */
    public final /* synthetic */ ShowMessageFromWX.Req f189850a;

    /* renamed from: b */
    public final /* synthetic */ qd f189851b;

    public pd(qd qdVar, ShowMessageFromWX.Req req) {
        this.f189851b = qdVar;
        this.f189850a = req;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public void a(boolean z16, boolean z17) {
        qd qdVar = this.f189851b;
        if (z16) {
            Map map = qdVar.f190076i.f190102b;
            ShowMessageFromWX.Req req = this.f189850a;
            ((HashMap) map).put(req.transaction, req);
        }
        com.tencent.mm.pluginsdk.model.app.t4 t4Var = qdVar.f190075h;
        if (t4Var != null) {
            t4Var.a(z16, z17);
        }
    }
}
