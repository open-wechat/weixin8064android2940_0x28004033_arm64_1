package cd0;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f22950b;

    /* renamed from: a, reason: collision with root package name */
    public final Map f22951a = new LinkedHashMap();

    static {
        new e(null);
        f22950b = oh5.h.a(d.f22946d);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(android.content.Context r8, java.lang.String r9, java.lang.String r10, java.util.Map r11, kotlin.coroutines.Continuation r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof cd0.f
            if (r0 == 0) goto L13
            r0 = r12
            cd0.f r0 = (cd0.f) r0
            int r1 = r0.f22949f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22949f = r1
            goto L18
        L13:
            cd0.f r0 = new cd0.f
            r0.<init>(r7, r12)
        L18:
            r6 = r0
            java.lang.Object r12 = r6.f22947d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f22949f
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            kotlin.ResultKt.throwOnFailure(r12)
            goto L62
        L28:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            kotlin.ResultKt.throwOnFailure(r12)
            oh5.g r12 = cd0.g.f22950b
            oh5.n r12 = (oh5.n) r12
            java.lang.Object r12 = r12.getValue()
            cd0.g r12 = (cd0.g) r12
            r12.getClass()
            java.lang.String r1 = "plugin"
            kotlin.jvm.internal.o.g(r9, r1)
            java.util.Map r12 = r12.f22951a
            java.util.LinkedHashMap r12 = (java.util.LinkedHashMap) r12
            java.lang.Object r12 = r12.get(r9)
            r1 = r12
            cd0.h r1 = (cd0.h) r1
            if (r1 != 0) goto L55
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L55:
            r6.f22949f = r2
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r8 = r1.a(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L62
            return r0
        L62:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: cd0.g.a(android.content.Context, java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
