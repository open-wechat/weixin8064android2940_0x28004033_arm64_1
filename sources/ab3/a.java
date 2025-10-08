package ab3;

import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.List;
import kotlin.jvm.internal.o;
import y10.j0;

/* loaded from: classes10.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.c4l;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        j0 j0Var = (j0) n0.c(j0.class);
        o.d(imageView);
        GalleryItem$MediaItem galleryItem$MediaItem = item.f2167m;
        int type = galleryItem$MediaItem != null ? galleryItem$MediaItem.getType() : 0;
        String strN = galleryItem$MediaItem != null ? galleryItem$MediaItem.n() : null;
        String str = strN == null ? "" : strN;
        String str2 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null;
        ((at2.i) j0Var).da(imageView, type, str, str2 == null ? "" : str2, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130047h : 0L, galleryItem$MediaItem != null ? galleryItem$MediaItem.f130048i : 0L);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
