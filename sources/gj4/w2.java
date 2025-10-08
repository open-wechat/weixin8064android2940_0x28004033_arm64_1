package gj4;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public abstract class w2 {
    public static final boolean a() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_debug, 0) != 1) {
            return false;
        }
        r4 r4VarH = r4.H("_webview_jsloader");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH.getBoolean("vconsole", false);
    }
}
