package x0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c3 implements k2.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f418684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f418685e;

    public c3(boolean z16, d5 d5Var) {
        this.f418684d = z16;
        this.f418685e = d5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(long r3, long r5, kotlin.coroutines.Continuation r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof x0.b3
            if (r3 == 0) goto L13
            r3 = r7
            x0.b3 r3 = (x0.b3) r3
            int r4 = r3.f418668g
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f418668g = r4
            goto L18
        L13:
            x0.b3 r3 = new x0.b3
            r3.<init>(r2, r7)
        L18:
            java.lang.Object r4 = r3.f418666e
            uh5.a r7 = uh5.a.f373049d
            int r0 = r3.f418668g
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            long r5 = r3.f418665d
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4b
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r4 = r2.f418684d
            if (r4 == 0) goto L54
            j1.d5 r4 = r2.f418685e
            java.lang.Object r4 = r4.getValue()
            x0.m3 r4 = (x0.m3) r4
            r3.f418665d = r5
            r3.f418668g = r1
            java.lang.Object r4 = r4.b(r5, r3)
            if (r4 != r7) goto L4b
            return r7
        L4b:
            i3.w r4 = (i3.w) r4
            long r3 = r4.f266522a
            long r3 = i3.w.d(r5, r3)
            goto L58
        L54:
            int r3 = i3.w.f266521c
            long r3 = i3.w.f266520b
        L58:
            i3.w r5 = new i3.w
            r5.<init>(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.c3.a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k2.a
    public long b(long j16, long j17, int i16) {
        if (!this.f418684d) {
            return z1.e.f441007b;
        }
        m3 m3Var = (m3) this.f418685e.getValue();
        f3 f3Var = m3Var.f418870d;
        if (f3Var.b()) {
            return z1.e.f441007b;
        }
        float fD = m3Var.d(j17);
        boolean z16 = m3Var.f418868b;
        if (z16) {
            fD *= -1;
        }
        float fC = f3Var.c(fD);
        if (z16) {
            fC *= -1;
        }
        return m3Var.e(fC);
    }

    @Override // k2.a
    public Object c(long j16, Continuation continuation) {
        return new i3.w(i3.w.f266520b);
    }

    @Override // k2.a
    public long d(long j16, int i16) {
        return z1.e.f441007b;
    }
}
