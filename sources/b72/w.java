package b72;

import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f12918d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12919e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12920f;

    /* renamed from: g, reason: collision with root package name */
    public Object f12921g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f12922h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12923i;

    /* renamed from: m, reason: collision with root package name */
    public int f12924m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AnchorMilestoneShareView anchorMilestoneShareView, Continuation continuation) {
        super(continuation);
        this.f12923i = anchorMilestoneShareView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f12922h = obj;
        this.f12924m |= Integer.MIN_VALUE;
        return AnchorMilestoneShareView.d(this.f12923i, null, this);
    }
}
