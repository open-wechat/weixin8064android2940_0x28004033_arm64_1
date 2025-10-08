package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import com.tencent.mm.plugin.game.ui.chat_tab.j1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.nk;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f131481d;

    public h(i iVar) {
        this.f131481d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        i iVar = this.f131481d;
        j jVar = iVar.f131490c.f131503l2;
        if (jVar != null) {
            String str = iVar.f131488a;
            GameWebTabUI gameWebTabUI = ((j1) jVar).f132842a;
            if (str.equalsIgnoreCase(gameWebTabUI.f132759o)) {
                String str2 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__isGameIndexPreload__= %s; })()", Boolean.valueOf(pv2.e.b()));
                m2.j("MicroMsg.GameWebTabUI", "gamelog.setInjectJsPreloadDataCallback.tabKey:%s, jsStr_1:%s", str, str2);
                gameWebTabUI.f131087h.o(str2, null);
                com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, null, pv2.l.class, gameWebTabUI.f132764t);
            }
        }
        Object[] objArr = new Object[1];
        k kVar = iVar.f131490c.f131496e2;
        objArr[0] = Integer.valueOf(kVar != null ? kVar.b() : 0);
        String str3 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameTabHeight__= %d; })()", objArr);
        m2.j("MicroMsg.GameTabWebPage", "tabKey:%s, jsStr_1:%s", iVar.f131488a, str3);
        iVar.f131489b.o(str3, null);
        Object[] objArr2 = new Object[1];
        k kVar2 = iVar.f131490c.f131496e2;
        objArr2[0] = kVar2 != null ? kVar2.e() : "";
        String str4 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameTabInfo__= %s; })()", objArr2);
        m2.j("MicroMsg.GameTabWebPage", "tabKey:%s, jsStr_2:%s", iVar.f131488a, str4);
        iVar.f131489b.o(str4, null);
        Object[] objArr3 = new Object[1];
        k kVar3 = iVar.f131490c.f131496e2;
        objArr3[0] = Integer.valueOf(kVar3 != null ? kVar3.h() : 0);
        String str5 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__chatPageStyle__= %s; })()", objArr3);
        m2.j("MicroMsg.GameTabWebPage", "getChatPageStyle, jsStr_3:%s", str5);
        iVar.f131489b.o(str5, null);
        Object[] objArr4 = new Object[1];
        k kVar4 = iVar.f131490c.f131496e2;
        objArr4[0] = Boolean.valueOf(kVar4 != null ? kVar4.c() : false);
        String str6 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__forceHideTab__= %s; })()", objArr4);
        m2.j("MicroMsg.GameTabWebPage", "isForceHideTab: jsStr_4:%s", str6);
        iVar.f131489b.o(str6, null);
        Object[] objArr5 = new Object[1];
        k kVar5 = iVar.f131490c.f131496e2;
        objArr5[0] = Boolean.valueOf(kVar5 != null ? kVar5.f() : false);
        String str7 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__hasEntranceInfo__= %s; })()", objArr5);
        m2.j("MicroMsg.GameTabWebPage", "hasEntranceInfo : jsStr_5:%s", str7);
        iVar.f131489b.o(str7, null);
        String str8 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__report_session_id__=\"%s\"; })()", com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"));
        m2.j("MicroMsg.GameTabWebPage", "getSessionId, jsStr_6:%s", str8);
        iVar.f131489b.o(str8, null);
        String str9 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameStatusBarHeight__= %d; })()", Integer.valueOf(nk.h(iVar.f131490c.f443406d)));
        m2.j("MicroMsg.GameTabWebPage", "gameStatusBarHeight, jsStr_6:%s", str9);
        iVar.f131489b.o(str9, null);
        String str10 = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__gameNavigationBarHeight__= %d; })()", Integer.valueOf(nk.c(iVar.f131490c.f443406d)));
        m2.j("MicroMsg.GameTabWebPage", "gameNavigationBarHeight, jsStr_6:%s", str10);
        iVar.f131489b.o(str10, null);
        String strQ = iVar.f131490c.Q();
        if (!x8.K0(strQ)) {
            String str11 = String.format("javascript:(function(){ window.__wxWebEnv= { getEnv: function(){ return %s; } }; })()", JSONObject.quote(strQ));
            m2.j("MicroMsg.GameTabWebPage", "_wxWebEnv, :%s", JSONObject.quote(strQ));
            iVar.f131489b.o(str11, null);
        }
        iVar.f131490c.X(iVar.f131488a, 2);
    }
}
