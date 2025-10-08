package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONObject;
import vj.y9;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/l1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class l1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        Context contextC = c();
        long j16 = this.f134946e.f335423a;
        k1 k1Var = new k1(this);
        HashMap map = s03.m.f351351a;
        com.tencent.mm.plugin.lite.ui.e eVar = (com.tencent.mm.plugin.lite.ui.e) map.get(Long.valueOf(j16));
        if (eVar != null && eVar.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppEmoticonUtil", "repeat invoke, skip ...", null);
            return;
        }
        if (!(contextC instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppEmoticonUtil", "illegal context, fail", null);
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(contextC);
        boolean zOptBoolean = jSONObject.optBoolean("showEmoji");
        boolean zOptBoolean2 = jSONObject.optBoolean("showCustom");
        boolean zOptBoolean3 = jSONObject.optBoolean("showStore");
        boolean zOptBoolean4 = jSONObject.optBoolean("showCamera");
        boolean zOptBoolean5 = jSONObject.optBoolean("showSearch");
        boolean zOptBoolean6 = jSONObject.optBoolean("showGame");
        chatFooterPanelAa.setShowSmiley(zOptBoolean);
        chatFooterPanelAa.p(zOptBoolean2, true);
        chatFooterPanelAa.setShowStore(zOptBoolean3);
        chatFooterPanelAa.o(zOptBoolean4, true);
        chatFooterPanelAa.setShowSearch(zOptBoolean5);
        chatFooterPanelAa.setShowGame(zOptBoolean6);
        com.tencent.mm.plugin.lite.ui.e[] eVarArr = {new com.tencent.mm.plugin.lite.ui.e(contextC)};
        map.put(Long.valueOf(j16), eVarArr[0]);
        View viewInflate = ((Activity) contextC).getLayoutInflater().inflate(R.layout.di_, (ViewGroup) null);
        eVarArr[0].setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        eVarArr[0].f135740f = new s03.g(eVarArr);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.qfw);
        boolean[] zArr = {false};
        int i16 = ChatFooterPanel.f179466e;
        s03.h hVar = new s03.h(zArr, k1Var, eVarArr);
        s03.i iVar = new s03.i(eVarArr, zArr);
        chatFooterPanelAa.setEntranceScene(0);
        chatFooterPanelAa.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, y9.a(viewGroup.getContext()));
        layoutParams.gravity = 80;
        viewGroup.removeAllViews();
        viewGroup.addView(chatFooterPanelAa, layoutParams);
        s03.f fVar = new s03.f(iVar);
        fVar.f383329a = hVar;
        chatFooterPanelAa.setCallback(fVar);
        eVarArr[0].setOnDismissListener(new s03.j(zArr, eVarArr, j16));
        eVarArr[0].show();
    }
}
