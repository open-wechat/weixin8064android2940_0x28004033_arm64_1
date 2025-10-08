package kr0;

import androidx.lifecycle.j0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class e implements com.tencent.maas.camstudio.a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f293717a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f293718b;

    /* renamed from: c, reason: collision with root package name */
    public volatile q2 f293719c;

    /* renamed from: d, reason: collision with root package name */
    public volatile q2 f293720d;

    /* renamed from: e, reason: collision with root package name */
    public volatile q2 f293721e;

    public e(WeakReference weakReference, j0 aigcTaskInfo) {
        o.g(weakReference, "weakReference");
        o.g(aigcTaskInfo, "aigcTaskInfo");
        this.f293717a = weakReference;
        this.f293718b = aigcTaskInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof kr0.a
            if (r0 == 0) goto L13
            r0 = r8
            kr0.a r0 = (kr0.a) r0
            int r1 = r0.f293705g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293705g = r1
            goto L18
        L13:
            kr0.a r0 = new kr0.a
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f293703e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293705g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7b
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            java.lang.Object r2 = r0.f293702d
            kr0.e r2 = (kr0.e) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L3f:
            java.lang.Object r2 = r0.f293702d
            kr0.e r2 = (kr0.e) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.q2 r8 = r7.f293719c
            if (r8 == 0) goto L59
            r0.f293702d = r7
            r0.f293705g = r6
            java.lang.Object r8 = kotlinx.coroutines.u2.d(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r2 = r7
        L5a:
            kotlinx.coroutines.q2 r8 = r2.f293720d
            if (r8 == 0) goto L69
            r0.f293702d = r2
            r0.f293705g = r5
            java.lang.Object r8 = kotlinx.coroutines.u2.d(r8, r0)
            if (r8 != r1) goto L69
            return r1
        L69:
            kotlinx.coroutines.q2 r8 = r2.f293721e
            if (r8 == 0) goto L7b
            r2 = 0
            r0.f293702d = r2
            r0.f293705g = r4
            kotlinx.coroutines.b3 r8 = (kotlinx.coroutines.b3) r8
            java.lang.Object r8 = r8.S(r0)
            if (r8 != r1) goto L7b
            return r1
        L7b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kr0.e.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
