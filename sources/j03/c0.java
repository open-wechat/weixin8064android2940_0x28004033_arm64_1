package j03;

import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.lite.media.album.LiteAppLivePhotoTagLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppLivePhotoTagLayout f275300d;

    public c0(LiteAppLivePhotoTagLayout liteAppLivePhotoTagLayout) {
        this.f275300d = liteAppLivePhotoTagLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/media/album/LiteAppLivePhotoTagLayout$setTagClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiteAppLivePhotoTagLayout liteAppLivePhotoTagLayout = this.f275300d;
        if (liteAppLivePhotoTagLayout.f135513i == null || liteAppLivePhotoTagLayout.f135514m == 0) {
            m2.e("MicroMsg.LiteAppLivePhotoTagLayout", "onClick : " + liteAppLivePhotoTagLayout.hashCode() + ", itemData is invalid", null);
        }
        StringBuilder sb6 = new StringBuilder("onClick : ");
        sb6.append(liteAppLivePhotoTagLayout.hashCode());
        sb6.append(", mediaId: ");
        sb6.append(liteAppLivePhotoTagLayout.f135514m);
        sb6.append(" state: ");
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = liteAppLivePhotoTagLayout.f135513i;
        kotlin.jvm.internal.o.d(galleryItem$LivePhotoMediaItem);
        sb6.append(galleryItem$LivePhotoMediaItem.f130039w);
        sb6.append(" currentShowState: ");
        sb6.append(liteAppLivePhotoTagLayout.f135515n);
        m2.j("MicroMsg.LiteAppLivePhotoTagLayout", sb6.toString(), null);
        int i16 = liteAppLivePhotoTagLayout.f135515n;
        if (i16 == 1) {
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem2 = liteAppLivePhotoTagLayout.f135513i;
            kotlin.jvm.internal.o.d(galleryItem$LivePhotoMediaItem2);
            galleryItem$LivePhotoMediaItem2.f130039w = 2;
            liteAppLivePhotoTagLayout.a(2);
            d0 d0Var = liteAppLivePhotoTagLayout.f135516o;
            if (d0Var != null) {
                ((c) d0Var).a(false);
            }
        } else if (i16 == 2) {
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem3 = liteAppLivePhotoTagLayout.f135513i;
            kotlin.jvm.internal.o.d(galleryItem$LivePhotoMediaItem3);
            galleryItem$LivePhotoMediaItem3.f130039w = 1;
            liteAppLivePhotoTagLayout.a(1);
            d0 d0Var2 = liteAppLivePhotoTagLayout.f135516o;
            if (d0Var2 != null) {
                ((c) d0Var2).a(true);
            }
        } else {
            m2.e("MicroMsg.LiteAppLivePhotoTagLayout", liteAppLivePhotoTagLayout.hashCode() + " error state", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/lite/media/album/LiteAppLivePhotoTagLayout$setTagClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
