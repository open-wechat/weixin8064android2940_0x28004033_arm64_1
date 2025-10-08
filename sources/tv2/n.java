package tv2;

import android.view.View;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367260d;

    public n(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367260d = gameVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameVideoPreviewUI gameVideoPreviewUI = this.f367260d;
        yt2.l lVarV = gameVideoPreviewUI.f131687g.v(gameVideoPreviewUI.f131695r);
        if (lVarV != null) {
            gameVideoPreviewUI.getClass();
            i1 i1Var = new i1(gameVideoPreviewUI.f131685e, 1, true);
            i1Var.f198461i = new p(gameVideoPreviewUI);
            i1Var.f198469q = new q(gameVideoPreviewUI, lVarV);
            i1Var.f198453d = new r(gameVideoPreviewUI);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
