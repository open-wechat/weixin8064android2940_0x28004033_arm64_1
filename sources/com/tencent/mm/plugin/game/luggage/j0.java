package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public class j0 implements com.tencent.mm.plugin.game.luggage.page.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131163a;

    public j0(LuggageGameWebViewUI luggageGameWebViewUI) {
        this.f131163a = luggageGameWebViewUI;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public boolean a() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131163a.f131087h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return true;
        }
        return kVar.a();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public void b() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131163a.f131087h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return;
        }
        kVar.d(false);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public void c() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131163a.f131087h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return;
        }
        kVar.d(true);
    }
}
