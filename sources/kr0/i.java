package kr0;

import com.tencent.maas.camstudio.MJCDNDownloadRequest;
import com.tencent.maas.camstudio.MJCDNUploadRequest;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import jr0.z7;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q2;

/* loaded from: classes6.dex */
public final class i implements com.tencent.maas.camstudio.i {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f293732a;

    /* renamed from: b, reason: collision with root package name */
    public volatile q2 f293733b;

    /* renamed from: c, reason: collision with root package name */
    public volatile q2 f293734c;

    public i(WeakReference weakReference) {
        o.g(weakReference, "weakReference");
        this.f293732a = weakReference;
    }

    @Override // com.tencent.maas.camstudio.i
    public void a(String taskKey) {
        o.g(taskKey, "taskKey");
        m2.j("MicroMsg.ShootComposingCorePlugin-CDNBridgeServiceListener", "AIGC onCancelUpload: taskKey = ".concat(taskKey), null);
    }

    @Override // com.tencent.maas.camstudio.i
    public void b(MJCDNDownloadRequest request) {
        o.g(request, "request");
        z7 z7Var = (z7) this.f293732a.get();
        if (z7Var == null) {
            return;
        }
        this.f293734c = l.d(z7Var.I, null, null, new g(request, z7Var, null), 3, null);
    }

    @Override // com.tencent.maas.camstudio.i
    public void c(MJCDNUploadRequest request) {
        o.g(request, "request");
        m2.j("MicroMsg.ShootComposingCorePlugin-CDNBridgeServiceListener", "AIGC onBeginUpload: ", null);
        z7 z7Var = (z7) this.f293732a.get();
        if (z7Var == null) {
            return;
        }
        this.f293733b = l.d(z7Var.I, null, null, new h(request, z7Var, null), 3, null);
    }

    @Override // com.tencent.maas.camstudio.i
    public void d(String taskKey) {
        o.g(taskKey, "taskKey");
        m2.j("MicroMsg.ShootComposingCorePlugin-CDNBridgeServiceListener", "AIGC onCancelDownload: taskKey = ".concat(taskKey), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kr0.f
            if (r0 == 0) goto L13
            r0 = r7
            kr0.f r0 = (kr0.f) r0
            int r1 = r0.f293725g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293725g = r1
            goto L18
        L13:
            kr0.f r0 = new kr0.f
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f293723e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293725g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.f293722d
            kr0.i r2 = (kr0.i) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.q2 r7 = r6.f293733b
            if (r7 == 0) goto L4e
            r0.f293722d = r6
            r0.f293725g = r5
            java.lang.Object r7 = kotlinx.coroutines.u2.d(r7, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            r2 = r6
        L4f:
            kotlinx.coroutines.q2 r7 = r2.f293734c
            if (r7 == 0) goto L5f
            r2 = 0
            r0.f293722d = r2
            r0.f293725g = r4
            java.lang.Object r7 = kotlinx.coroutines.u2.d(r7, r0)
            if (r7 != r1) goto L5f
            return r1
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kr0.i.e(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
