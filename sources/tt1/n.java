package tt1;

import android.util.Size;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes13.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f366964a;

    /* renamed from: b, reason: collision with root package name */
    public final g f366965b;

    /* renamed from: c, reason: collision with root package name */
    public int f366966c;

    /* renamed from: d, reason: collision with root package name */
    public final i2 f366967d;

    public n(String path, g gVar) {
        o.g(path, "path");
        this.f366964a = path;
        this.f366965b = gVar;
        this.f366967d = h3.a(new Size(0, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(tt1.n r17, java.lang.String r18, java.lang.String r19, android.util.Size r20, android.graphics.Rect r21, android.util.Range r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tt1.n.a(tt1.n, java.lang.String, java.lang.String, android.util.Size, android.graphics.Rect, android.util.Range, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof tt1.h
            if (r0 == 0) goto L13
            r0 = r6
            tt1.h r0 = (tt1.h) r0
            int r1 = r0.f366944g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f366944g = r1
            goto L18
        L13:
            tt1.h r0 = new tt1.h
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f366942e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f366944g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f366941d
            tt1.n r0 = (tt1.n) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            tt1.i r2 = new tt1.i
            r2.<init>(r5, r3)
            r0.f366941d = r5
            r0.f366944g = r4
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r2, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            r0 = r5
        L4a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "video metadata parsed"
            r6.<init>(r1)
            java.lang.String r1 = r0.f366964a
            r6.append(r1)
            java.lang.String r1 = ", resolution: "
            r6.append(r1)
            kotlinx.coroutines.flow.i2 r1 = r0.f366967d
            kotlinx.coroutines.flow.g3 r1 = (kotlinx.coroutines.flow.g3) r1
            java.lang.Object r1 = r1.getValue()
            r6.append(r1)
            java.lang.String r1 = ", duration: "
            r6.append(r1)
            int r0 = r0.f366966c
            r6.append(r0)
            java.lang.String r0 = "ms"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.String r0 = "MicroMsg.EmoticonCustomCreatePreprocessLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r3)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tt1.n.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tt1.n.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
