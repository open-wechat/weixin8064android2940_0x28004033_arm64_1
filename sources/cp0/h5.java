package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.ClipStorylineSegmentTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClipStorylineSegmentTimelineView f204835e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.r f204836f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(ClipStorylineSegmentTimelineView clipStorylineSegmentTimelineView, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f204835e = clipStorylineSegmentTimelineView;
        this.f204836f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h5(this.f204835e, this.f204836f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204834d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = ClipStorylineSegmentTimelineView.f65199z;
            oq0.n thumbnailProviderManager = this.f204835e.getThumbnailProviderManager();
            MJID mjid = this.f204836f.f329848b;
            this.f204834d = 1;
            if (thumbnailProviderManager.c(mjid, true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
