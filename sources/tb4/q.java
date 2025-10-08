package tb4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.List;
import qt2.g6;

/* loaded from: classes10.dex */
public final class q extends uw4.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f363279g;

    public q(x xVar) {
        this.f363279g = xVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return ((GalleryItem$MediaItem) v(i16)).f130047h;
    }

    @Override // uw4.d
    /* renamed from: w */
    public void onBindViewHolder(uw4.e viewWrapper, int i16) {
        kotlin.jvm.internal.o.g(viewWrapper, "viewWrapper");
        super.onBindViewHolder(viewWrapper, i16);
        u uVar = (u) viewWrapper.f376502n;
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) v(i16);
        g6.b(uVar.getImageView(), galleryItem$MediaItem.getType(), galleryItem$MediaItem.n(), galleryItem$MediaItem.f130043d, galleryItem$MediaItem.f130047h, -1, null, galleryItem$MediaItem.f130048i);
        long j16 = galleryItem$MediaItem.f130047h;
        x xVar = this.f363279g;
        uVar.setSelected(j16 == xVar.f363347i);
        uVar.setFocusable(galleryItem$MediaItem.f130047h == xVar.f363347i);
    }

    @Override // uw4.d, androidx.recyclerview.widget.c2
    /* renamed from: x */
    public void onBindViewHolder(uw4.e holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
        }
    }

    @Override // uw4.d
    public View y(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new u(this.f363279g, context);
    }
}
