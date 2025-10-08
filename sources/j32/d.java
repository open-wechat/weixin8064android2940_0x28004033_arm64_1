package j32;

import androidx.lifecycle.y;
import iq1.l;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

/* loaded from: classes2.dex */
public final class d extends l {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(di5.a initTask, q2 q2Var, y yVar, int i16, i iVar) {
        q2 q2Var2 = (i16 & 2) != 0 ? null : q2Var;
        y yVar2 = (i16 & 4) != 0 ? null : yVar;
        o.g(initTask, "initTask");
        super(initTask, q2Var2, yVar2, null, 8, null);
    }

    @Override // iq1.l
    public jq1.d a() {
        return new b((String) c());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // iq1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object i(boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof j32.c
            if (r2 == 0) goto L17
            r2 = r1
            j32.c r2 = (j32.c) r2
            int r3 = r2.f276520h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f276520h = r3
            goto L1c
        L17:
            j32.c r2 = new j32.c
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f276518f
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f276520h
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L41
            if (r4 == r6) goto L36
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r1)
            goto L77
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L36:
            boolean r4 = r2.f276517e
            java.lang.Object r6 = r2.f276516d
            j32.d r6 = (j32.d) r6
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r4
            goto L54
        L41:
            kotlin.ResultKt.throwOnFailure(r1)
            r2.f276516d = r0
            r1 = r18
            r2.f276517e = r1
            r2.f276520h = r6
            java.lang.Object r4 = r0.l(r2)
            if (r4 != r3) goto L53
            return r3
        L53:
            r6 = r0
        L54:
            fk2.p1 r7 = fk2.p1.f230543a
            iq1.m r4 = r6.b()
            g32.d3 r4 = (g32.d3) r4
            int r8 = r4.f235402d
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 60
            r16 = 0
            fk2.p1.o(r7, r8, r9, r10, r11, r12, r14, r15, r16)
            r4 = 0
            r2.f276516d = r4
            r2.f276520h = r5
            java.lang.Object r1 = iq1.l.k(r6, r1, r2)
            if (r1 != r3) goto L77
            return r3
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j32.d.i(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
