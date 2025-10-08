package tb4;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f363231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(GalleryItem$MediaItem galleryItem$MediaItem, Continuation continuation) {
        super(2, continuation);
        this.f363231d = galleryItem$MediaItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(this.f363231d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ft2.j jVarG = ft2.p0.g();
        GalleryItem$MediaItem galleryItem$MediaItem = this.f363231d;
        String str = galleryItem$MediaItem.f130043d;
        return jVarG.f(str, str, galleryItem$MediaItem.f130047h, null, galleryItem$MediaItem.f130048i);
    }
}
