package rv2;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.game.media.GameLocalGalleryView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GalleryItem$MediaItem f349783d;

    /* renamed from: e */
    public final /* synthetic */ i1 f349784e;

    public d1(i1 i1Var, GalleryItem$MediaItem galleryItem$MediaItem) {
        this.f349784e = i1Var;
        this.f349783d = galleryItem$MediaItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GalleryItem$MediaItem galleryItem$MediaItem = this.f349783d;
        int type = galleryItem$MediaItem.getType();
        i1 i1Var = this.f349784e;
        if (type != 2) {
            int type2 = galleryItem$MediaItem.getType();
            i1Var.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = i1Var.f349835d.iterator();
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem2.getType() == type2) {
                    arrayList2.add(galleryItem$MediaItem2);
                }
            }
            ((x10.y) ((y10.k0) bv4.n0.c(y10.k0.class))).getClass();
            ft2.p0.o(arrayList2);
            Intent intent = new Intent();
            intent.setClassName(i1Var.f349837f, "com.tencent.mm.plugin.gallery.ui.ImagePreviewUI");
            intent.putStringArrayListExtra("preview_image_list", i1Var.v());
            intent.putParcelableArrayListExtra("preview_media_item_list", i1Var.f349836e);
            intent.putExtra("preview_all", true);
            intent.putExtra("preview_position", arrayList2.indexOf(galleryItem$MediaItem));
            intent.putExtra("send_raw_img", false);
            intent.putExtra("max_select_count", i1Var.f349839h);
            Context context = i1Var.f349837f;
            int i16 = GameLocalGalleryView.f131615q;
            oq4.l.n(context, "gallery", ".ui.ImagePreviewUI", intent, 63802);
        } else {
            if (i1Var.f349836e.size() != 0) {
                tw4.e1.S(i1Var.f349842n.getContext(), is4.a.r(i1Var.f349842n.getContext(), R.string.fiq));
                ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("game_straight_to_publish", i1Var.f349842n.f131623n);
            vt2.v1 v1Var = (vt2.v1) bv4.n0.c(vt2.v1.class);
            Context context2 = i1Var.f349837f;
            String str = galleryItem$MediaItem.f130043d;
            int i17 = GameLocalGalleryView.f131615q;
            int i18 = i1Var.f349842n.f131624o;
            ((x3) v1Var).getClass();
            x3.aa(context2, 4, null, null, str, null, null, true, null, 25690, bundle, i18);
            i1Var.f349842n.c(2, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/media/GameLocalGalleryView$RecycleViewAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
