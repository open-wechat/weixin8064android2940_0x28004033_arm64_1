package t42;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.Arrays;
import wq4.dp0;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dp0 f361299e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361300f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f361301g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(c75.s0 s0Var, dp0 dp0Var, View view, f1 f1Var) {
        super(0);
        this.f361298d = s0Var;
        this.f361299e = dp0Var;
        this.f361300f = view;
        this.f361301g = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c75.s0 s0Var = this.f361298d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dp0 dp0Var = this.f361299e;
        String str = String.format("https://mp.weixin.qq.com/promotion/res/htmledition/mobile/html/feedback.html?aid=%s&source=1022", Arrays.copyOf(new Object[]{ah0.v.t(dp0Var != null ? dp0Var.getLong(0) : 0L)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        fk2.x1.j(fk2.x1.f230685a, this.f361300f, "ad_complaint", "view_clk", false, f1.G(this.f361301g, s0Var), null, 40, null);
        return oh5.f0.f319900a;
    }
}
