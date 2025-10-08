package qt2;

import com.tencent.mm.autogen.events.LivePhotoUseStateEvent;
import com.tencent.mm.plugin.gallery.livephoto.ui.GalleryLivePhotoTagLayout;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import dl.aj;

/* loaded from: classes10.dex */
public class j2 implements zy0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$LivePhotoMediaItem f339878a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GalleryLivePhotoTagLayout f339879b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s2 f339880c;

    public j2(s2 s2Var, GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem, GalleryLivePhotoTagLayout galleryLivePhotoTagLayout) {
        this.f339880c = s2Var;
        this.f339878a = galleryItem$LivePhotoMediaItem;
        this.f339879b = galleryLivePhotoTagLayout;
    }

    @Override // zy0.d
    public void a(long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageAdapter", "onParseVideoError >> mediaId: %d, errCode: %d", Long.valueOf(j16), Integer.valueOf(i16));
        this.f339878a.D = 0;
        GalleryLivePhotoTagLayout galleryLivePhotoTagLayout = this.f339879b;
        if (galleryLivePhotoTagLayout.f130024h == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryLivePhotoTagLayout", "changeStateInValid >> " + galleryLivePhotoTagLayout.hashCode() + ", " + galleryLivePhotoTagLayout.f130024h + ", " + galleryLivePhotoTagLayout.f130025i, null);
        int i17 = galleryLivePhotoTagLayout.f130025i;
        if (i17 == 1 || i17 == 2) {
            galleryLivePhotoTagLayout.b(3);
            LivePhotoUseStateEvent livePhotoUseStateEvent = new LivePhotoUseStateEvent();
            aj ajVar = livePhotoUseStateEvent.f51823g;
            ajVar.f212321b = false;
            ajVar.f212320a = galleryLivePhotoTagLayout.f130024h;
            ajVar.f212322c = galleryLivePhotoTagLayout.f130020d;
            livePhotoUseStateEvent.e();
        }
    }

    @Override // zy0.d
    public void b(long j16, yo.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onParseVideoSuccess >> mediaId: %d", Long.valueOf(j16));
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = this.f339878a;
        galleryItem$LivePhotoMediaItem.f130041y = u0Var.f438082e;
        galleryItem$LivePhotoMediaItem.f130042z = u0Var.f438081d;
        galleryItem$LivePhotoMediaItem.B = u0Var.f438084g;
        galleryItem$LivePhotoMediaItem.A = u0Var.f438080c;
        galleryItem$LivePhotoMediaItem.C = 1;
        galleryItem$LivePhotoMediaItem.f130040x = u0Var.f438083f;
        st2.a0.k(galleryItem$LivePhotoMediaItem.f130047h, galleryItem$LivePhotoMediaItem.f130043d, this.f339880c.f340024w, false, 0, true, galleryItem$LivePhotoMediaItem);
    }
}
