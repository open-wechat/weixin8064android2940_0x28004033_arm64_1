package b72;

import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f12900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AnchorMilestoneShareView anchorMilestoneShareView, Continuation continuation) {
        super(2, continuation);
        this.f12901e = anchorMilestoneShareView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f12901e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f12900d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            AnchorMilestoneShareView anchorMilestoneShareView = this.f12901e;
            z currentPostExtraInfo = anchorMilestoneShareView.getCurrentPostExtraInfo();
            if (currentPostExtraInfo == null || (str = currentPostExtraInfo.f12930a) == null) {
                str = "";
            }
            this.f12900d = 1;
            if (AnchorMilestoneShareView.d(anchorMilestoneShareView, str, this) == aVar) {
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
