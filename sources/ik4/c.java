package ik4;

import android.webkit.JavascriptInterface;

/* loaded from: classes6.dex */
public final class c extends vh4.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b uiComponent) {
        super(uiComponent);
        kotlin.jvm.internal.o.g(uiComponent, "uiComponent");
    }

    @Override // vh4.j
    public boolean d() {
        return com.tencent.mm.app.x.INSTANCE.f51246n;
    }

    @JavascriptInterface
    public final String handleJSCall(String str) {
        String strC;
        vh4.j jVar = this.f381851b;
        if (jVar != null && (strC = jVar.c(str)) != null) {
            return strC;
        }
        String string = f().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
