package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.vfs.w6;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class e5 implements b {

    /* renamed from: a */
    public final /* synthetic */ g5 f135035a;

    public e5(g5 g5Var) {
        this.f135035a = g5Var;
    }

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.b
    public final void a(String str, int i16, int i17) throws JSONException {
        if (str != null && wk5.i0.l(str, ".temp", false)) {
            String strR = wk5.i0.r(str, ".temp", "", false);
            w6.x(str, strR);
            str = strR;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShareMediaToTimeline", "download video filePath: %s", str);
        g5 g5Var = this.f135035a;
        if (i16 != 0) {
            if (i16 != 2) {
                g5Var.f134947f.a("download video cancel");
                return;
            } else {
                g5Var.f134947f.a("download video fail");
                return;
            }
        }
        if (g5Var.f135057n.length() == 0) {
            kotlin.jvm.internal.o.d(str);
            g5Var.A(str, "");
        } else {
            kotlin.jvm.internal.o.d(str);
            g5Var.B(str);
        }
    }
}
