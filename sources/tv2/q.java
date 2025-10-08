package tv2;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.vfs.w6;
import rv2.x3;
import tw4.t4;
import vt2.v1;

/* loaded from: classes13.dex */
public class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yt2.l f367268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367269e;

    public q(GameVideoPreviewUI gameVideoPreviewUI, yt2.l lVar) {
        this.f367269e = gameVideoPreviewUI;
        this.f367268d = lVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        yt2.l lVar = this.f367268d;
        GameVideoPreviewUI gameVideoPreviewUI = this.f367269e;
        if (itemId == 0) {
            Context context = gameVideoPreviewUI.f131685e;
            int i17 = gameVideoPreviewUI.f131695r + 1;
            com.tencent.mm.game.report.l.c(context, 87, 8768, i17 > 100 ? 100 : i17, 15, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, gameVideoPreviewUI.O6(lVar)));
            u0 u0Var = gameVideoPreviewUI.f131697t;
            u0Var.getClass();
            u0Var.a(lVar, new l0(u0Var, 19081));
            return;
        }
        if (menuItem.getItemId() == 1) {
            Context context2 = gameVideoPreviewUI.f131685e;
            int i18 = gameVideoPreviewUI.f131695r + 1;
            com.tencent.mm.game.report.l.c(context2, 87, 8768, i18 > 100 ? 100 : i18, 14, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, gameVideoPreviewUI.O6(lVar)));
            u0 u0Var2 = gameVideoPreviewUI.f131697t;
            u0Var2.getClass();
            u0Var2.a(lVar, new m0(u0Var2, 19081));
            return;
        }
        if (menuItem.getItemId() == 2) {
            Context context3 = gameVideoPreviewUI.f131685e;
            int i19 = gameVideoPreviewUI.f131695r + 1;
            com.tencent.mm.game.report.l.c(context3, 87, 8768, i19 > 100 ? 100 : i19, 88, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, gameVideoPreviewUI.O6(lVar)));
            Bundle bundleM6 = GameVideoPreviewUI.M6(gameVideoPreviewUI, gameVideoPreviewUI.f131695r);
            bundleM6.putBoolean("game_straight_to_publish", gameVideoPreviewUI.f131699v);
            if (w6.k(lVar.f439455v)) {
                ((x3) ((v1) bv4.n0.c(v1.class))).da(gameVideoPreviewUI.f131685e, gameVideoPreviewUI.f131696s, lVar.f439452s, lVar.f439455v, null, null, 19722, bundleM6, gameVideoPreviewUI.f131700w);
            } else {
                ((x3) ((v1) bv4.n0.c(v1.class))).da(gameVideoPreviewUI.f131685e, gameVideoPreviewUI.f131696s, lVar.f439452s, null, lVar.f439445i, lVar.f439444h, 19722, bundleM6, gameVideoPreviewUI.f131700w);
            }
        }
    }
}
