package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f289861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f289863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z16, ContentFloatBallView contentFloatBallView, di5.a aVar) {
        super(0);
        this.f289861d = z16;
        this.f289862e = contentFloatBallView;
        this.f289863f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f289861d) {
            this.f289862e.getCollapseView().setVisibility(8);
        }
        di5.a aVar = this.f289863f;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
