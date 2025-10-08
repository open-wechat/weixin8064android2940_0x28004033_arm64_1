package jp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f281668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClipTimelineView f281669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.r f281670f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ClipTimelineView clipTimelineView, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f281669e = clipTimelineView;
        this.f281670f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f281669e, this.f281670f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f281668d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = ClipTimelineView.L;
            oq0.n thumbnailProviderManager = this.f281669e.getThumbnailProviderManager();
            MJID mjid = this.f281670f.f329848b;
            this.f281668d = 1;
            if (thumbnailProviderManager.c(mjid, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
