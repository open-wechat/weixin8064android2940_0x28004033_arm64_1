package jh4;

import android.webkit.JavascriptInterface;

/* loaded from: classes6.dex */
public final class s extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t context) {
        super("wxMessage", context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @JavascriptInterface
    public final void postMessage(String message, String targetOrigin) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(targetOrigin, "targetOrigin");
        kh4.p pVar = (kh4.p) ((t) this.f280076b);
        pVar.getClass();
        ((lh4.y) pVar.f289544d).getClass();
    }
}
