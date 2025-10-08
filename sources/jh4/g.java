package jh4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import ph5.z;

/* loaded from: classes6.dex */
public final class g extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f280080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String tagName) {
        super("console", new f());
        kotlin.jvm.internal.o.g(tagName, "tagName");
        this.f280080d = tagName;
    }

    @JavascriptInterface
    public final void error(Object... objects) {
        kotlin.jvm.internal.o.g(objects, "objects");
        m2.e(this.f280077c, "JsError[" + this.f280080d + "]:" + z.Y(objects, ",", null, null, 0, null, null, 62, null), null);
    }

    @JavascriptInterface
    public final void info(Object... objects) {
        kotlin.jvm.internal.o.g(objects, "objects");
        m2.j(this.f280077c, "JsInfo[" + this.f280080d + "]:" + z.Y(objects, ",", null, null, 0, null, null, 62, null), null);
    }

    @JavascriptInterface
    public final void log(Object... objects) throws IOException {
        kotlin.jvm.internal.o.g(objects, "objects");
        if (m2.g() < 1) {
            z.Y(objects, ",", null, null, 0, null, null, 62, null);
        }
    }

    @JavascriptInterface
    public final void warn(Object... objects) {
        kotlin.jvm.internal.o.g(objects, "objects");
        m2.s(this.f280077c, "JsInfo[" + this.f280080d + "]:" + z.Y(objects, ",", null, null, 0, null, null, 62, null), null);
    }
}
