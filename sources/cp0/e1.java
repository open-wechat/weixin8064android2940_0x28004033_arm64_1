package cp0;

import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.moviecomposing.ComposingFactory;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f204775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(List list, Continuation continuation) {
        super(2, continuation);
        this.f204775d = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f204775d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        List<GalleryItem$MediaItem> list = this.f204775d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (GalleryItem$MediaItem galleryItem$MediaItem : list) {
            arrayList.add(new MJAssetInfo(xf.a.Filepath, galleryItem$MediaItem.f130043d, galleryItem$MediaItem.getType() == 2 ? xf.c.Video : xf.c.Image));
        }
        return ComposingFactory.c(arrayList);
    }
}
