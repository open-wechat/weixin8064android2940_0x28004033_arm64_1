package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes6.dex */
public abstract class pc {
    public static final void a(String str, MJError mJError, Continuation continuation, long j16) {
        if (j16 == -1) {
            j16 = System.currentTimeMillis();
        }
        ms0.b bVar = ms0.b.f306467a;
        if (mJError == null) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            bVar.c(str, System.currentTimeMillis() - j16, ms0.a.f306466b);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        ms0.b.b(bVar, str, mJError, System.currentTimeMillis() - j16, 0, 8, null);
    }

    public static final kotlinx.coroutines.flow.j b(String funcName, di5.p block, di5.l onCancel, boolean z16) {
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(block, "block");
        kotlin.jvm.internal.o.g(onCancel, "onCancel");
        return new kotlinx.coroutines.flow.d(new bc(block, funcName, z16, onCancel, null), th5.m.f364638d, -2, zk5.u.SUSPEND);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.Map c(com.tencent.mm.protobuf.f r9) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.Class r0 = r9.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            kotlin.jvm.internal.o.d(r0)
            int r2 = r0.length
            r3 = 0
        L17:
            if (r3 >= r2) goto L72
            r4 = r0[r3]
            r5 = 1
            r4.setAccessible(r5)
            java.lang.String r5 = r4.getName()
            java.lang.Object r6 = r4.get(r9)
            if (r6 == 0) goto L69
            java.lang.Class r4 = r4.getClass()
            ki5.d r4 = kotlin.jvm.internal.i0.a(r4)
            java.util.List r4 = r4.a()
            r7 = 0
            if (r4 == 0) goto L47
            java.lang.Object r4 = ph5.n0.X(r4)
            ki5.w r4 = (ki5.w) r4
            if (r4 == 0) goto L47
            ni5.w3 r4 = (ni5.w3) r4
            ki5.e r4 = r4.i()
            goto L48
        L47:
            r4 = r7
        L48:
            java.lang.Class<com.tencent.mm.protobuf.f> r8 = com.tencent.mm.protobuf.f.class
            ki5.d r8 = kotlin.jvm.internal.i0.a(r8)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r8)
            if (r4 == 0) goto L69
            kotlin.jvm.internal.o.d(r5)
            boolean r4 = r6 instanceof com.tencent.mm.protobuf.f
            if (r4 == 0) goto L5e
            com.tencent.mm.protobuf.f r6 = (com.tencent.mm.protobuf.f) r6
            goto L5f
        L5e:
            r6 = r7
        L5f:
            if (r6 == 0) goto L65
            java.util.Map r7 = c(r6)
        L65:
            r1.put(r5, r7)
            goto L6f
        L69:
            kotlin.jvm.internal.o.d(r5)
            r1.put(r5, r6)
        L6f:
            int r3 = r3 + 1
            goto L17
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.pc.c(com.tencent.mm.protobuf.f):java.util.Map");
    }

    public static final Object d(String str, di5.l lVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        long jCurrentTimeMillis = System.currentTimeMillis();
        MJError mJError = (MJError) lVar.invoke(new gc(nVar, str, jCurrentTimeMillis));
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            ms0.b.b(ms0.b.f306467a, str, mJError, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final Object e(String str, di5.l lVar, Continuation continuation) throws JSONException {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        long jCurrentTimeMillis = System.currentTimeMillis();
        MJError mJError = (MJError) lVar.invoke(new hc(str, nVar, jCurrentTimeMillis));
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            ms0.b.b(ms0.b.f306467a, str, mJError, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final Object f(String str, di5.l lVar, Continuation continuation) throws JSONException {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        long jCurrentTimeMillis = System.currentTimeMillis();
        MJError mJError = (MJError) lVar.invoke(new nc(str, nVar, jCurrentTimeMillis));
        if (mJError != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            ms0.b.b(ms0.b.f306467a, str, mJError, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static final boolean g(String funcName, int i16, di5.a block) throws JSONException {
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        MJError mJError = (MJError) block.invoke();
        ms0.b bVar = ms0.b.f306467a;
        if (mJError == null) {
            bVar.c(funcName, System.currentTimeMillis() - jCurrentTimeMillis, i16);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", funcName + " call error: " + mJError.f29625ec + ' ' + mJError.message, new Throwable());
        bVar.a(funcName, mJError, System.currentTimeMillis() - jCurrentTimeMillis, i16);
        return false;
    }

    public static final Object h(String str, di5.l lVar, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objInvoke = lVar.invoke(new oc(str, nVar, jCurrentTimeMillis));
        if (objInvoke != null) {
            MJError mJError = objInvoke instanceof MJError ? (MJError) objInvoke : null;
            if (objInvoke instanceof MJAsyncTaskInfo) {
                mJError = ((MJAsyncTaskInfo) objInvoke).f29555a;
            }
            MJError mJError2 = mJError;
            if (mJError2 != null) {
                com.tencent.mm.sdk.platformtools.m2.e("MaasFuncUtils", str + " call error : " + mJError2.f29625ec + ' ' + mJError2.message, new Throwable());
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
                ms0.b.b(ms0.b.f306467a, str, mJError2, System.currentTimeMillis() - jCurrentTimeMillis, 0, 8, null);
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public static void i(String funcName, long j16, MJError mJError, boolean z16, int i16, int i17, Object obj) {
        MJError mJError2 = (i17 & 4) != 0 ? null : mJError;
        boolean z17 = (i17 & 8) != 0 ? false : z16;
        int i18 = (i17 & 16) != 0 ? ms0.a.f306466b : i16;
        kotlin.jvm.internal.o.g(funcName, "funcName");
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        ms0.b bVar = ms0.b.f306467a;
        if (z17) {
            bVar.e(100, funcName, "cancel", jCurrentTimeMillis, i18);
        } else if (mJError2 == null) {
            bVar.c(funcName, jCurrentTimeMillis, i18);
        } else {
            bVar.a(funcName, mJError2, jCurrentTimeMillis, i18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String j(java.util.Map r8, int r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        Lb:
            if (r1 >= r9) goto L15
            java.lang.String r2 = " "
            r0.append(r2)
            int r1 = r1 + 1
            goto Lb
        L15:
            java.lang.String r9 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.o.f(r9, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "\n"
            r2.<init>(r3)
            r2.append(r9)
            r4 = 123(0x7b, float:1.72E-43)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L3f:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lab
            java.lang.Object r2 = r8.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getValue()
            boolean r5 = r4 instanceof java.util.Map
            if (r5 == 0) goto L57
            r5 = r4
            java.util.Map r5 = (java.util.Map) r5
            goto L58
        L57:
            r5 = 0
        L58:
            if (r5 == 0) goto L7c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r9)
            java.lang.Object r7 = r2.getKey()
            r6.append(r7)
            java.lang.String r7 = " = "
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            int r6 = r6.length()
            java.lang.String r5 = j(r5, r6)
            if (r5 != 0) goto L80
        L7c:
            java.lang.String r5 = java.lang.String.valueOf(r4)
        L80:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "\n\t"
            r4.<init>(r6)
            r4.append(r9)
            r6 = 91
            r4.append(r6)
            java.lang.Object r2 = r2.getKey()
            r4.append(r2)
            java.lang.String r2 = "] = "
            r4.append(r2)
            r4.append(r5)
            r2 = 44
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r1.append(r2)
            goto L3f
        Lab:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r3)
            r8.append(r9)
            r9 = 125(0x7d, float:1.75E-43)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            kotlin.jvm.internal.o.f(r8, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.pc.j(java.util.Map, int):java.lang.String");
    }
}
