package ww;

import java.util.concurrent.CopyOnWriteArraySet;

@cv4.b
/* loaded from: classes7.dex */
public final class j1 extends bv4.w implements sn0.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f417704d = new CopyOnWriteArraySet();

    /* JADX WARN: Removed duplicated region for block: B:16:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.i8 aa(java.lang.String r16, long r17, java.lang.Boolean r19) {
        /*
            r15 = this;
            r0 = r16
            r1 = r17
            com.tencent.mm.storage.i8 r3 = new com.tencent.mm.storage.i8
            r3.<init>()
            java.lang.Class<r53.i3> r4 = r53.i3.class
            wg0.a r5 = rg0.j1.s(r4)
            r53.i3 r5 = (r53.i3) r5
            com.tencent.mm.plugin.messenger.foundation.u1 r5 = (com.tencent.mm.plugin.messenger.foundation.u1) r5
            com.tencent.mm.storage.k8 r5 = r5.Ka()
            xu4.a0 r6 = r5.f183579r
            wg0.a r4 = rg0.j1.s(r4)
            r53.i3 r4 = (r53.i3) r4
            com.tencent.mm.plugin.messenger.foundation.u1 r4 = (com.tencent.mm.plugin.messenger.foundation.u1) r4
            com.tencent.mm.storage.k8 r4 = r4.Ka()
            java.lang.String r7 = r4.sa(r1)
            r8 = 0
            java.lang.String r9 = "msgId=?"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ""
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String[] r10 = new java.lang.String[]{r4}
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 2
            android.database.Cursor r4 = r6.k(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r5 = "query(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            boolean r5 = r4.moveToFirst()
            if (r5 == 0) goto L54
            r3.convertFrom(r4)
        L54:
            r4.close()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r5 = r19
            boolean r4 = kotlin.jvm.internal.o.b(r5, r4)
            if (r4 == 0) goto Ldb
            sn0.f0 r4 = sn0.g0.U0
            boolean r5 = r4.d()
            if (r5 == 0) goto Ldb
            long r5 = r3.getMsgId()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto Ldb
            java.lang.String r5 = r3.V0()
            boolean r5 = kotlin.jvm.internal.o.b(r5, r0)
            if (r5 != 0) goto Ldb
            java.lang.String r5 = "talker-ignore"
            boolean r5 = kotlin.jvm.internal.o.b(r0, r5)
            if (r5 != 0) goto Ldb
            java.lang.Throwable r5 = new java.lang.Throwable
            r5.<init>()
            java.lang.String r4 = r4.p(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "found different msgId:"
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r1 = ", createTime:"
            r5.append(r1)
            long r1 = r3.getCreateTime()
            r5.append(r1)
            java.lang.String r1 = " talker["
            r5.append(r1)
            java.lang.String r1 = r3.V0()
            r5.append(r1)
            java.lang.String r1 = " -> "
            r5.append(r1)
            r5.append(r0)
            java.lang.String r1 = "], stack: "
            r5.append(r1)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            r2 = 0
            java.lang.String r5 = "MicroMsg.MsgFeatureService"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r2)
            rd5.u0 r1 = rd5.t0.f344539d
            ww.i1 r2 = new ww.i1
            r5 = r15
            r2.<init>(r4, r15, r3, r0)
            java.lang.String r0 = "msg_talker_error_report"
            rd5.t0 r1 = (rd5.t0) r1
            r1.h(r2, r0)
            goto Ldc
        Ldb:
            r5 = r15
        Ldc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ww.j1.aa(java.lang.String, long, java.lang.Boolean):com.tencent.mm.storage.i8");
    }
}
