package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import wq4.af0;

/* loaded from: classes10.dex */
public final class gc implements com.tencent.mm.pluginsdk.ui.chat.i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176079a;

    public gc(gj4.j jVar) {
        this.f176079a = jVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        String strEncodeToString;
        if (iEmojiInfo != null) {
            String md52 = iEmojiInfo.getMd5();
            iEmojiInfo.H0();
            Context context = this.f176079a.f247396a;
            WebViewUI webViewUI = context instanceof WebViewUI ? (WebViewUI) context : null;
            if (webViewUI != null) {
                af0 af0Var = new af0();
                af0Var.f394713d = iEmojiInfo.getMd5();
                af0Var.f394714e = iEmojiInfo.k0();
                af0Var.f394715f = iEmojiInfo.M();
                af0Var.f394716g = iEmojiInfo.j1();
                af0Var.f394717h = iEmojiInfo.O1();
                af0Var.f394718i = iEmojiInfo.getAesKey();
                af0Var.f394719m = iEmojiInfo.getGroupId();
                af0Var.f394720n = iEmojiInfo.d0();
                af0Var.f394721o = iEmojiInfo.n1();
                af0Var.f394722p = iEmojiInfo.Q();
                af0Var.f394723q = iEmojiInfo.p0();
                af0Var.f394724r = iEmojiInfo.j0();
                af0Var.f394725s = iEmojiInfo.I1();
                try {
                    strEncodeToString = Base64.encodeToString(af0Var.toByteArray(), 2);
                    kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShowSmileyPanel", e16, "failed to encode emojiInfo.", new Object[0]);
                    strEncodeToString = "";
                }
                ((com.tencent.mm.feature.emoji.r3) ((com.tencent.mm.feature.emoji.api.o6) bv4.n0.c(com.tencent.mm.feature.emoji.api.o6.class))).Ma(iEmojiInfo, false, new fc(webViewUI, md52, strEncodeToString));
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        wj.e eVarA = mc.a(this.f176079a);
        if (eVarA != null) {
            pq.g gVar = (pq.g) eVarA;
            di5.a aVar = gVar.f329751f;
            if (aVar != null) {
                aVar.invoke();
            }
            ah0.v.V(new pq.c(gVar));
        }
    }
}
