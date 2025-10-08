package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateAppBrandNotifyMessageEvent;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import dl.oz;
import java.util.LinkedList;
import wq4.g27;
import wq4.qq5;

/* loaded from: classes7.dex */
public class q implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f84721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f84722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f84723f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84724g;

    public q(AppBrandAuthorizeUI appBrandAuthorizeUI, CheckBoxPreference checkBoxPreference, LinkedList linkedList, String str) {
        this.f84724g = appBrandAuthorizeUI;
        this.f84721d = checkBoxPreference;
        this.f84722e = linkedList;
        this.f84723f = str;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84724g;
        if (i16 != 0 || i17 != 0) {
            AppBrandAuthorizeUI.O6(appBrandAuthorizeUI);
            tw4.u7.makeText(appBrandAuthorizeUI, appBrandAuthorizeUI.getString(R.string.f46471wu), 1).show();
            this.f84721d.W(!r6.V());
            return 0;
        }
        if (((qq5) oVar.f66621b.f66604a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAuthorizeUI", "setReceiveOff failed, response is null!", null);
        }
        int i18 = 0;
        while (true) {
            LinkedList linkedList = this.f84722e;
            if (i18 >= linkedList.size()) {
                AppBrandAuthorizeUI.O6(appBrandAuthorizeUI);
                return 0;
            }
            g27 g27Var = (g27) linkedList.get(i18);
            if (g27Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandAuthorizeUI", "scene end, item is null", null);
            } else {
                UpdateAppBrandNotifyMessageEvent updateAppBrandNotifyMessageEvent = new UpdateAppBrandNotifyMessageEvent();
                String str2 = this.f84723f;
                oz ozVar = updateAppBrandNotifyMessageEvent.f52251g;
                ozVar.f213797a = str2;
                ozVar.f213798b = g27Var.f399581e == 0;
                updateAppBrandNotifyMessageEvent.e();
            }
            i18++;
        }
    }
}
