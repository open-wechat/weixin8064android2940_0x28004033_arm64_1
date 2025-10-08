package j03;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f275302d;

    public e(n nVar) {
        this.f275302d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        if (!(tag instanceof Integer)) {
            ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) tag).intValue();
        n nVar = this.f275302d;
        GalleryItem$MediaItem galleryItem$MediaItemX = nVar.x(iIntValue);
        if (galleryItem$MediaItemX != null && !x8.K0(galleryItem$MediaItemX.f130043d)) {
            nVar.F(iIntValue, galleryItem$MediaItemX, view);
            ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            m2.e("LiteAppAlbumAdapter", "[onClick] null == item!", null);
            nVar.notifyItemChanged(iIntValue);
            ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
