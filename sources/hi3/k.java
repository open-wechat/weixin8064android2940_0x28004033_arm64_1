package hi3;

import com.tencent.maas.analytics.MJAssetInfoStatistics;
import java.util.List;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import zk5.w;
import zk5.z;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static MJAssetInfoStatistics f261944b;

    /* renamed from: c, reason: collision with root package name */
    public static w f261945c;

    /* renamed from: d, reason: collision with root package name */
    public static q2 f261946d;

    /* renamed from: e, reason: collision with root package name */
    public static q2 f261947e;

    /* renamed from: a, reason: collision with root package name */
    public static final k f261943a = new k();

    /* renamed from: f, reason: collision with root package name */
    public static x0 f261948f = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(hi3.k r4, kotlin.coroutines.Continuation r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof hi3.j
            if (r0 == 0) goto L16
            r0 = r5
            hi3.j r0 = (hi3.j) r0
            int r1 = r0.f261942f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f261942f = r1
            goto L1b
        L16:
            hi3.j r0 = new hi3.j
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r4 = r0.f261940d
            uh5.a r5 = uh5.a.f373049d
            int r1 = r0.f261942f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L56
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.q2 r4 = hi3.k.f261947e
            if (r4 != 0) goto L3c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L64
        L3c:
            boolean r4 = r4.a()
            if (r4 != r2) goto L44
            r4 = r2
            goto L45
        L44:
            r4 = 0
        L45:
            if (r4 == 0) goto L56
            kotlinx.coroutines.q2 r4 = hi3.k.f261947e
            if (r4 == 0) goto L56
            r0.f261942f = r2
            kotlinx.coroutines.b3 r4 = (kotlinx.coroutines.b3) r4
            java.lang.Object r4 = r4.S(r0)
            if (r4 != r5) goto L56
            goto L64
        L56:
            kotlinx.coroutines.q2 r4 = hi3.k.f261946d
            if (r4 == 0) goto L62
            com.tencent.maas.analytics.MJAssetInfoStatistics r4 = hi3.k.f261944b
            if (r4 != 0) goto L5f
            goto L62
        L5f:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L64
        L62:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
        L64:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: hi3.k.a(hi3.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(List mediaFilePaths, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(mediaFilePaths, "mediaFilePaths");
        mediaFilePaths.toString();
        if (mediaFilePaths.isEmpty()) {
            return;
        }
        c(new a(mediaFilePaths, i16, z16));
    }

    public final void c(di5.a aVar) {
        synchronized (this) {
            if (f261946d == null) {
                if (!y0.h(f261948f)) {
                    f261948f = y0.a(p1.f293214a.plus(r3.a(null, 1, null)));
                }
                if (f261945c == null) {
                    f261945c = z.a(Integer.MAX_VALUE, null, null, 6, null);
                }
                f261946d = kotlinx.coroutines.l.d(f261948f, null, null, new c(null), 3, null);
                f261947e = kotlinx.coroutines.l.d(f261948f, null, null, new d(null), 3, null);
            }
        }
        w wVar = f261945c;
        if (wVar != null) {
            wVar.g(new b(aVar, null));
        }
    }

    public final synchronized void d() {
        if (f261946d == null) {
            return;
        }
        w wVar = f261945c;
        if (wVar != null) {
            wVar.g(new e(null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof hi3.h
            if (r0 == 0) goto L13
            r0 = r8
            hi3.h r0 = (hi3.h) r0
            int r1 = r0.f261937g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f261937g = r1
            goto L18
        L13:
            hi3.h r0 = new hi3.h
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f261935e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f261937g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)
            goto L63
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            java.lang.Object r2 = r0.f261934d
            zk5.w r2 = (zk5.w) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            r2 = 6
            zk5.w r2 = zk5.z.a(r8, r5, r5, r2, r5)
            zk5.w r8 = hi3.k.f261945c
            if (r8 == 0) goto L58
            hi3.i r6 = new hi3.i
            r6.<init>(r2, r5)
            r0.f261934d = r2
            r0.f261937g = r4
            java.lang.Object r8 = r8.p(r6, r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            r0.f261934d = r5
            r0.f261937g = r3
            java.lang.Object r8 = r2.n(r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: hi3.k.e(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
