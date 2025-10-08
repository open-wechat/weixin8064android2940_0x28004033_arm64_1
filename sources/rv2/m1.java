package rv2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePublishGalleryUI f349896d;

    public m1(GamePublishGalleryUI gamePublishGalleryUI) {
        this.f349896d = gamePublishGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GamePublishGalleryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GamePublishGalleryUI gamePublishGalleryUI = this.f349896d;
        gamePublishGalleryUI.f131627f.setSelected(true);
        gamePublishGalleryUI.f131626e.setSelected(false);
        gamePublishGalleryUI.L6(1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GamePublishGalleryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
