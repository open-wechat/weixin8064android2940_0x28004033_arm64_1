package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import wq4.n8;

/* loaded from: classes6.dex */
public final class r0 {
    /* JADX WARN: Removed duplicated region for block: B:45:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.n8 a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(r7)
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89025a
            com.tencent.mm.sdk.platformtools.y3 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89028d
            java.lang.Object r1 = r1.d(r0)
            com.tencent.mm.sdk.platformtools.r4 r1 = (com.tencent.mm.sdk.platformtools.r4) r1
            r2 = 0
            if (r1 == 0) goto L47
            boolean r3 = r1.f(r0)
            if (r3 == 0) goto L47
            byte[] r1 = r1.j(r0)
            if (r1 == 0) goto L47
            int r3 = r1.length
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L2a
            r3 = r4
            goto L2b
        L2a:
            r3 = r5
        L2b:
            r3 = r3 ^ r4
            if (r3 == 0) goto L47
            java.lang.Class<wq4.n8> r3 = wq4.n8.class
            java.lang.Object r3 = r3.newInstance()     // Catch: java.lang.Exception -> L3d
            r4 = r3
            com.tencent.mm.protobuf.f r4 = (com.tencent.mm.protobuf.f) r4     // Catch: java.lang.Exception -> L3d
            r4.parseFrom(r1)     // Catch: java.lang.Exception -> L3d
            com.tencent.mm.protobuf.f r3 = (com.tencent.mm.protobuf.f) r3     // Catch: java.lang.Exception -> L3d
            goto L48
        L3d:
            r1 = move-exception
            java.lang.String r3 = "decode ProtoBuffer"
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.String r5 = "MultiProcessMMKV.decodeProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r5, r1, r3, r4)
        L47:
            r3 = r2
        L48:
            wq4.n8 r3 = (wq4.n8) r3
            java.lang.String r1 = "MicroMsg.Preload.BizAppMsgContextCache"
            if (r3 == 0) goto L6c
            r3.f405470d = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r4 = "found:"
            r7.<init>(r4)
            r7.append(r0)
            java.lang.String r0 = " last modify:"
            r7.append(r0)
            int r0 = r3.f405474h
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            return r3
        L6c:
            java.lang.String r7 = "not found:"
            java.lang.String r7 = r7.concat(r0)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.r0.a(java.lang.String):wq4.n8");
    }

    public final boolean b(String url, int i16) {
        boolean zB;
        kotlin.jvm.internal.o.g(url, "url");
        n8 n8VarA = a(url);
        boolean z16 = false;
        if (n8VarA == null) {
            return false;
        }
        p1 p1Var = p1.f89025a;
        int iJ = p1Var.j(n8VarA.f405481r);
        if (iJ != -1) {
            i16 = iJ;
        }
        if (p1Var.f(n8VarA, i16)) {
            if (g0.a().getBoolean("preload_data_noexpire", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.BizAppMsgContextCache", "checkValid: debug to expire", null);
            } else {
                String Url = n8VarA.f405470d;
                kotlin.jvm.internal.o.f(Url, "Url");
                String strL = d.l(Url);
                r4 r4Var = (r4) p1.f89028d.d(strL);
                if (r4Var != null) {
                    zB = b4.b(r4Var.getLong(strL, 0L), n8VarA.f405472f * 1000);
                } else {
                    zB = true;
                }
                if (zB) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.BizAppMsgContextCache", "checkValid: expire for " + n8VarA.f405472f, null);
                }
            }
            z16 = true;
        }
        if (!z16) {
            d.k(url);
        }
        return z16;
    }

    public final void c(String url, n8 n8Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(url, "url");
        if (n8Var != null) {
            String str = n8Var.f405471e;
            if (!(str == null || wk5.n0.K(str))) {
                String strK = d.k(url);
                String str2 = n8Var.f405471e;
                try {
                    n8 n8Var2 = new n8();
                    n8Var2.parseFrom(n8Var.toByteArray());
                    n8Var2.f405471e = null;
                    byte[] byteArray = n8Var2.toByteArray();
                    r4 r4Var = (r4) p1.f89028d.i();
                    r4Var.D(strK, byteArray);
                    com.tencent.mm.sdk.platformtools.j3 j3Var = p1.f89029e;
                    String contentId = d.d(url);
                    kotlin.jvm.internal.o.g(j3Var, "<this>");
                    kotlin.jvm.internal.o.g(contentId, "contentId");
                    r6 r6VarF = d.f((r6) j3Var.i(), contentId);
                    d.b(r6VarF);
                    kotlin.jvm.internal.o.d(str2);
                    Charset charset = wk5.c.f393260a;
                    kotlin.jvm.internal.o.g(charset, "charset");
                    byte[] bytes = str2.getBytes(charset);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    s6.c(r6VarF, bytes);
                    s.c(r4Var, d.l(url));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Preload.BizAppMsgContextCache", e16, "save " + strK, new Object[0]);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Preload.BizAppMsgContextCache", "saveInfo " + strK + " last modify:" + Integer.valueOf(n8Var.f405474h), null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Preload.BizAppMsgContextCache", "save fail, appMsgContext is null", null);
    }
}
