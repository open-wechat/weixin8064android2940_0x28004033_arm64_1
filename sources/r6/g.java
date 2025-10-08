package r6;

import android.content.Context;
import android.graphics.Bitmap;
import coil.size.Size;
import java.util.List;
import kotlin.jvm.internal.o;
import v6.j;
import v6.m;

/* loaded from: classes12.dex */
public final class g implements d {

    /* renamed from: a, reason: collision with root package name */
    public final j f342722a;

    /* renamed from: b, reason: collision with root package name */
    public final int f342723b;

    /* renamed from: c, reason: collision with root package name */
    public final List f342724c;

    /* renamed from: d, reason: collision with root package name */
    public final int f342725d;

    /* renamed from: e, reason: collision with root package name */
    public final j f342726e;

    /* renamed from: f, reason: collision with root package name */
    public final Size f342727f;

    /* renamed from: g, reason: collision with root package name */
    public final Bitmap f342728g;

    /* renamed from: h, reason: collision with root package name */
    public final k6.g f342729h;

    public g(j initialRequest, int i16, List interceptors, int i17, j request, Size size, Bitmap bitmap, k6.g eventListener) {
        o.g(initialRequest, "initialRequest");
        o.g(interceptors, "interceptors");
        o.g(request, "request");
        o.g(size, "size");
        o.g(eventListener, "eventListener");
        this.f342722a = initialRequest;
        this.f342723b = i16;
        this.f342724c = interceptors;
        this.f342725d = i17;
        this.f342726e = request;
        this.f342727f = size;
        this.f342728g = bitmap;
        this.f342729h = eventListener;
    }

    public final void a(j jVar, e eVar) {
        Context context = jVar.f379180a;
        j jVar2 = this.f342722a;
        if (!(context == jVar2.f379180a)) {
            throw new IllegalStateException(("Interceptor '" + eVar + "' cannot modify the request's context.").toString());
        }
        if (!(jVar.f379181b != m.f379210a)) {
            throw new IllegalStateException(("Interceptor '" + eVar + "' cannot set the request's data to null.").toString());
        }
        if (!(jVar.f379182c == jVar2.f379182c)) {
            throw new IllegalStateException(("Interceptor '" + eVar + "' cannot modify the request's target.").toString());
        }
        if (!(jVar.f379192m == jVar2.f379192m)) {
            throw new IllegalStateException(("Interceptor '" + eVar + "' cannot modify the request's lifecycle.").toString());
        }
        if (jVar.f379193n == jVar2.f379193n) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + eVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(v6.j r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r15 instanceof r6.f
            if (r0 == 0) goto L13
            r0 = r15
            r6.f r0 = (r6.f) r0
            int r1 = r0.f342721h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f342721h = r1
            goto L18
        L13:
            r6.f r0 = new r6.f
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f342719f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f342721h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r14 = r0.f342718e
            r6.e r14 = (r6.e) r14
            java.lang.Object r0 = r0.f342717d
            r6.g r0 = (r6.g) r0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L77
        L2f:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L37:
            kotlin.ResultKt.throwOnFailure(r15)
            java.util.List r15 = r13.f342724c
            int r2 = r13.f342725d
            if (r2 <= 0) goto L4b
            int r4 = r2 + (-1)
            java.lang.Object r4 = r15.get(r4)
            r6.e r4 = (r6.e) r4
            r13.a(r14, r4)
        L4b:
            java.lang.Object r15 = r15.get(r2)
            r6.e r15 = (r6.e) r15
            int r8 = r2 + 1
            coil.size.Size r10 = r13.f342727f
            r6.g r2 = new r6.g
            v6.j r5 = r13.f342722a
            int r6 = r13.f342723b
            java.util.List r7 = r13.f342724c
            android.graphics.Bitmap r11 = r13.f342728g
            k6.g r12 = r13.f342729h
            r4 = r2
            r9 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r0.f342717d = r13
            r0.f342718e = r15
            r0.f342721h = r3
            r14 = r15
            r6.c r14 = (r6.c) r14
            java.lang.Object r15 = r14.b(r2, r0)
            if (r15 != r1) goto L76
            return r1
        L76:
            r0 = r13
        L77:
            v6.l r15 = (v6.l) r15
            v6.j r1 = r15.b()
            r0.a(r1, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: r6.g.b(v6.j, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
