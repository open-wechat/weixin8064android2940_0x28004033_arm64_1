package vk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public abstract class a {
    public static void a(r6 r6Var) {
        if (r6Var == null) {
            return;
        }
        if (r6Var.w()) {
            for (r6 r6Var2 : r6Var.E()) {
                a(r6Var2);
            }
        }
        m2.j("MicroMsg.ABI64WebViewCompat", "delete isSuccessDelete: %s fileName: %s", Boolean.valueOf(r6Var.l()), r6Var.o());
    }
}
