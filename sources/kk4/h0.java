package kk4;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.webview.model.o5;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.i2;
import gj4.x2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.y94;

/* loaded from: classes6.dex */
public class h0 implements lk4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291053a;

    public h0(GameWebViewUI gameWebViewUI) {
        this.f291053a = gameWebViewUI;
    }

    @Override // lk4.f
    public void a(MenuItem menuItem) {
        lk4.h hVar;
        GameWebViewUI gameWebViewUI = this.f291053a;
        y94 y94Var = (y94) ((HashMap) gameWebViewUI.f174726u3).get(Integer.valueOf(menuItem.getItemId()));
        if (y94Var == null) {
        }
        int i16 = y94Var.f415014g;
        Iterator it = lk4.h.f298586f.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                hVar = lk4.h.HVGAME_MENU_ACTION_DEFAULT;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((Integer) entry.getValue()).intValue() == i16) {
                hVar = (lk4.h) entry.getKey();
                break;
            }
        }
        switch (hVar.ordinal()) {
            case 1:
                Intent intent = new Intent();
                intent.putExtra("rawUrl", y94Var.f415015h);
                oq4.l.j(gameWebViewUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
                break;
            case 2:
                o5.a(gameWebViewUI.t7(), 32, 1);
                if (!gameWebViewUI.G8()) {
                    gameWebViewUI.finish();
                    break;
                }
                break;
            case 3:
                o5.a(gameWebViewUI.t7(), 1, 1, gameWebViewUI.getIntent().getStringExtra("KPublisherId"), gameWebViewUI.getIntent().getStringExtra("KAppId"), gameWebViewUI.getIntent().getStringExtra("srcUsername"));
                gameWebViewUI.t8(0);
                break;
            case 4:
                o5.a(gameWebViewUI.t7(), 3, 1);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(157L, 6L, 1L, false);
                gameWebViewUI.f173764h2.r();
                break;
            case 5:
                o5.a(gameWebViewUI.t7(), 10, 1);
                MMWebView mMWebView = gameWebViewUI.f173760g;
                if (mMWebView != null) {
                    mMWebView.reload();
                    break;
                }
                break;
            case 6:
                o5.a(gameWebViewUI.t7(), 31, 1);
                gameWebViewUI.f173764h2.j();
                break;
            case 7:
                o5.a(gameWebViewUI.t7(), 11, 1);
                gameWebViewUI.f173764h2.o(null);
                break;
            case 8:
                gj4.m mVar = gameWebViewUI.f173806x0;
                if (mVar != null) {
                    int i17 = y94Var.f415011d;
                    if (!mVar.f247431i) {
                        m2.e("MicroMsg.JsApiHandler", "not ready", null);
                        break;
                    } else {
                        m2.j("MicroMsg.JsApiHandler", "onCustomGameMenuClicked", null);
                        HashMap map = new HashMap();
                        map.put("itemId", Integer.valueOf(i17));
                        x3.h(new i2(mVar, x2.c("onCustomGameMenuClicked", map, mVar.f247439q, mVar.f247440r)));
                        break;
                    }
                }
                break;
        }
    }
}
