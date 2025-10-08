package ki1;

import android.content.Context;
import com.tencent.mm.plugin.ball.view.ContentFloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ContentFloatBallView contentFloatBallView) {
        super(0);
        this.f289765d = contentFloatBallView;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f289765d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ContentFloatBallCollapseView(context, null);
    }
}
