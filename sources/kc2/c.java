package kc2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import oa0.q;
import y64.f0;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final y64.c f288378a;

    public c() {
        q qVar = (q) n0.c(q.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f288378a = ((na0.q) qVar).aa(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof kc2.a
            if (r0 == 0) goto L13
            r0 = r10
            kc2.a r0 = (kc2.a) r0
            int r1 = r0.f288373i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288373i = r1
            goto L18
        L13:
            kc2.a r0 = new kc2.a
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f288371g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f288373i
            r3 = 0
            java.lang.String r4 = ", "
            java.lang.String r5 = "Finder.FinderLiveBgmPlayer"
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 != r6) goto L3a
            java.lang.Object r9 = r0.f288370f
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r1 = r0.f288369e
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f288368d
            kc2.c r0 = (kc2.c) r0
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r1
            goto L9a
        L3a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 0
            java.lang.String r10 = com.tencent.mm.vfs.w6.i(r9, r10)
            y64.c r2 = r8.f288378a
            r7 = r2
            y64.f0 r7 = (y64.f0) r7
            r7.setDataSource(r10)
            r0.f288368d = r8
            r0.f288369e = r9
            r0.f288370f = r10
            r0.f288373i = r6
            kotlinx.coroutines.r r7 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r7.<init>(r0, r6)
            r7.j()
            us4.n r0 = new us4.n
            r0.<init>(r7)
            kc2.b r6 = new kc2.b
            r6.<init>(r8, r9, r10, r0)
            r0 = r2
            y64.f0 r0 = (y64.f0) r0
            r0.setOnPreparedListener(r6)
            y64.f0 r2 = (y64.f0) r2
            r2.prepareAsync()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "prepareAsync "
            r0.<init>(r2)
            r0.append(r9)
            r0.append(r4)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r3)
            java.lang.Object r0 = r7.i()
            if (r0 != r1) goto L99
            return r1
        L99:
            r0 = r8
        L9a:
            r0.getClass()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "prepare "
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r4)
            r0.append(r10)
            java.lang.String r9 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r9, r3)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kc2.c.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        m2.j("Finder.FinderLiveBgmPlayer", "release", null);
        ((f0) this.f288378a).release();
    }

    public final void c() {
        m2.j("Finder.FinderLiveBgmPlayer", "stop", null);
        ((f0) this.f288378a).stop();
    }
}
