package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJRecommendOptions;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f299495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f299496e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.instamovie.c f299497f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l7 f299498g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f299499h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession.OnComplete f299500i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(List list, boolean z16, com.tencent.maas.instamovie.c cVar, l7 l7Var, String str, MJMovieSession.OnComplete onComplete) {
        super(2);
        this.f299495d = list;
        this.f299496e = z16;
        this.f299497f = cVar;
        this.f299498g = l7Var;
        this.f299499h = str;
        this.f299500i = onComplete;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJMovieSession.OnTaskProgress onProgress = (MJMovieSession.OnTaskProgress) obj;
        MJMovieSession.OnComplete onComplete = (MJMovieSession.OnComplete) obj2;
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        List<GalleryItem$MediaItem> list = this.f299495d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (GalleryItem$MediaItem galleryItem$MediaItem : list) {
            arrayList.add(new MJAssetInfo(xf.a.Filepath, galleryItem$MediaItem.f130043d, galleryItem$MediaItem.getType() == 1 ? xf.c.Image : xf.c.Video));
        }
        StringBuilder sb6 = new StringBuilder("startMovieCreationWithBlankTemplate recommend: ");
        sb6.append(this.f299496e);
        sb6.append(", mode:");
        com.tencent.maas.instamovie.c cVar = this.f299497f;
        sb6.append(cVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        l7 l7Var = this.f299498g;
        return l7Var.f299793a.startMovieCreationUsingBlankTemplate(arrayList, this.f299499h, l7Var.f299795c, new MJRecommendOptions(cVar, l7Var.f299794b.f321880a), onProgress, onComplete, this.f299500i);
    }
}
