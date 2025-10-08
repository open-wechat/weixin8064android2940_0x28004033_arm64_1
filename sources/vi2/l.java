package vi2;

import android.content.Intent;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f382298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(1);
        this.f382298d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        o oVar = this.f382298d;
        oVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://ad.weixin.qq.com/pdf.html?post_id=U2FsdGVkX1+eLpg6lni/bsBHdEgonVf3L06aSrxhqhE=");
        oq4.l.j(oVar.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
