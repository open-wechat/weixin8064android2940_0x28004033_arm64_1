package iq4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.b0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class m implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f272043d;

    public m(q qVar) {
        this.f272043d = qVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$onItemViewLongClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag(R.id.hj1);
        kotlin.jvm.internal.o.f(tag, "getTag(...)");
        if (tag instanceof Integer) {
            int iIntValue = ((Number) tag).intValue();
            q qVar = this.f272043d;
            GalleryItem$MediaItem galleryItem$MediaItemX = qVar.x(iIntValue);
            if (galleryItem$MediaItemX != null) {
                b0.d(qVar.f272047d, "media info", galleryItem$MediaItemX.toString(), null);
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$onItemViewLongClick$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
