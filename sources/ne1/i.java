package ne1;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final a f310726a;

    public i(a invoker) {
        o.g(invoker, "invoker");
        this.f310726a = invoker;
    }

    @JavascriptInterface
    public final String invokeHandler(String str, String str2, int i16) {
        if (!o.b(str, "log")) {
            return this.f310726a.a(str, str2, i16);
        }
        m2.j("RichTextWebViewBridge", "log data:" + str2, null);
        return "";
    }
}
