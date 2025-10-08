package y62;

import wq4.rk1;

/* loaded from: classes.dex */
public final class j4 implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final rk1 f430961d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f430962e;

    public j4(rk1 gestureInfo) {
        kotlin.jvm.internal.o.g(gestureInfo, "gestureInfo");
        this.f430961d = gestureInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof y62.i4
            if (r0 == 0) goto L13
            r0 = r8
            y62.i4 r0 = (y62.i4) r0
            int r1 = r0.f430882g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f430882g = r1
            goto L18
        L13:
            y62.i4 r0 = new y62.i4
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f430880e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f430882g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f430879d
            y62.j4 r0 = (y62.j4) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            h82.x r8 = h82.x.f259883a
            r0.f430879d = r7
            r0.f430882g = r3
            wq4.rk1 r2 = r7.f430961d
            java.lang.Object r8 = r8.d(r2, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            r0 = r7
        L46:
            h82.b r8 = (h82.b) r8
            java.lang.String r1 = ""
            if (r8 == 0) goto L50
            java.lang.String r2 = r8.f259813a
            if (r2 != 0) goto L51
        L50:
            r2 = r1
        L51:
            boolean r3 = com.tencent.mm.ui.oj.C()
            if (r3 == 0) goto L5e
            if (r8 == 0) goto L66
            java.lang.String r8 = r8.f259814b
            if (r8 != 0) goto L65
            goto L66
        L5e:
            if (r8 == 0) goto L66
            java.lang.String r8 = r8.f259815c
            if (r8 != 0) goto L65
            goto L66
        L65:
            r1 = r8
        L66:
            boolean r8 = r0.f430962e
            r3 = 0
            r4 = 0
            java.lang.String r5 = "getImagePath "
            java.lang.String r6 = "Finder.GestureEffectAnchorSettingController"
            wq4.rk1 r0 = r0.f430961d
            if (r8 == 0) goto L8e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            int r0 = r0.getInteger(r4)
            r8.append(r0)
            java.lang.String r0 = " enablePath:"
            r8.append(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r3)
            return r2
        L8e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            int r0 = r0.getInteger(r4)
            r8.append(r0)
            java.lang.String r0 = " disablePath:"
            r8.append(r0)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r8, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.j4.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f430961d.getInteger(0);
    }

    @Override // c75.c
    public int h() {
        return j4.class.hashCode();
    }
}
