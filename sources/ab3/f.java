package ab3;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import ft2.h1;
import ft2.p0;
import ft2.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class f extends r {

    /* renamed from: e, reason: collision with root package name */
    public final e74.b f2152e;

    public f(e74.b videoLayoutRecycler) {
        o.g(videoLayoutRecycler, "videoLayoutRecycler");
        this.f2152e = videoLayoutRecycler;
    }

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
        h1 h1Var = (h1) n0.c(h1.class);
        GalleryItem$MediaItem galleryItem$MediaItem = item.f2167m;
        String strN = galleryItem$MediaItem != null ? galleryItem$MediaItem.n() : null;
        String str = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130043d : null;
        long j16 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130047h : 0L;
        long j17 = galleryItem$MediaItem != null ? galleryItem$MediaItem.f130048i : 0L;
        ((q0) h1Var).getClass();
        Bitmap bitmapF = p0.g().f(strN, str, j16, null, j17);
        o.f(bitmapF, "getGalleryBitmapFromMemory(...)");
        if (bitmapF.isRecycled()) {
            imageView.setImageResource(R.drawable.ccy);
        } else {
            imageView.setImageBitmap(bitmapF);
        }
        FrameLayout frameLayout = (FrameLayout) holder.n(R.id.oy7);
        frameLayout.setVisibility(0);
        View viewN = holder.n(R.id.kwj);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/mv/model/preview/MvPreviewAlbumVideoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/mv/model/preview/MvPreviewAlbumVideoItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/preview/MvPreviewLiveItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem ? (GalleryItem$VideoMediaItem) galleryItem$MediaItem : null;
        if (galleryItem$VideoMediaItem != null && (galleryItem$VideoMediaItem.f130061y == -1 || galleryItem$VideoMediaItem.f130060x == -1)) {
            kotlinx.coroutines.l.d(h2.f293122d, p1.f293216c, null, new e(galleryItem$VideoMediaItem, b.f2143d, null), 2, null);
        }
        viewN.setOnClickListener(new c(this, frameLayout, item, viewN));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
