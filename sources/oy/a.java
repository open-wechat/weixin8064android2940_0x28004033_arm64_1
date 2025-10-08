package oy;

import bv4.n0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import et1.j;
import et1.k;
import gf5.v4;
import gf5.v5;
import gf5.x5;
import jy.c;
import kotlin.jvm.internal.o;
import oh5.f0;
import sj1.v;
import urgen.ur_E2DE.UR_B83C;

/* loaded from: classes7.dex */
public final class a extends ny.a {

    /* renamed from: c, reason: collision with root package name */
    public final j f323076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
        int i16 = k.f223822d;
        this.f323076c = (j) UR_B83C.UR_21C5(180000L);
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        f0 f0Var;
        g gVarB;
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        try {
            v5 v5VarE = jumpInfo.e();
            if (v5VarE == null || (gVarB = v5VarE.b()) == null) {
                f0Var = null;
            } else {
                v4 from = new v4().parseFrom(gVarB.g());
                StringBuilder sb6 = new StringBuilder("open article: ");
                sb6.append(from.f245247r[9] ? from.f245244o : "");
                sb6.append(", url: ");
                sb6.append(from.getUrl());
                m2.j("ECS_O.NativeHandler.openArticle", sb6.toString(), null);
                ((gu.a) ((v) n0.c(v.class))).aa(from, context.a(), context.f313045a);
                callback.c();
                f0Var = f0.f319900a;
            }
            if (f0Var == null) {
                m2.e("ECS_O.NativeHandler.openArticle", "open article failed, nativeInfo.params is null", null);
                callback.b("nativeInfo.params is null");
            }
        } catch (Exception e16) {
            m2.n("ECS_O.NativeHandler.openArticle", e16, "open article failed", new Object[0]);
            callback.b("open article failed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    @Override // ny.a, jy.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(np.a r6, gf5.x5 r7, gf5.g6 r8, jy.c r9) {
        /*
            r5 = this;
            java.lang.String r8 = "ECS_O.NativeHandler.openArticle"
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r6 = "jumpInfo"
            kotlin.jvm.internal.o.g(r7, r6)
            java.lang.String r6 = "callback"
            kotlin.jvm.internal.o.g(r9, r6)
            r6 = 0
            gf5.v5 r7 = r7.e()     // Catch: java.lang.Exception -> L76
            r0 = 0
            if (r7 == 0) goto L68
            com.tencent.mm.protobuf.g r7 = r7.b()     // Catch: java.lang.Exception -> L76
            if (r7 == 0) goto L68
            gf5.v4 r1 = new gf5.v4     // Catch: java.lang.Exception -> L76
            r1.<init>()     // Catch: java.lang.Exception -> L76
            byte[] r7 = r7.g()     // Catch: java.lang.Exception -> L76
            gf5.v4 r7 = r1.parseFrom(r7)     // Catch: java.lang.Exception -> L76
            et1.j r1 = r5.f323076c     // Catch: java.lang.Exception -> L76
            if (r1 == 0) goto L45
            kotlin.jvm.internal.o.d(r7)     // Catch: java.lang.Exception -> L76
            java.lang.String r2 = iy.b.a(r7)     // Catch: java.lang.Exception -> L76
            et1.k r1 = (et1.k) r1     // Catch: java.lang.Exception -> L76
            long r3 = r1.getCppPointer()     // Catch: java.lang.Exception -> L76
            boolean r1 = urgen.ur_E2DE.UR_B83C.UR_B590(r3, r2)     // Catch: java.lang.Exception -> L76
            r2 = 1
            if (r1 != r2) goto L45
            goto L46
        L45:
            r2 = r6
        L46:
            if (r2 != 0) goto L4c
            r9.c()     // Catch: java.lang.Exception -> L76
            return
        L4c:
            java.lang.Class<sj1.u> r1 = sj1.u.class
            wg0.a r1 = rg0.j1.s(r1)     // Catch: java.lang.Exception -> L76
            sj1.u r1 = (sj1.u) r1     // Catch: java.lang.Exception -> L76
            java.lang.String r2 = r7.getUrl()     // Catch: java.lang.Exception -> L76
            int r7 = r7.f245241i     // Catch: java.lang.Exception -> L76
            java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L76
            rj1.f0 r1 = (rj1.f0) r1     // Catch: java.lang.Exception -> L76
            r4 = 2
            r1.d(r2, r7, r4, r3)     // Catch: java.lang.Exception -> L76
            r9.c()     // Catch: java.lang.Exception -> L76
            oh5.f0 r7 = oh5.f0.f319900a     // Catch: java.lang.Exception -> L76
            goto L69
        L68:
            r7 = r0
        L69:
            if (r7 != 0) goto L81
            java.lang.String r7 = "preload article failed, nativeInfo.params is null"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r7, r0)     // Catch: java.lang.Exception -> L76
            java.lang.String r7 = "nativeInfo.params is null"
            r9.b(r7)     // Catch: java.lang.Exception -> L76
            goto L81
        L76:
            r7 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r0 = "preload article failed"
            com.tencent.mm.sdk.platformtools.m2.n(r8, r7, r0, r6)
            r9.b(r0)
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oy.a.c(np.a, gf5.x5, gf5.g6, jy.c):void");
    }
}
