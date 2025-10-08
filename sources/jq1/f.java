package jq1;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.e1;

/* loaded from: classes9.dex */
public class f extends d {

    /* renamed from: b, reason: collision with root package name */
    public Object f282108b;

    /* renamed from: c, reason: collision with root package name */
    public long f282109c;

    /* renamed from: d, reason: collision with root package name */
    public e1 f282110d;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object f(jq1.f r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof jq1.e
            if (r0 == 0) goto L13
            r0 = r5
            jq1.e r0 = (jq1.e) r0
            int r1 = r0.f282107g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f282107g = r1
            goto L18
        L13:
            jq1.e r0 = new jq1.e
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f282105e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f282107g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.f282104d
            jq1.f r4 = (jq1.f) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.e1 r5 = r4.f282110d
            if (r5 == 0) goto L47
            r0.f282104d = r4
            r0.f282107g = r3
            kotlinx.coroutines.b3 r5 = (kotlinx.coroutines.b3) r5
            java.lang.Object r5 = r5.S(r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            boolean r5 = r4.d()
            if (r5 == 0) goto L50
            java.lang.Object r4 = r4.f282108b
            goto L54
        L50:
            r4.a(r3)
            r4 = 0
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: jq1.f.f(jq1.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jq1.d
    public Object a(boolean z16) {
        Object obj = this.f282108b;
        if (z16 && obj != null) {
            o.d(obj);
            e(obj);
        }
        this.f282108b = null;
        return obj;
    }

    @Override // jq1.d
    public Object b(Continuation continuation) {
        return f(this, continuation);
    }

    @Override // jq1.d
    public void c(Object obj, long j16) {
        this.f282108b = obj;
        this.f282109c = j16;
    }

    public boolean d() {
        return true;
    }

    public void e(Object obj) {
    }
}
