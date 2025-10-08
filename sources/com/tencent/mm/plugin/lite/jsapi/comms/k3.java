package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class k3 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ l3 f135099a;

    public k3(l3 l3Var) {
        this.f135099a = l3Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        l3 l3Var = this.f135099a;
        com.tencent.mm.ui.widget.dialog.c4 c4Var = l3Var.f135106g;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        if (fVar == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiOpenWeRun", "invoke() called errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            l3Var.f134947f.b();
            return fVar;
        }
        l3Var.f134947f.a("fail");
        return fVar;
    }
}
