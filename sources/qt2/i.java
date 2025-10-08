package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f339857d;

    public i(a aVar) {
        this.f339857d = aVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumAdapter$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        if (tag instanceof Integer) {
            int iIntValue = ((Integer) tag).intValue();
            a aVar = this.f339857d;
            GalleryItem$MediaItem galleryItem$MediaItemA = aVar.A(iIntValue);
            if (galleryItem$MediaItemA != null) {
                com.tencent.mm.sdk.platformtools.b0.d(aVar.f339699e, "media info", galleryItem$MediaItemA.toString(), null);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$6", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
