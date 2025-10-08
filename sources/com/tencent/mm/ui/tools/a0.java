package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a0 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ AddFavoriteUI f197017a;

    public a0(AddFavoriteUI addFavoriteUI) {
        this.f197017a = addFavoriteUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        boolean z16;
        int i16 = AddFavoriteUI.f196753q;
        AddFavoriteUI addFavoriteUI = this.f197017a;
        addFavoriteUI.O6();
        Intent intent = addFavoriteUI.getIntent();
        addFavoriteUI.f196755f = intent;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddFavoriteUI", "intent is null", null);
        } else {
            String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "android.intent.extra.TEXT");
            if (strL != null && strL.length() != 0) {
                WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXTextObject(strL));
                wXMediaMessage.description = strL;
                SendMessageToWX.Req req = new SendMessageToWX.Req();
                req.transaction = null;
                req.message = wXMediaMessage;
                int type = wXMediaMessage.getType();
                Bundle bundle = new Bundle();
                req.toBundle(bundle);
                bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
                bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
                bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
                z16 = true;
                if (!nt0.n8.h() || rg0.m.s()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AddFavoriteUI", "not logged in, jump to simple login", null);
                    MMWizardActivity.P6(addFavoriteUI, new Intent(addFavoriteUI, (Class<?>) SimpleLoginUI.class), addFavoriteUI.getIntent().addFlags(67108864));
                    addFavoriteUI.finish();
                } else {
                    DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                    String str = com.tencent.mm.vfs.w6.r(addFavoriteUI.f196757h) + "." + com.tencent.mm.vfs.w6.o(addFavoriteUI.f196757h);
                    if (type == 1) {
                        com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, strL, 13);
                    } else {
                        com.tencent.mm.pluginsdk.model.x1.i(doFavoriteEvent, 13, addFavoriteUI.f196757h, str, "", false);
                    }
                    dl.d4 d4Var = doFavoriteEvent.f51437g;
                    d4Var.f212565i = addFavoriteUI;
                    d4Var.f212571o = new s(addFavoriteUI);
                    d4Var.f212572p = new t(addFavoriteUI);
                    addFavoriteUI.f196756g = doFavoriteEvent;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strL);
                    com.tencent.mm.modelsimple.b0 b0Var = new com.tencent.mm.modelsimple.b0(5, arrayList, addFavoriteUI.getCallerPackage());
                    nt0.n8.e().a(837, addFavoriteUI);
                    rg0.j1.d().g(b0Var);
                    addFavoriteUI.Q6();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "dealWithText: %b", Boolean.valueOf(z16));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "text is null", null);
        }
        z16 = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddFavoriteUI", "dealWithText: %b", Boolean.valueOf(z16));
    }
}
