package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ContentFloatBallView contentFloatBallView) {
        super(0);
        this.f289858d = contentFloatBallView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f289858d.getIdleHelper().b();
        return oh5.f0.f319900a;
    }
}
