package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import dl.oz;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g27;
import wq4.ij3;

/* loaded from: classes7.dex */
public class r implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84743d;

    public r(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84743d = appBrandAuthorizeUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        AppBrandAuthorizeUI appBrandAuthorizeUI;
        if (i16 == 0 && i17 == 0) {
            LinkedList linkedList = ((ij3) oVar.f66621b.f66604a).f401639e;
            if (linkedList == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "wxa_msg_config_list not exist", null);
                return 0;
            }
            Iterator it = linkedList.iterator();
            g27 g27Var = null;
            while (true) {
                boolean zHasNext = it.hasNext();
                appBrandAuthorizeUI = this.f84743d;
                if (!zHasNext) {
                    break;
                }
                g27 g27Var2 = (g27) it.next();
                if (g27Var2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandAuthorizeUI", "scene end, item is null", null);
                } else {
                    if (appBrandAuthorizeUI.f84081g.equals(g27Var2.f399580d)) {
                        g27Var = g27Var2;
                    }
                    UpdateAppBrandNotifyMessageEvent updateAppBrandNotifyMessageEvent = new UpdateAppBrandNotifyMessageEvent();
                    String str2 = g27Var2.f399580d;
                    oz ozVar = updateAppBrandNotifyMessageEvent.f52251g;
                    ozVar.f213797a = str2;
                    ozVar.f213798b = g27Var2.f399581e == 0;
                    updateAppBrandNotifyMessageEvent.e();
                }
            }
            if (g27Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "currentConfigItem not found, appId: %s", appBrandAuthorizeUI.f84081g);
                return 0;
            }
            appBrandAuthorizeUI.U = true;
            appBrandAuthorizeUI.T = g27Var.f399581e == 0;
            AppBrandAuthorizeUI.M6(appBrandAuthorizeUI, appBrandAuthorizeUI.f84079e, appBrandAuthorizeUI.N, appBrandAuthorizeUI.f84080f);
        }
        return 0;
    }
}
