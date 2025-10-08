package rj;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public abstract class x {
    public static String a(r6 r6Var, boolean z16, String str) throws Throwable {
        w6.U(r6Var.t(), str);
        if (z16) {
            if (r6Var.w()) {
                w6.f(r6Var.t());
            } else {
                w6.h(r6Var.t());
            }
        }
        return str;
    }
}
