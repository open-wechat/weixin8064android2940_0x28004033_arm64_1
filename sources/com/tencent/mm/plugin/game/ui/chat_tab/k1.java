package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class k1 implements com.tencent.mm.plugin.game.luggage.page.k {

    /* renamed from: a */
    public final /* synthetic */ GameWebTabUI f132844a;

    public k1(GameWebTabUI gameWebTabUI) {
        this.f132844a = gameWebTabUI;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public boolean a() {
        yv2.u uVar = this.f132844a.f132758n;
        if (uVar != null) {
            return uVar.getGameTabWidget().f132751h;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public int b() {
        yv2.u uVar = this.f132844a.f132758n;
        int height = uVar != null ? uVar.getHeight() : 0;
        int iE = zc1.z.e(height);
        m2.j("MicroMsg.GameWebTabUI", "tabHeight:%d, heightInH5:%d", Integer.valueOf(height), Integer.valueOf(iE));
        return iE;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public boolean c() {
        GameTabData2 gameTabData2 = this.f132844a.f132760p;
        return gameTabData2 != null && gameTabData2.f132712d.size() <= 1;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public void d(boolean z16) {
        yv2.u uVar = this.f132844a.f132758n;
        if (uVar != null) {
            uVar.getGameTabWidget().setPageChanging(z16);
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public String e() {
        GameTabData2 gameTabData2 = this.f132844a.f132760p;
        return gameTabData2 != null ? gameTabData2.e() : "";
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public boolean f() {
        return this.f132844a.getIntent().getBooleanExtra("game_has_entrance_info", false);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public void g(String str) {
        yv2.u uVar = this.f132844a.f132758n;
        if (uVar != null) {
            GameTabWidget2 gameTabWidget = uVar.getGameTabWidget();
            gameTabWidget.getClass();
            gameTabWidget.post(new s0(gameTabWidget, str));
        }
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.k
    public int h() {
        GameWebTabUI gameWebTabUI = this.f132844a;
        GameTabData2 gameTabData2 = gameWebTabUI.f132760p;
        if (gameTabData2 == null) {
            return 0;
        }
        if (gameTabData2.f132712d.containsKey("chat")) {
            return 2;
        }
        return aw2.n.a(gameWebTabUI.f132760p) ? 1 : 0;
    }
}
