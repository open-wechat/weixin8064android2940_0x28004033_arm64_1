package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f339802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f339803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$VideoMediaItem f339804f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f339805g;

    public f(a aVar, GalleryItem$MediaItem galleryItem$MediaItem, long j16, GalleryItem$VideoMediaItem galleryItem$VideoMediaItem) {
        this.f339805g = aVar;
        this.f339802d = galleryItem$MediaItem;
        this.f339803e = j16;
        this.f339804f = galleryItem$VideoMediaItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((kp4.e) ((e00.j) bv4.n0.c(e00.j.class))).da(w6.o(this.f339802d.f130043d), this.f339803e, 3, 2, this.f339805g.f339708q, this.f339804f.f130059w / 1000);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
