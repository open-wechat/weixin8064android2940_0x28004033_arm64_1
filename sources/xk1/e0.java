package xk1;

import android.content.Context;
import com.tencent.mm.ui.widget.MMWebView;

/* loaded from: classes6.dex */
public final class e0 extends MMWebView {
    public di5.a F;
    public di5.l G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final di5.a getCurrentUrlProxy() {
        return this.F;
    }

    @Override // com.tencent.xweb.WebView, zf5.f
    public String getUrl() {
        di5.l lVar;
        String url = super.getUrl();
        if (this.F == null || (lVar = this.G) == null) {
            return url;
        }
        kotlin.jvm.internal.o.d(lVar);
        if (((Boolean) lVar.invoke(url)).booleanValue()) {
            return url;
        }
        di5.a aVar = this.F;
        kotlin.jvm.internal.o.d(aVar);
        return (String) aVar.invoke();
    }

    public final di5.l getValidUrlProxy() {
        return this.G;
    }

    public final void setCurrentUrlProxy(di5.a aVar) {
        this.F = aVar;
    }

    public final void setValidUrlProxy(di5.l lVar) {
        this.G = lVar;
    }
}
