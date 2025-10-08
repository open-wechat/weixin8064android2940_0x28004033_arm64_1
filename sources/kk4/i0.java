package kk4;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tw4.g4;
import wq4.y94;

/* loaded from: classes6.dex */
public class i0 implements lk4.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291056a;

    public i0(GameWebViewUI gameWebViewUI) {
        this.f291056a = gameWebViewUI;
    }

    @Override // lk4.e
    public void onCreateMMMenu(g4 g4Var) {
        g4 g4VarA;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(480L, 0L, 1L, false);
        int i16 = GameWebViewUI.I3;
        GameWebViewUI gameWebViewUI = this.f291056a;
        gameWebViewUI.getClass();
        try {
            List<y94> list = lk4.a.f298583a;
            new Bundle().putString("game_hv_menu_appid", gameWebViewUI.f174727v3);
            Map map = gameWebViewUI.f174726u3;
            ((HashMap) map).clear();
            for (y94 y94Var : list) {
                ((HashMap) map).put(Integer.valueOf(y94Var.f415011d), y94Var);
            }
            g4VarA = lk4.i.a(gameWebViewUI, list);
        } catch (Exception e16) {
            m2.e("MicroMsg.Wepkg.GameWebViewUI", "get cache hv game menu fail! exception:%s", e16.getMessage());
            g4VarA = null;
        }
        if (g4VarA != null) {
            ((ArrayList) g4Var.f367632d).addAll(g4VarA.f367632d);
        }
    }
}
