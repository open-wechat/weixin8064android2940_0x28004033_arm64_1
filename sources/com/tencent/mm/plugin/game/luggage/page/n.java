package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f131506d;

    public n(u uVar) {
        this.f131506d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f131506d;
        if (x8.K0(uVar.E.f443453n.getString("game_hv_menu_appid"))) {
            uVar.G = new jv2.b(uVar.E, 0, uVar.getMenuHelp());
        } else {
            uVar.H = new kv2.f(uVar.E, uVar.getH5GameMenuHelp());
        }
    }
}
