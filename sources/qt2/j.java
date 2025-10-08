package qt2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f339874d;

    public j(a aVar) {
        this.f339874d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.f41829hj1);
        if (!(tag instanceof Integer)) {
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) tag).intValue();
        a aVar = this.f339874d;
        GalleryItem$MediaItem galleryItem$MediaItemA = aVar.A(iIntValue);
        if (galleryItem$MediaItemA != null && !x8.K0(galleryItem$MediaItemA.f130043d)) {
            aVar.M(iIntValue, galleryItem$MediaItemA, view);
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AlbumAdapter", "[onClick] null == item!", null);
            aVar.notifyItemChanged(iIntValue);
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
