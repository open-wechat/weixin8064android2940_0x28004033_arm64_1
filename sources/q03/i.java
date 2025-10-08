package q03;

import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import rd5.t0;

/* loaded from: classes9.dex */
public final class i extends m4 {
    public static final g C = new g(null);
    public long A;
    public String B;

    /* renamed from: v, reason: collision with root package name */
    public final wh1.w f332059v;

    /* renamed from: w, reason: collision with root package name */
    public String f332060w;

    /* renamed from: x, reason: collision with root package name */
    public String f332061x;

    /* renamed from: y, reason: collision with root package name */
    public String f332062y;

    /* renamed from: z, reason: collision with root package name */
    public String f332063z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(wh1.w pageAdapter) {
        super(pageAdapter);
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        this.f332059v = pageAdapter;
        this.f332060w = "";
        this.f332061x = "";
        this.f332062y = "";
        this.B = "liteapp";
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void H1(boolean z16, int i16) {
        w2();
        super.H1(z16, i16);
        ((t0) t0.f344539d).g(new h(this));
    }

    public final void w2() {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo.G != null) {
            Bundle bundle = new Bundle();
            bundle.putString("appId", this.f332060w);
            bundle.putString(WxaLiteAppInfo.KEY_PAGE, this.f332061x);
            bundle.putString("query", this.f332062y);
            bundle.putString(WxaLiteAppInfo.KEY_EXTRA_DATA, this.f332063z);
            ballInfo.G = bundle;
        }
    }
}
