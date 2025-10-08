package cb3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.b0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f21782d;

    public r(t tVar) {
        this.f21782d = tVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$onItemViewLongClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Object tag = view.getTag(R.id.hj2);
        kotlin.jvm.internal.o.f(tag, "getTag(...)");
        if (tag instanceof Integer) {
            int iIntValue = ((Number) tag).intValue();
            t tVar = this.f21782d;
            GalleryItem$MediaItem galleryItem$MediaItemV = tVar.v(iIntValue);
            if (galleryItem$MediaItemV != null) {
                b0.d(tVar.f21784d, "media info", galleryItem$MediaItemV.toString(), null);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/mv/ui/adapter/MusicMvAlbumAdapter$onItemViewLongClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
