package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.brandService.GetBizResponse;
import java.util.Map;

/* loaded from: classes.dex */
public final class w3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176466e;

    public w3(gj4.j jVar, gj4.y2 y2Var) {
        this.f176465d = jVar;
        this.f176466e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        GetBizResponse getBizResponse = (GetBizResponse) obj;
        boolean z16 = getBizResponse.f60699d;
        gj4.j jVar = this.f176465d;
        gj4.y2 y2Var = this.f176466e;
        if (z16) {
            Map mapK = ph5.c1.k(new oh5.l("biz", getBizResponse.f60700e), new oh5.l("interactiveIdentityType", Integer.valueOf(getBizResponse.f60701f)));
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", mapK);
            return;
        }
        Map mapK2 = ph5.c1.k(new oh5.l("err_desc", getBizResponse.f60702g));
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", mapK2);
    }
}
