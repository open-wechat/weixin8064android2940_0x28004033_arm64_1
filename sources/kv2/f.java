package kv2;

import com.tencent.mm.plugin.game.luggage.page.x0;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a */
    public final x0 f294263a;

    /* renamed from: b */
    public final c f294264b;

    /* renamed from: c */
    public lk4.l f294265c;

    public f(x0 x0Var, c cVar) {
        this.f294263a = x0Var;
        this.f294264b = cVar;
        lk4.l lVar = new lk4.l(x0Var.f443406d);
        this.f294265c = lVar;
        lVar.f298593f = new d(this);
        e eVar = new e(this);
        GameMenuView gameMenuView = lVar.f298595h;
        if (gameMenuView != null) {
            gameMenuView.setGameMenuItemSelectedListener(eVar);
        }
        this.f294265c.c();
    }
}
