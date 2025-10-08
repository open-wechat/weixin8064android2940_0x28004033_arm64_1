package qy;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String name) {
        super(name);
        o.g(name, "name");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    @Override // jy.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(np.a r12, gf5.x5 r13, jy.c r14) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "jumpInfo"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.o.g(r14, r0)
            gf5.v5 r13 = r13.e()
            java.lang.String r0 = "ECS_O.NativeHandler.ChattingGiftEntry"
            r1 = 0
            if (r13 == 0) goto Lc6
            com.tencent.mm.protobuf.g r13 = r13.b()
            if (r13 == 0) goto Lc6
            gf5.z5 r2 = new gf5.z5
            r2.<init>()
            byte[] r13 = r13.g()
            gf5.z5 r13 = r2.parseFrom(r13)
            boolean r2 = r13 instanceof gf5.z5
            if (r2 == 0) goto L30
            goto L31
        L30:
            r13 = r1
        L31:
            oh5.f0 r2 = oh5.f0.f319900a
            if (r13 == 0) goto Lb8
            boolean[] r3 = r13.f246564e
            r4 = 1
            boolean r3 = r3[r4]
            if (r3 == 0) goto L3f
            gf5.s4 r13 = r13.f246563d
            goto L44
        L3f:
            gf5.s4 r13 = new gf5.s4
            r13.<init>()
        L44:
            if (r13 == 0) goto Lb8
            java.util.LinkedList r13 = r13.f244156d
            if (r13 == 0) goto Lb8
            int r3 = r13.size()
            r5 = 0
            if (r3 <= 0) goto L53
            r3 = r4
            goto L54
        L53:
            r3 = r5
        L54:
            if (r3 == 0) goto L57
            goto L58
        L57:
            r13 = r1
        L58:
            if (r13 == 0) goto Lb8
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "hy: show bottom sheet with "
            r3.<init>(r6)
            int r6 = r13.size()
            r3.append(r6)
            java.lang.String r6 = " items"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r1)
            com.tencent.mm.ui.widget.dialog.i1 r3 = new com.tencent.mm.ui.widget.dialog.i1
            android.content.Context r6 = r12.f313045a
            r3.<init>(r6, r4, r5)
            qy.a r4 = new qy.a
            r4.<init>(r13)
            r3.f198461i = r4
            org.json.JSONObject r4 = r12.a()
            qy.c r5 = new qy.c
            r5.<init>(r13, r12, r4)
            r3.f198469q = r5
            r3.u()
            java.lang.Class<lq1.v> r12 = lq1.v.class
            bv4.m r12 = bv4.n0.c(r12)
            lq1.v r12 = (lq1.v) r12
            java.lang.String r6 = "send_gift_actionsheet"
            java.lang.String r7 = "view_exp"
            if (r4 == 0) goto La7
            qy.d r13 = qy.d.f340895d
            java.util.Map r13 = zs4.b.e(r4, r13)
            goto La9
        La7:
            ph5.q0 r13 = ph5.q0.f327432d
        La9:
            r8 = r13
            r9 = 12
            r10 = 0
            r5 = r12
            kq1.a r5 = (kq1.a) r5
            r5.gc(r6, r7, r8, r9, r10)
            r14.c()
            r12 = r2
            goto Lb9
        Lb8:
            r12 = r1
        Lb9:
            if (r12 != 0) goto Lc7
            java.lang.String r12 = "hy: no action sheet params"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r1)
            java.lang.String r12 = "no action sheet params"
            r14.b(r12)
            goto Lc7
        Lc6:
            r2 = r1
        Lc7:
            if (r2 != 0) goto Ld3
            java.lang.String r12 = "hy: no server param"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r12, r1)
            java.lang.String r12 = "no server params"
            r14.b(r12)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qy.e.b(np.a, gf5.x5, jy.c):void");
    }
}
