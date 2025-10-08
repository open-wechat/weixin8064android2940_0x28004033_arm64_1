package b72;

import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f12908d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12909e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12910f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f12911g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12912h;

    /* renamed from: i, reason: collision with root package name */
    public int f12913i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AnchorMilestoneShareView anchorMilestoneShareView, Continuation continuation) {
        super(continuation);
        this.f12912h = anchorMilestoneShareView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f12911g = obj;
        this.f12913i |= Integer.MIN_VALUE;
        return AnchorMilestoneShareView.c(this.f12912h, this);
    }
}
