package w64;

import android.content.Context;
import java.util.HashSet;
import kotlinx.coroutines.q2;
import y64.f0;

/* loaded from: classes4.dex */
public final class g extends f0 {
    public float A;

    /* renamed from: r, reason: collision with root package name */
    public q2 f389409r;

    /* renamed from: s, reason: collision with root package name */
    public final HashSet f389410s;

    /* renamed from: t, reason: collision with root package name */
    public final HashSet f389411t;

    /* renamed from: u, reason: collision with root package name */
    public final HashSet f389412u;

    /* renamed from: v, reason: collision with root package name */
    public final HashSet f389413v;

    /* renamed from: w, reason: collision with root package name */
    public final HashSet f389414w;

    /* renamed from: x, reason: collision with root package name */
    public final HashSet f389415x;

    /* renamed from: y, reason: collision with root package name */
    public long f389416y;

    /* renamed from: z, reason: collision with root package name */
    public long f389417z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f389410s = new HashSet();
        this.f389411t = new HashSet();
        this.f389412u = new HashSet();
        this.f389413v = new HashSet();
        this.f389414w = new HashSet();
        this.f389415x = new HashSet();
        this.f389416y = -1L;
        this.f389417z = -1L;
        this.A = 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof w64.f
            if (r0 == 0) goto L13
            r0 = r7
            w64.f r0 = (w64.f) r0
            int r1 = r0.f389408h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f389408h = r1
            goto L18
        L13:
            w64.f r0 = new w64.f
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f389406f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f389408h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r1 = r0.f389405e
            java.lang.Object r0 = r0.f389404d
            w64.g r0 = (w64.g) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            long r4 = java.lang.System.currentTimeMillis()
            kotlinx.coroutines.q2 r7 = r6.f389409r
            if (r7 == 0) goto L53
            r0.f389404d = r6
            r0.f389405e = r4
            r0.f389408h = r3
            kotlinx.coroutines.b3 r7 = (kotlinx.coroutines.b3) r7
            java.lang.Object r7 = r7.S(r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            r0 = r6
            r1 = r4
        L51:
            r4 = r1
            goto L54
        L53:
            r0 = r6
        L54:
            r7 = 0
            r0.f389409r = r7
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "waitResetFinish cost:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "MicroMsg.FlexiblePlayer"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r7)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w64.g.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // y64.f0, com.tencent.thumbplayer.api.ITPPlayer
    public void release() {
        super.release();
        this.f389410s.clear();
        this.f389411t.clear();
        this.f389412u.clear();
        this.f389413v.clear();
    }

    @Override // y64.f0, com.tencent.thumbplayer.api.ITPPlayer
    public void setPlaySpeedRatio(float f16) {
        this.A = f16;
        super.setPlaySpeedRatio(f16);
    }

    @Override // y64.f0, com.tencent.thumbplayer.api.ITPPlayer
    public void stop() {
        super.stop();
        this.f389410s.clear();
        this.f389411t.clear();
        this.f389412u.clear();
        this.f389413v.clear();
        this.A = 1.0f;
    }
}
