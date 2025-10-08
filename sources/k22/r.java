package k22;

import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.ui.qg;
import java.util.List;

/* loaded from: classes6.dex */
public final class r extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e6j;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.e item = (l22.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        GalleryItem$MediaItem galleryItem$MediaItem = item.f295309i;
        if (galleryItem$MediaItem == null) {
            return;
        }
        String str = galleryItem$MediaItem.f130043d;
        if (str == null) {
            str = "";
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        layoutParams.width = qg.a(holder.f20431e).f196354a;
        holder.itemView.setLayoutParams(layoutParams);
        sh5.b.a(false, false, null, null, 0, new q(galleryItem$MediaItem, str, holder), 31, null);
    }
}
