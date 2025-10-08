package b72;

import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f12903d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12904e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f12905f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12906g;

    /* renamed from: h, reason: collision with root package name */
    public int f12907h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AnchorMilestoneShareView anchorMilestoneShareView, Continuation continuation) {
        super(continuation);
        this.f12906g = anchorMilestoneShareView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f12905f = obj;
        this.f12907h |= Integer.MIN_VALUE;
        return AnchorMilestoneShareView.b(this.f12906g, null, null, this);
    }
}
