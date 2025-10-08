package rv2;

import android.view.View;
import com.tencent.mm.plugin.game.media.GamePublishGalleryUI;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class n1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GamePublishGalleryUI f349910d;

    public n1(GamePublishGalleryUI gamePublishGalleryUI) {
        this.f349910d = gamePublishGalleryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GamePublishGalleryUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8767, 0, 2, 87, xd0.a.c(new HashMap()));
        GamePublishGalleryUI gamePublishGalleryUI = this.f349910d;
        gamePublishGalleryUI.setResult(0);
        gamePublishGalleryUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GamePublishGalleryUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
