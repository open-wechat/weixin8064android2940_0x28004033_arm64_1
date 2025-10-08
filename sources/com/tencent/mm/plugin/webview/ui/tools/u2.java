package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u2 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthWechatUI f176739d;

    /* renamed from: e */
    public final /* synthetic */ String f176740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(int i16, int i17, SDKOAuthWechatUI sDKOAuthWechatUI, String str) {
        super(i16, i17);
        this.f176739d = sDKOAuthWechatUI;
        this.f176740e = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$addJumpLink$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        int i16 = SDKOAuthWechatUI.f173684o;
        SDKOAuthWechatUI sDKOAuthWechatUI = this.f176739d;
        sDKOAuthWechatUI.getClass();
        String str = this.f176740e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDKOAuthWechatUI", "jumpToWebView url is null", null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", str);
            intent.putExtra("showShare", false);
            oq4.l.j(sDKOAuthWechatUI, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthWechatUI$addJumpLink$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
