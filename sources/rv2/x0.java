package rv2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameLocalGalleryView f350015d;

    public x0(GameLocalGalleryView gameLocalGalleryView) {
        this.f350015d = gameLocalGalleryView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameLocalGalleryView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameLocalGalleryView gameLocalGalleryView = this.f350015d;
        ArrayList arrayList2 = gameLocalGalleryView.f131617e.f349836e;
        if ((arrayList2 != null ? arrayList2.size() : 0) > 0) {
            Intent intent = new Intent();
            intent.setClassName(gameLocalGalleryView.getContext(), "com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
            intent.putStringArrayListExtra("preview_image_list", gameLocalGalleryView.f131617e.v());
            intent.putParcelableArrayListExtra("preview_media_item_list", gameLocalGalleryView.f131617e.f349836e);
            intent.putExtra("max_select_count", gameLocalGalleryView.f131620h);
            intent.putExtra("send_raw_img", false);
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8767, 3, 1, 87, xd0.a.c(new HashMap()));
            Context context = gameLocalGalleryView.getContext();
            int i16 = GameLocalGalleryView.f131615q;
            oq4.l.n(context, "gallery", ".ui.ImagePreviewUI", intent, 63802);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("key_game_haowan_text", true);
            ((Activity) gameLocalGalleryView.getContext()).setResult(-1, intent2);
            HashMap map = new HashMap();
            map.put("content", "3");
            map.put("way", "2");
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8767, 4, 7, 87, xd0.a.c(map));
            ((Activity) gameLocalGalleryView.getContext()).finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
