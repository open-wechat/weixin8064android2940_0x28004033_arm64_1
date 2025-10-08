package te2;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a */
    public static final l0 f363972a = new l0();

    /* JADX WARN: Removed duplicated region for block: B:62:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(te2.l0 r12, android.content.Context r13, wq4.ur1 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.l0.a(te2.l0, android.content.Context, wq4.ur1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0098 -> B:52:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(te2.l0 r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof te2.c0
            if (r0 == 0) goto L16
            r0 = r11
            te2.c0 r0 = (te2.c0) r0
            int r1 = r0.f363883h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f363883h = r1
            goto L1b
        L16:
            te2.c0 r0 = new te2.c0
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.f363881f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f363883h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r9 = r0.f363880e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.f363879d
            te2.l0 r10 = (te2.l0) r10
            kotlin.ResultKt.throwOnFailure(r11)
        L34:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L4f
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            java.lang.Object r9 = r0.f363880e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.f363879d
            te2.l0 r10 = (te2.l0) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5f
        L4c:
            kotlin.ResultKt.throwOnFailure(r11)
        L4f:
            r0.f363879d = r9
            r0.f363880e = r10
            r0.f363883h = r4
            java.lang.Object r11 = r9.d(r10, r0)
            if (r11 != r1) goto L5c
            goto La1
        L5c:
            r8 = r10
            r10 = r9
            r9 = r8
        L5f:
            wq4.eh1 r11 = (wq4.eh1) r11
            java.lang.String r2 = "FinderLiveLotteryGiftCreate"
            r5 = 0
            if (r11 == 0) goto L9b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "checkBillStatus, bill status = "
            r6.<init>(r7)
            int r7 = r11.getInteger(r4)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r6, r5)
            int r2 = r11.getInteger(r4)
            if (r2 == 0) goto L88
            if (r2 == r4) goto L86
            if (r2 == r3) goto L86
            goto La0
        L86:
            r1 = r11
            goto La1
        L88:
            r2 = 4
            int r11 = r11.getInteger(r2)
            long r5 = (long) r11
            r0.f363879d = r10
            r0.f363880e = r9
            r0.f363883h = r3
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r5, r0)
            if (r11 != r1) goto L34
            goto La1
        L9b:
            java.lang.String r9 = "pollResultAndCreateLottery fail!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r9, r5)
        La0:
            r1 = r5
        La1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.l0.b(te2.l0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int c(Integer num, int i16, List list) {
        int i17;
        if (list == null || list.isEmpty()) {
            i17 = 0;
        } else {
            Iterator it = list.iterator();
            float f16 = 0.0f;
            while (it.hasNext()) {
                f16 += ((t2) it.next()).f364072d.getFloat(9) * r3.f364071c.getInteger(1);
            }
            i17 = (int) f16;
        }
        if (num != null && num.intValue() == 1) {
            return i17;
        }
        if (num != null && num.intValue() == 0) {
            return i17 * i16;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.l0.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(android.content.Context r19, wq4.ur1 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te2.l0.e(android.content.Context, wq4.ur1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
