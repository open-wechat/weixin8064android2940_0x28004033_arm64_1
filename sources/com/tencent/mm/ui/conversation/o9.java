package com.tencent.mm.ui.conversation;

import android.net.Uri;
import android.util.Base64;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment f195064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment) {
        super(0);
        this.f195064d = openImKefuChattingUIFragment;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        wq4.k4 k4Var;
        wq4.k4 k4Var2;
        String str;
        int i16 = OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment.U;
        StringBuilder sb6 = new StringBuilder("parseStartConversationRequest: ");
        OpenImKefuServiceConversationUI.OpenImKefuChattingUIFragment openImKefuChattingUIFragment = this.f195064d;
        sb6.append((OpenIMKefuStartConversationRequest) ((oh5.n) openImKefuChattingUIFragment.R).getValue());
        String string = sb6.toString();
        String str2 = openImKefuChattingUIFragment.M;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        oh5.g gVar = openImKefuChattingUIFragment.R;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = (OpenIMKefuStartConversationRequest) ((oh5.n) gVar).getValue();
        if ((openIMKefuStartConversationRequest == null || (k4Var2 = openIMKefuStartConversationRequest.f68090i) == null || (str = k4Var2.f402867d) == null || !(wk5.n0.K(str) ^ true)) ? false : true) {
            OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest2 = (OpenIMKefuStartConversationRequest) ((oh5.n) gVar).getValue();
            Uri uri = Uri.parse((openIMKefuStartConversationRequest2 == null || (k4Var = openIMKefuStartConversationRequest2.f68090i) == null) ? null : k4Var.f402867d);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "Uri.parse " + uri, null);
            String queryParameter = uri.getQueryParameter("carryword");
            com.tencent.mm.sdk.platformtools.m2.j(str2, "carryWord = " + queryParameter, null);
            if (queryParameter == null || queryParameter.length() == 0) {
                String queryParameter2 = uri.getQueryParameter("_kf_custom");
                com.tencent.mm.sdk.platformtools.m2.j(str2, "kf_custom = " + queryParameter2, null);
                if (queryParameter2 != null) {
                    try {
                        queryParameter = new JSONObject(queryParameter2).getString("carryword");
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e(str2, "parse _kf_custom failed: " + e16, null);
                    }
                } else {
                    queryParameter = null;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str2, "carryWord from js = " + queryParameter, null);
            }
            if (!(queryParameter == null || queryParameter.length() == 0)) {
                try {
                    byte[] bArrDecode = Base64.decode(queryParameter, 0);
                    kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                    String str3 = new String(bArrDecode, wk5.c.f393260a);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "carryWord decoded = ".concat(str3), null);
                    boolean z16 = str3.length() > 0;
                    nx4.c cVar = openImKefuChattingUIFragment.f186525f;
                    if (z16) {
                        ChatFooter chatFooter = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
                        String lastText = chatFooter != null ? chatFooter.getLastText() : null;
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "[" + openImKefuChattingUIFragment.hashCode() + "] lastTextInFooter: " + lastText, null);
                        boolean z17 = lastText == null || lastText.length() == 0;
                        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
                        if (z17) {
                            ChatFooter chatFooter2 = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) iVar.a(hx4.k0.class))).f187816e;
                            if (chatFooter2 != null) {
                                chatFooter2.setLastText(str3);
                            }
                        } else {
                            ChatFooter chatFooter3 = ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) iVar.a(hx4.k0.class))).f187816e;
                            if (chatFooter3 != null) {
                                chatFooter3.setLastText(lastText + ' ' + str3);
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "put carryWord to footer lastText", null);
                    }
                    ((com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).z0(1);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n(str2, e17, "", new Object[0]);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
