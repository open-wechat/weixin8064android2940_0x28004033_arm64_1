package l92;

import kotlin.jvm.internal.o;
import xd2.p;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a */
    public p f296806a;

    /* renamed from: b */
    public h f296807b;

    public a(p pVar, h layoutInfo) {
        o.g(layoutInfo, "layoutInfo");
        this.f296806a = pVar;
        this.f296807b = layoutInfo;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 l92.a, still in use, count: 2, list:
          (r1v0 l92.a) from 0x006a: MOVE (r41v0 l92.a) = (r1v0 l92.a)
          (r1v0 l92.a) from 0x0024: MOVE (r41v2 l92.a) = (r1v0 l92.a)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final l92.a a() {
        /*
            r42 = this;
            r0 = r42
            l92.a r1 = new l92.a
            xd2.p r2 = r0.f296806a
            if (r2 == 0) goto L6a
            xd2.p r40 = new xd2.p
            r3 = r40
            java.lang.String r4 = r2.f422719a
            java.lang.String r5 = r2.f422720b
            java.lang.String r6 = r2.f422721c
            java.lang.String r7 = r2.f422722d
            int r8 = r2.f422723e
            java.lang.String r9 = r2.f422724f
            com.tencent.mm.protobuf.g r10 = r2.f422725g
            boolean r11 = r2.f422726h
            int r12 = r2.f422727i
            com.tencent.mm.protocal.protobuf.FinderAuthInfo r13 = r2.f422728j
            java.lang.String r14 = r2.f422729k
            int r15 = r2.f422730l
            r41 = r1
            int r1 = r2.f422731m
            r16 = r1
            boolean r1 = r2.f422732n
            r17 = r1
            java.lang.String r1 = r2.f422733o
            r18 = r1
            boolean r1 = r2.f422734p
            r19 = r1
            long r0 = r2.f422735q
            r20 = r0
            wq4.th1 r0 = r2.f422736r
            r22 = r0
            boolean r0 = r2.f422737s
            r23 = r0
            java.lang.Boolean r0 = r2.f422738t
            r24 = r0
            wq4.iz3 r0 = r2.f422739u
            r25 = r0
            int r0 = r2.f422740v
            r26 = r0
            int r0 = r2.f422741w
            r27 = r0
            r28 = 0
            r29 = 0
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r38 = 2139095040(0x7f800000, float:Infinity)
            r39 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r32, r33, r34, r36, r37, r38, r39)
            goto L6e
        L6a:
            r41 = r1
            r40 = 0
        L6e:
            r1 = r42
            r0 = r40
            l92.h r2 = r1.f296807b
            l92.h r2 = r2.a()
            r3 = r41
            r3.<init>(r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: l92.a.a():l92.a");
    }

    public final String b() {
        String str;
        p pVar = this.f296806a;
        return (pVar == null || (str = pVar.f422719a) == null) ? "" : str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f296806a, aVar.f296806a) && o.b(this.f296807b, aVar.f296807b);
    }

    public int hashCode() {
        p pVar = this.f296806a;
        return ((pVar == null ? 0 : pVar.hashCode()) * 31) + this.f296807b.hashCode();
    }

    public String toString() {
        return "sdkUserId: " + b() + " layoutInfo: " + this.f296807b;
    }
}
