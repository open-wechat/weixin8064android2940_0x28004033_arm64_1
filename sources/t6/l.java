package t6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* loaded from: classes12.dex */
public final class l extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final x6.b f361700a;

    /* renamed from: b, reason: collision with root package name */
    public final l6.c f361701b;

    /* renamed from: c, reason: collision with root package name */
    public final k6.g f361702c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(x6.b target, l6.c referenceCounter, k6.g eventListener, z6.k kVar) {
        super(null);
        kotlin.jvm.internal.o.g(target, "target");
        kotlin.jvm.internal.o.g(referenceCounter, "referenceCounter");
        kotlin.jvm.internal.o.g(eventListener, "eventListener");
        this.f361700a = target;
        this.f361701b = referenceCounter;
        this.f361702c = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // t6.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(v6.f r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof t6.j
            if (r0 == 0) goto L13
            r0 = r9
            t6.j r0 = (t6.j) r0
            int r1 = r0.f361694h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f361694h = r1
            goto L18
        L13:
            t6.j r0 = new t6.j
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f361692f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f361694h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.f361691e
            k6.g r8 = (k6.g) r8
            java.lang.Object r0 = r0.f361690d
            v6.f r0 = (v6.f) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L70
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            v6.j r9 = r8.f379149b
            y6.e r2 = r9.f379196q
            int r4 = y6.e.f430138a
            y6.d r4 = y6.d.f430137b
            x6.b r5 = r7.f361700a
            android.graphics.drawable.Drawable r6 = r8.f379148a
            if (r2 != r4) goto L4c
            r5.c(r6)
            goto L77
        L4c:
            boolean r4 = r5 instanceof y6.f
            if (r4 != 0) goto L58
            v6.d r8 = r9.G
            y6.e r8 = r8.f379140e
            r5.c(r6)
            goto L77
        L58:
            k6.g r4 = r7.f361702c
            k6.d r4 = (k6.d) r4
            r4.b(r9)
            y6.f r5 = (y6.f) r5
            r0.f361690d = r8
            r0.f361691e = r4
            r0.f361694h = r3
            java.lang.Object r9 = r2.a(r5, r8, r0)
            if (r9 != r1) goto L6e
            return r1
        L6e:
            r0 = r8
            r8 = r4
        L70:
            v6.j r9 = r0.f379149b
            k6.d r8 = (k6.d) r8
            r8.a(r9)
        L77:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.l.b(v6.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // t6.b0
    public x6.b c() {
        return this.f361700a;
    }

    @Override // t6.b0
    public void d(Drawable drawable, Bitmap bitmap) {
        if (bitmap != null) {
            this.f361701b.a(bitmap, false);
        }
        this.f361700a.b(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // t6.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(v6.q r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof t6.k
            if (r0 == 0) goto L13
            r0 = r9
            t6.k r0 = (t6.k) r0
            int r1 = r0.f361699h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f361699h = r1
            goto L18
        L13:
            t6.k r0 = new t6.k
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f361697f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f361699h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r8 = r0.f361696e
            k6.g r8 = (k6.g) r8
            java.lang.Object r0 = r0.f361695d
            v6.q r0 = (v6.q) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8c
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            android.graphics.drawable.Drawable r9 = r8.a()
            boolean r2 = r9 instanceof android.graphics.drawable.BitmapDrawable
            r4 = 0
            if (r2 == 0) goto L46
            android.graphics.drawable.BitmapDrawable r9 = (android.graphics.drawable.BitmapDrawable) r9
            goto L47
        L46:
            r9 = r4
        L47:
            if (r9 != 0) goto L4a
            goto L4e
        L4a:
            android.graphics.Bitmap r4 = r9.getBitmap()
        L4e:
            if (r4 == 0) goto L56
            r9 = 0
            l6.c r2 = r7.f361701b
            r2.a(r4, r9)
        L56:
            v6.j r9 = r8.f379215b
            y6.e r2 = r9.f379196q
            int r4 = y6.e.f430138a
            y6.d r4 = y6.d.f430137b
            x6.b r5 = r7.f361700a
            android.graphics.drawable.Drawable r6 = r8.f379214a
            if (r2 != r4) goto L68
            r5.a(r6)
            goto L93
        L68:
            boolean r4 = r5 instanceof y6.f
            if (r4 != 0) goto L74
            v6.d r8 = r9.G
            y6.e r8 = r8.f379140e
            r5.a(r6)
            goto L93
        L74:
            k6.g r4 = r7.f361702c
            k6.d r4 = (k6.d) r4
            r4.b(r9)
            y6.f r5 = (y6.f) r5
            r0.f361695d = r8
            r0.f361696e = r4
            r0.f361699h = r3
            java.lang.Object r9 = r2.a(r5, r8, r0)
            if (r9 != r1) goto L8a
            return r1
        L8a:
            r0 = r8
            r8 = r4
        L8c:
            v6.j r9 = r0.f379215b
            k6.d r8 = (k6.d) r8
            r8.a(r9)
        L93:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.l.e(v6.q, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
