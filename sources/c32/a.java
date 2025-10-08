package c32;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f19365d;

    /* renamed from: e */
    public final /* synthetic */ boolean f19366e;

    /* renamed from: f */
    public final /* synthetic */ long f19367f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(WeakReference weakReference, boolean z16, long j16) {
        super(0);
        this.f19365d = weakReference;
        this.f19366e = z16;
        this.f19367f = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002a A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:29:0x000b, B:31:0x000f, B:33:0x001b, B:35:0x001f, B:40:0x002a), top: B:46:0x000b }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r5 = this;
            java.lang.ref.WeakReference r0 = r5.f19365d
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto Lb
            goto L43
        Lb:
            boolean r1 = r5.f19366e     // Catch: java.lang.Exception -> L2e
            if (r1 == 0) goto L43
            c32.b r1 = c32.b.f19368a     // Catch: java.lang.Exception -> L2e
            long r2 = r5.f19367f     // Catch: java.lang.Exception -> L2e
            ni0.a r4 = ni0.b.T1     // Catch: java.lang.Exception -> L2e
            ni0.b r2 = r4.c(r2)     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L27
            vh0.p r2 = r2.D     // Catch: java.lang.Exception -> L2e
            if (r2 == 0) goto L27
            boolean r2 = r2.f()     // Catch: java.lang.Exception -> L2e
            r3 = 1
            if (r2 != r3) goto L27
            goto L28
        L27:
            r3 = 0
        L28:
            if (r3 != 0) goto L43
            c32.b.a(r1, r0)     // Catch: java.lang.Exception -> L2e
            goto L43
        L2e:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "fix exception "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.String r2 = "PhoneWindowLeakFixed"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
        L43:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c32.a.invoke():java.lang.Object");
    }
}
