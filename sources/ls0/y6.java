package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJRecommendOptions;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f300185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f300186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession.OnRecommendComplete f300187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(List list, l7 l7Var, MJMovieSession.OnRecommendComplete onRecommendComplete) {
        super(1);
        this.f300185d = list;
        this.f300186e = l7Var;
        this.f300187f = onRecommendComplete;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnTaskProgress onProgress = (MJMovieSession.OnTaskProgress) obj;
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        List<GalleryItem$MediaItem> list = this.f300185d;
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (GalleryItem$MediaItem galleryItem$MediaItem : list) {
            arrayList.add(new MJAssetInfo(xf.a.Filepath, galleryItem$MediaItem.f130043d, galleryItem$MediaItem.getType() == 1 ? xf.c.Image : xf.c.Video));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "startMovieCreationAutoRecommendTemplate", null);
        l7 l7Var = this.f300186e;
        MJAsyncTaskInfo mJAsyncTaskInfoStartMovieCreationAutoRecommendTemplate = l7Var.f299793a.startMovieCreationAutoRecommendTemplate(arrayList, l7Var.f299795c, new MJRecommendOptions(com.tencent.maas.instamovie.c.Foreground, l7Var.f299794b.f321880a), l7.a(l7Var), onProgress, this.f300187f);
        kotlin.jvm.internal.o.f(mJAsyncTaskInfoStartMovieCreationAutoRecommendTemplate, "startMovieCreationAutoRecommendTemplate(...)");
        return mJAsyncTaskInfoStartMovieCreationAutoRecommendTemplate;
    }
}
