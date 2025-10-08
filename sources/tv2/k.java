package tv2;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import rv2.x3;
import vt2.v1;

/* loaded from: classes13.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367253d;

    public k(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367253d = gameVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameVideoPreviewUI gameVideoPreviewUI = this.f367253d;
        yt2.l lVarV = gameVideoPreviewUI.f131687g.v(gameVideoPreviewUI.f131695r);
        if (lVarV != null) {
            Bundle bundleM6 = GameVideoPreviewUI.M6(gameVideoPreviewUI, gameVideoPreviewUI.f131695r);
            bundleM6.putBoolean("game_straight_to_publish", gameVideoPreviewUI.f131699v);
            if (w6.k(lVarV.f439455v)) {
                ((x3) ((v1) bv4.n0.c(v1.class))).da(gameVideoPreviewUI.f131685e, gameVideoPreviewUI.f131696s, lVarV.f439452s, lVarV.f439455v, null, null, 19722, bundleM6, gameVideoPreviewUI.f131700w);
            } else {
                ((x3) ((v1) bv4.n0.c(v1.class))).da(gameVideoPreviewUI.f131685e, gameVideoPreviewUI.f131696s, lVarV.f439452s, null, lVarV.f439445i, lVarV.f439444h, 19722, bundleM6, gameVideoPreviewUI.f131700w);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
