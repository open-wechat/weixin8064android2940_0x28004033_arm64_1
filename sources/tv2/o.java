package tv2;

import android.view.View;
import com.tencent.mm.plugin.game.media.preview.GameVideoPreviewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoPreviewUI f367263d;

    public o(GameVideoPreviewUI gameVideoPreviewUI) {
        this.f367263d = gameVideoPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GameVideoPreviewUI.f131684y;
        GameVideoPreviewUI gameVideoPreviewUI = this.f367263d;
        com.tencent.mm.game.report.l.c(gameVideoPreviewUI, 87, 8768, 0, 4, gameVideoPreviewUI.f131700w, vd0.a.a(gameVideoPreviewUI.f131696s, null));
        gameVideoPreviewUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/preview/GameVideoPreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
