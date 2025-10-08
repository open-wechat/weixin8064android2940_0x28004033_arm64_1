package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ln2;

/* loaded from: classes3.dex */
public final class o9 {
    public o9(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(View view, nx4.c cVar, com.tencent.mm.storage.i8 msg) throws JSONException {
        kotlinx.coroutines.x0 x0VarB;
        com.tencent.mm.ui.chatting.adapter.q qVar;
        kotlin.jvm.internal.o.g(msg, "msg");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "onItemClick content is null", null);
        } else {
            ln2 ln2Var = ((pp2.m) qVarU.x(pp2.m.class)).f329506b;
            String string = ln2Var.getString(0);
            if (string == null || string.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgFinderShopWindowNew", "onItemClick, finderUsername is empty", null);
                return true;
            }
            Object tag = view != null ? view.getTag() : null;
            gt gtVar = tag instanceof gt ? (gt) tag : null;
            if (gtVar == null || (qVar = gtVar.f191146d) == null || (x0VarB = qVar.getViewHolderScope()) == null) {
                x0VarB = kotlinx.coroutines.y0.b();
            }
            kotlinx.coroutines.l.d(x0VarB, null, null, new n9(cVar, msg, null), 3, null);
            v52.z2 z2Var = v52.z2.f378770a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finderusername", ln2Var.getString(0));
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            z2Var.a("click_shopwindow_shard_card", string2);
        }
        com.tencent.mm.ui.chatting.component.g0.f187392r.a(cVar, view, msg);
        return true;
    }
}
