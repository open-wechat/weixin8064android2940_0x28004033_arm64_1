package ki1;

import android.graphics.Point;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ContentFloatBallView contentFloatBallView, int i16) {
        super(1);
        this.f289801d = contentFloatBallView;
        this.f289802e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fIntValue = ((Number) obj).intValue();
        ContentFloatBallView contentFloatBallView = this.f289801d;
        int floatBallHeight = (int) (fIntValue - ((contentFloatBallView.getFloatBallHeight() - this.f289802e) / 2.0f));
        h hVar = ContentFloatBallView.T;
        Point point = contentFloatBallView.B;
        kotlin.jvm.internal.o.d(point);
        int i16 = point.y - ji1.c0.f280158j;
        int i17 = ji1.c0.f280159k;
        return Boolean.valueOf(floatBallHeight == Math.max(Math.min(floatBallHeight, i16 - i17), i17));
    }
}
