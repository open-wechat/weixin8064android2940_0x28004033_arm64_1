package y62;

import android.os.Bundle;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class ko implements g62.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f431127d;

    public ko(to toVar) {
        this.f431127d = toVar;
    }

    @Override // g62.h
    public void f() {
        to toVar = this.f431127d;
        ld2.u.p(toVar, null, null, new jo(toVar, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g62.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object l(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof y62.ho
            if (r0 == 0) goto L13
            r0 = r7
            y62.ho r0 = (y62.ho) r0
            int r1 = r0.f430839f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f430839f = r1
            goto L18
        L13:
            y62.ho r0 = new y62.ho
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f430837d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f430839f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f430839f = r5
            if (r3 != r1) goto L40
            return r1
        L40:
            r0.f430839f = r4
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = kotlinx.coroutines.j1.b(r4, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ko.l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // g62.h
    public void o(Bundle bundle) {
        to toVar = this.f431127d;
        MMPAGView mMPAGViewP3 = toVar.P3();
        if (mMPAGViewP3 != null) {
            mMPAGViewP3.setProgress(1.0d);
        }
        toVar.V3();
    }
}
