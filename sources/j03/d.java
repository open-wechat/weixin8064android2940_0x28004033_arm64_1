package j03;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f275301d;

    public d(n nVar) {
        this.f275301d = nVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            n nVar = this.f275301d;
            GalleryItem$MediaItem galleryItem$MediaItemX = nVar.x(iIntValue);
            if (galleryItem$MediaItemX != null) {
                com.tencent.mm.sdk.platformtools.b0.d(nVar.f275321e, "media info", galleryItem$MediaItemX.toString(), null);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/lite/media/album/LiteAppAlbumAdapter$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
