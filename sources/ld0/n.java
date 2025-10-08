package ld0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import bd0.r;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f297528a;

    /* renamed from: b, reason: collision with root package name */
    public final int f297529b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f297530c;

    /* renamed from: d, reason: collision with root package name */
    public HandlerThread f297531d;

    /* renamed from: e, reason: collision with root package name */
    public a f297532e;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f297534g;

    /* renamed from: f, reason: collision with root package name */
    public int f297533f = -1;

    /* renamed from: h, reason: collision with root package name */
    public final b0 f297535h = u2.a(null, 1, null);

    public n(int i16, int i17) {
        this.f297528a = i16;
        this.f297529b = i17;
        HandlerThread handlerThreadG = r.f14420a.g("PreRenderSurface_GL");
        handlerThreadG.start();
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = looperMyLooper != null ? new Handler(looperMyLooper) : null;
        this.f297530c = handler;
        this.f297531d = handlerThreadG;
        m mVar = new m(this);
        if (handler != null) {
            handler.post(new l(mVar));
        }
        i iVar = new i(this);
        Handler handler2 = this.f297530c;
        if (handler2 != null) {
            handler2.post(new l(iVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ld0.j
            if (r0 == 0) goto L13
            r0 = r5
            ld0.j r0 = (ld0.j) r0
            int r1 = r0.f297524g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f297524g = r1
            goto L18
        L13:
            ld0.j r0 = new ld0.j
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f297522e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f297524g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f297521d
            ld0.n r0 = (ld0.n) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.b0 r5 = r4.f297535h
            r0.f297521d = r4
            r0.f297524g = r3
            kotlinx.coroutines.b3 r5 = (kotlinx.coroutines.b3) r5
            java.lang.Object r5 = r5.S(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            android.graphics.SurfaceTexture r5 = r0.f297534g
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ld0.n.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
