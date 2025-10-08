package com.tencent.mm.plugin.websearch;

import android.text.TextUtils;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.e3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.qx6;

/* loaded from: classes9.dex */
public final class s implements com.tencent.mm.modelbase.u0 {
    public String a(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            String strOptString = new JSONObject(str).optString("action");
            return strOptString == null ? "" : strOptString;
        } catch (Exception unused) {
            return "";
        }
    }

    public void b(String content, String tag) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(tag, "tag");
        ((z0) ((d0) ((t0) bv4.n0.c(t0.class)).Ca()).f171501o).b(0, tag, content, r.f171590a);
    }

    public void c(int i16, String sessionId, int i17, int i18, String cgiAction) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(cgiAction, "cgiAction");
        ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
        chatImageWebSearchActionStruct.f52908e = i16;
        chatImageWebSearchActionStruct.f52910g = i17;
        chatImageWebSearchActionStruct.q("");
        chatImageWebSearchActionStruct.p("");
        chatImageWebSearchActionStruct.f52913j = 0;
        chatImageWebSearchActionStruct.t(sessionId);
        chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
        chatImageWebSearchActionStruct.f52917n = i18;
        chatImageWebSearchActionStruct.f52918o = chatImageWebSearchActionStruct.b("CgiAction", cgiAction, true);
        chatImageWebSearchActionStruct.k();
        e3.m(chatImageWebSearchActionStruct);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws JSONException {
        String strA;
        String str2;
        if (n1Var instanceof mh4.r1) {
            mh4.r1 r1Var = (mh4.r1) n1Var;
            if (TextUtils.isEmpty(r1Var.f305280n.C)) {
                strA = r1Var.f305280n.f305218y;
                str2 = "requestId";
            } else {
                strA = r1Var.f305280n.C;
                str2 = "content";
            }
            kotlin.jvm.internal.o.f(strA, str2);
            if (!TextUtils.isEmpty(r1Var.f305280n.C)) {
                strA = ((z0) ((d0) ((t0) bv4.n0.c(t0.class)).Ca()).f171501o).a(r1Var.f305280n.C);
                kotlin.jvm.internal.o.f(strA, "getContentKey(...)");
            }
            qx6 qx6Var = r1Var.f305281o;
            mh4.l1 l1Var = r1Var.f305280n;
            if (qx6Var == null || l1Var == null) {
                return;
            }
            String str3 = l1Var.E;
            if (!(str3 == null || str3.length() == 0)) {
                String imageSearchSessionId = l1Var.E;
                kotlin.jvm.internal.o.f(imageSearchSessionId, "imageSearchSessionId");
                c(7, imageSearchSessionId, l1Var.f305199f, i17, a(l1Var.C));
            }
            if (i16 != 0 || i17 != 0) {
                m2.j("MicroMsg.WebSearch.FTSChatSearchLogic", "net scene fail requestId:" + r1Var.f305280n.f305218y + " reqKey:" + r1Var.f305280n.B, null);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ret", -1);
                } catch (Exception unused) {
                }
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                b(string, strA);
                return;
            }
            StringBuilder sb6 = new StringBuilder("net scene success requestId:");
            sb6.append(r1Var.f305280n.f305218y);
            sb6.append(" reqKey:");
            sb6.append(r1Var.f305280n.B);
            sb6.append(" jsonStr:");
            String str4 = qx6Var.f408575d;
            sb6.append(str4 != null ? Integer.valueOf(str4.length()) : null);
            m2.j("MicroMsg.WebSearch.FTSChatSearchLogic", sb6.toString(), null);
            String json_str = qx6Var.f408575d;
            kotlin.jvm.internal.o.f(json_str, "json_str");
            b(json_str, strA);
        }
    }
}
