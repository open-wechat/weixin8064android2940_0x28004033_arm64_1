package rv2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameLocalGalleryView f350022d;

    public y0(GameLocalGalleryView gameLocalGalleryView) {
        this.f350022d = gameLocalGalleryView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameLocalGalleryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameLocalGalleryView gameLocalGalleryView = this.f350022d;
        ArrayList arrayList2 = gameLocalGalleryView.f131617e.f349836e;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            if (!galleryItem$MediaItem.f130051o.equals("edit") || x8.K0(galleryItem$MediaItem.f130045f)) {
                arrayList3.add(galleryItem$MediaItem.f130043d);
            } else {
                arrayList3.add(galleryItem$MediaItem.f130045f);
            }
        }
        if (!x8.L0(arrayList3)) {
            gameLocalGalleryView.getClass();
            t.g(2);
        }
        Intent intent = new Intent();
        intent.putExtra("CropImage_OutputPath_List", arrayList3);
        ((Activity) gameLocalGalleryView.getContext()).setResult(-1, intent);
        HashMap map = new HashMap();
        map.put("content", "1");
        map.put("way", "2");
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8767, 4, 7, 87, xd0.a.c(map));
        ((Activity) gameLocalGalleryView.getContext()).finish();
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
