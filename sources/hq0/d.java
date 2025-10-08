package hq0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import oq0.n;
import pq0.r;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CaptionTimelineView f264336e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f264337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CaptionTimelineView captionTimelineView, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f264336e = captionTimelineView;
        this.f264337f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f264336e, this.f264337f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264335d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = CaptionTimelineView.E;
            n thumbnailProviderManager = this.f264336e.getThumbnailProviderManager();
            MJID mjid = this.f264337f.f329848b;
            this.f264335d = 1;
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
