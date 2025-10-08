package kotlinx.coroutines;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class h {
    public static final Object a(Collection collection, Continuation continuation) {
        if (collection.isEmpty()) {
            return ph5.p0.f327427d;
        }
        Object[] array = collection.toArray(new e1[0]);
        if (array != null) {
            return new e((e1[]) array).a(continuation);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final Object b(e1[] e1VarArr, Continuation continuation) {
        return e1VarArr.length == 0 ? ph5.p0.f327427d : new e(e1VarArr).a(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(java.util.Collection r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof kotlinx.coroutines.g
            if (r0 == 0) goto L13
            r0 = r5
            kotlinx.coroutines.g r0 = (kotlinx.coroutines.g) r0
            int r1 = r0.f293121f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293121f = r1
            goto L18
        L13:
            kotlinx.coroutines.g r0 = new kotlinx.coroutines.g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f293120e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293121f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.f293119d
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L55
            java.lang.Object r5 = r4.next()
            kotlinx.coroutines.q2 r5 = (kotlinx.coroutines.q2) r5
            r0.f293119d = r4
            r0.f293121f = r3
            kotlinx.coroutines.b3 r5 = (kotlinx.coroutines.b3) r5
            java.lang.Object r5 = r5.S(r0)
            if (r5 != r1) goto L3c
            return r1
        L55:
            oh5.f0 r4 = oh5.f0.f319900a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.h.c(java.util.Collection, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(kotlinx.coroutines.q2[] r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.f
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.f r0 = (kotlinx.coroutines.f) r0
            int r1 = r0.f292834h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f292834h = r1
            goto L18
        L13:
            kotlinx.coroutines.f r0 = new kotlinx.coroutines.f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f292833g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f292834h
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f292832f
            int r2 = r0.f292831e
            java.lang.Object r4 = r0.f292830d
            kotlinx.coroutines.q2[] r4 = (kotlinx.coroutines.q2[]) r4
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r4
            goto L55
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L40:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.f292830d = r7
            r0.f292831e = r2
            r0.f292832f = r6
            r0.f292834h = r3
            kotlinx.coroutines.b3 r4 = (kotlinx.coroutines.b3) r4
            java.lang.Object r4 = r4.S(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L40
        L57:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.h.d(kotlinx.coroutines.q2[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
