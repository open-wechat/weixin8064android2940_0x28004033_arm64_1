package uo0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.duration.DurationModifyTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f374588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DurationModifyTimelineView f374589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.r f374590f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(DurationModifyTimelineView durationModifyTimelineView, pq0.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f374589e = durationModifyTimelineView;
        this.f374590f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f374589e, this.f374590f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f374588d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = DurationModifyTimelineView.f65149J;
            oq0.n thumbnailProviderManager = this.f374589e.getThumbnailProviderManager();
            MJID mjid = this.f374590f.f329848b;
            this.f374588d = 1;
            if (thumbnailProviderManager.c(mjid, false, this) == aVar) {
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
