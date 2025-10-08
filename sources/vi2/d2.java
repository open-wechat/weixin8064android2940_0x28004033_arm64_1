package vi2;

import android.content.Intent;

/* loaded from: classes.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f382216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(p2 p2Var) {
        super(1);
        this.f382216d = p2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        p2 p2Var = this.f382216d;
        p2Var.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/mbaFe7RILhvY87XI");
        oq4.l.j(p2Var.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
