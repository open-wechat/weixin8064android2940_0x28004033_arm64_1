package rt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.uic.AlbumEventUIC;
import com.tencent.mm.sdk.platformtools.m2;
import dl.aj;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePhotoUseStateEvent f349463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlbumEventUIC f349464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(LivePhotoUseStateEvent livePhotoUseStateEvent, AlbumEventUIC albumEventUIC) {
        super(0);
        this.f349463d = livePhotoUseStateEvent;
        this.f349464e = albumEventUIC;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("mediaId: ");
        LivePhotoUseStateEvent livePhotoUseStateEvent = this.f349463d;
        sb6.append(livePhotoUseStateEvent.f51823g.f212320a);
        sb6.append(" isUseLivePhoto:");
        aj ajVar = livePhotoUseStateEvent.f51823g;
        sb6.append(ajVar.f212321b);
        sb6.append(" scene: ");
        sb6.append(ajVar.f212322c);
        m2.j("MicroMsg.AlbumEventUIC", sb6.toString(), null);
        AlbumEventUIC albumEventUIC = this.f349464e;
        albumEventUIC.getClass();
        if (ajVar.f212322c == 1) {
            AppCompatActivity activity = albumEventUIC.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI");
            qt2.a aVar = ((AlbumPreviewUI) activity).f130129m;
            if (aVar != null) {
                ArrayList arrayList = aVar.f339700f;
                kotlin.jvm.internal.o.d(arrayList);
                Iterator it = arrayList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) next;
                    if (galleryItem$MediaItem.f130047h == ajVar.f212320a) {
                        m2.j("MicroMsg.AlbumEventUIC", "notifyMediaDataChange find it " + galleryItem$MediaItem.f130047h, null);
                        aVar.notifyItemChanged(aVar.x() + i16);
                        AppCompatActivity activity2 = albumEventUIC.getActivity();
                        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI");
                        ((AlbumPreviewUI) activity2).t7();
                        break;
                    }
                    i16 = i17;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
