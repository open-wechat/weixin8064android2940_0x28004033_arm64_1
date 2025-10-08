package sl0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357164d;

    /* renamed from: e */
    public /* synthetic */ Object f357165e;

    /* renamed from: f */
    public final /* synthetic */ q f357166f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f357166f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f357166f, continuation);
        nVar.f357165e = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f357164d
            r2 = 1
            sl0.q r3 = r6.f357166f
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.f357165e
            kotlinx.coroutines.x0 r0 = (kotlinx.coroutines.x0) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L34
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.f357165e
            kotlinx.coroutines.x0 r7 = (kotlinx.coroutines.x0) r7
            kotlinx.coroutines.q2 r1 = r3.f357172t
            if (r1 == 0) goto L35
            r6.f357165e = r7
            r6.f357164d = r2
            kotlinx.coroutines.b3 r1 = (kotlinx.coroutines.b3) r1
            java.lang.Object r1 = r1.S(r6)
            if (r1 != r0) goto L33
            return r0
        L33:
            r0 = r7
        L34:
            r7 = r0
        L35:
            java.lang.String r0 = "MicroMsg.Camera.CameraKit"
            java.lang.String r1 = "exec camerakit release"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            kotlinx.coroutines.x0 r0 = r3.f357161n
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r7 = " release."
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r1 = 2
            kotlinx.coroutines.y0.d(r0, r7, r4, r1, r4)
            android.os.HandlerThread r7 = r3.f357160m
            r7.quitSafely()
            ql0.x r7 = r3.k()
            cm0.s r7 = (cm0.s) r7
            r7.getClass()
            cm0.r r0 = new cm0.r
            r0.<init>(r7, r4)
            r7.l(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "destroyGLEnv hash:"
            r0.<init>(r1)
            int r1 = r7.hashCode()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.Camera.GLEnvBuilder"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r4)
            android.os.Handler r0 = r7.f337968f
            if (r0 == 0) goto L88
            r0.removeCallbacksAndMessages(r4)
        L88:
            ql0.h r0 = new ql0.h
            r0.<init>(r7, r4)
            r7.l(r0)
            android.hardware.display.DisplayManager r7 = r3.f357101i
            r7.unregisterDisplayListener(r3)
            rl0.c r7 = rl0.c.f346827a
            r7 = 0
            rl0.c.f346831e = r7
            dm0.a r0 = dm0.a.f214982a
            int r1 = r3.f357096d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "markExit sessionId:"
            r3.<init>(r5)
            r3.append(r1)
            java.lang.String r5 = " contain:"
            r3.append(r5)
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r5 = r0.a(r1)
            if (r5 == 0) goto Lb4
            goto Lb5
        Lb4:
            r2 = r7
        Lb5:
            r3.append(r2)
            java.lang.String r7 = " size:"
            r3.append(r7)
            android.util.SparseArray r7 = dm0.a.f214983b
            int r2 = r7.size()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "MicroMsg.CameraKitReport"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct r0 = r0.a(r1)
            if (r0 == 0) goto Le7
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r0.f52849o
            long r2 = r2 - r4
            r0.f52857w = r2
            long r2 = java.lang.System.currentTimeMillis()
            r0.f52850p = r2
            r0.k()
        Le7:
            r7.remove(r1)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: sl0.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
