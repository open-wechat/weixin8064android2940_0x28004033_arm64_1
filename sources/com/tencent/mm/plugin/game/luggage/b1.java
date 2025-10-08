package com.tencent.mm.plugin.game.luggage;

/* loaded from: classes6.dex */
public class b1 implements com.tencent.mm.plugin.game.luggage.page.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMLuggageGameWebViewUI f131132a;

    public b1(MMLuggageGameWebViewUI mMLuggageGameWebViewUI) {
        this.f131132a = mMLuggageGameWebViewUI;
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public boolean a() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131132a.f131097h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return true;
        }
        return kVar.a();
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public void b() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131132a.f131097h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return;
        }
        kVar.d(false);
    }

    @Override // com.tencent.mm.plugin.game.luggage.page.e
    public void c() {
        com.tencent.mm.plugin.game.luggage.page.k kVar;
        com.tencent.mm.plugin.game.luggage.page.l lVar = this.f131132a.f131097h;
        if (lVar == null || (kVar = lVar.f131496e2) == null) {
            return;
        }
        kVar.d(true);
    }
}
