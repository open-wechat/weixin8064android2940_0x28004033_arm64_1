package tb4;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f363185d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(GalleryItem$MediaItem galleryItem$MediaItem, Continuation continuation) {
        super(2, continuation);
        this.f363185d = galleryItem$MediaItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l3(this.f363185d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        GalleryItem$MediaItem galleryItem$MediaItem = this.f363185d;
        return galleryItem$MediaItem.getType() == 2 ? s63.d.p(galleryItem$MediaItem.f130043d) : com.tencent.mm.sdk.platformtools.x.d0(galleryItem$MediaItem.f130043d);
    }
}
