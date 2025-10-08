package com.tencent.mm.plugin.biz;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import wk5.n0;

/* loaded from: classes.dex */
public final class w implements oq4.k {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // oq4.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.content.Context r4, java.lang.String r5, android.content.Intent r6, int r7, com.tencent.mm.ui.o7 r8) {
        /*
            r3 = this;
            java.lang.String r7 = "context"
            kotlin.jvm.internal.o.g(r4, r7)
            java.lang.String r7 = "activity"
            kotlin.jvm.internal.o.g(r5, r7)
            r7 = 0
            if (r6 != 0) goto Le
            return r7
        Le:
            java.lang.String r8 = "webview"
            boolean r0 = wk5.i0.w(r5, r8, r7)
            r1 = 1
            if (r0 != 0) goto L22
            java.lang.String r0 = "brandservice"
            boolean r0 = wk5.i0.w(r5, r0, r7)
            if (r0 != 0) goto L22
        L20:
            r8 = r7
            goto L6b
        L22:
            boolean r8 = wk5.n0.y(r5, r8, r1)
            if (r8 == 0) goto L58
            java.lang.String r8 = "rawUrl"
            java.lang.String r8 = r6.getStringExtra(r8)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r0 == 0) goto L36
            goto L51
        L36:
            android.net.Uri r8 = android.net.Uri.parse(r8)
            java.lang.String r0 = r8.getHost()
            if (r0 == 0) goto L4e
            java.lang.String r8 = r8.getHost()
            java.lang.String r0 = "mp.weixin.qq.com"
            boolean r8 = kotlin.jvm.internal.o.b(r8, r0)
            if (r8 == 0) goto L4e
            r8 = r1
            goto L4f
        L4e:
            r8 = r7
        L4f:
            if (r8 != 0) goto L53
        L51:
            r8 = r7
            goto L54
        L53:
            r8 = r1
        L54:
            if (r8 == 0) goto L58
            r8 = r1
            goto L59
        L58:
            r8 = r7
        L59:
            if (r8 != 0) goto L5c
            goto L20
        L5c:
            java.lang.String r8 = "float_ball_key"
            java.lang.String r8 = r6.getStringExtra(r8)
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r8 = r8 ^ r1
            if (r8 == 0) goto L6a
            goto L20
        L6a:
            r8 = r1
        L6b:
            if (r8 != 0) goto L6e
            return r7
        L6e:
            boolean r8 = com.tencent.mm.sdk.platformtools.a3.q()
            if (r8 == 0) goto L9e
            boolean r8 = rg0.j1.a()
            if (r8 != 0) goto L7b
            return r7
        L7b:
            java.lang.Class<sj1.u> r8 = sj1.u.class
            wg0.a r0 = rg0.j1.s(r8)
            sj1.u r0 = (sj1.u) r0
            rj1.f0 r0 = (rj1.f0) r0
            boolean r0 = r0.p()
            if (r0 != 0) goto Lc0
            wg0.a r7 = rg0.j1.s(r8)
            sj1.u r7 = (sj1.u) r7
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            com.tencent.mm.plugin.biz.u r0 = new com.tencent.mm.plugin.biz.u
            r0.<init>(r4, r3, r5, r6)
            rj1.f0 r7 = (rj1.f0) r7
            r7.L(r8, r0)
            return r1
        L9e:
            java.lang.String r8 = com.tencent.mm.sdk.platformtools.z9.f182649a
            com.tencent.mm.ipcinvoker.type.IPCVoid r0 = com.tencent.mm.ipcinvoker.type.IPCVoid.f64407d
            java.lang.Class<com.tencent.mm.plugin.biz.t> r2 = com.tencent.mm.plugin.biz.t.class
            java.lang.Object r2 = com.tencent.mm.ipcinvoker.extension.l.b(r8, r0, r2)
            com.tencent.mm.ipcinvoker.type.IPCBoolean r2 = (com.tencent.mm.ipcinvoker.type.IPCBoolean) r2
            if (r2 == 0) goto Lb2
            boolean r2 = r2.f64400d
            if (r2 != 0) goto Lb2
            r2 = r1
            goto Lb3
        Lb2:
            r2 = r7
        Lb3:
            if (r2 == 0) goto Lc0
            com.tencent.mm.plugin.biz.v r7 = new com.tencent.mm.plugin.biz.v
            r7.<init>(r3, r4, r5, r6)
            java.lang.Class<com.tencent.mm.plugin.biz.s> r4 = com.tencent.mm.plugin.biz.s.class
            com.tencent.mm.ipcinvoker.extension.l.a(r8, r0, r4, r7)
            return r1
        Lc0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.biz.w.b(android.content.Context, java.lang.String, android.content.Intent, int, com.tencent.mm.ui.o7):boolean");
    }

    public final void f(Context context, String activity, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(intent, "intent");
        try {
            int I = n0.I(activity, ".", 0, false, 6, null);
            String strSubstring = activity.substring(0, I);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            String strSubstring2 = activity.substring(I);
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            oq4.l.j(context, strSubstring, strSubstring2, intent, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.PluginBizHelper", "reload webView fail! %s", e16.getMessage());
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
