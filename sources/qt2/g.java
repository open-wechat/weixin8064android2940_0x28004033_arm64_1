package qt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f339819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f339820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f339821f;

    public g(a aVar, GalleryItem$MediaItem galleryItem$MediaItem, long j16) {
        this.f339821f = aVar;
        this.f339819d = galleryItem$MediaItem;
        this.f339820e = j16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((kp4.e) ((e00.j) bv4.n0.c(e00.j.class))).aa(w6.o(this.f339819d.f130043d), this.f339820e, 4, 1, this.f339821f.f339708q);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
