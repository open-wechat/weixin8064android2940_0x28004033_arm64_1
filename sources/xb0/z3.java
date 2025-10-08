package xb0;

import android.content.Context;
import com.tencent.mm.sdk.event.IListener;
import wq4.yx6;

@cv4.b
/* loaded from: classes.dex */
public final class z3 extends bv4.w implements yb0.h3 {
    public String aa(String str) {
        yx6 yx6VarE;
        if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
            synchronized (com.tencent.mm.plugin.webview.ui.tools.media.b1.class) {
                if (com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l == null) {
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var = new com.tencent.mm.plugin.webview.ui.tools.media.b1(context, null);
                    com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l = b1Var;
                    IListener iListener = b1Var.f175694f;
                    if (iListener != null) {
                        iListener.alive();
                    }
                }
            }
        }
        com.tencent.mm.plugin.webview.ui.tools.media.b1 b1Var2 = com.tencent.mm.plugin.webview.ui.tools.media.b1.f175688l;
        if (b1Var2 == null || (yx6VarE = b1Var2.e(str)) == null) {
            return null;
        }
        return yx6VarE.f415616f;
    }
}
