package rv2;

import android.view.View;
import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameVideoDownloadUI f349912d;

    public n3(GameVideoDownloadUI gameVideoDownloadUI) {
        this.f349912d = gameVideoDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameVideoDownloadUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = GameVideoDownloadUI.f131641t;
        this.f349912d.L6();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameVideoDownloadUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
