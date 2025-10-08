package ji4;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f280259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f280260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j0 j0Var, boolean z16) {
        super(0);
        this.f280259d = j0Var;
        this.f280260e = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r9 = this;
            ji4.j0 r0 = r9.f280259d
            java.util.List r1 = r0.i()
            java.util.Iterator r2 = r1.iterator()
            r3 = 0
            r4 = r3
        Lc:
            boolean r5 = r2.hasNext()
            r6 = 1
            android.view.View r7 = r0.f280279d
            if (r5 == 0) goto L2e
            java.lang.Object r5 = r2.next()
            android.view.View r5 = (android.view.View) r5
            int r5 = r5.getLeft()
            int r8 = r7.getWidth()
            if (r5 <= r8) goto L27
            r5 = r6
            goto L28
        L27:
            r5 = r3
        L28:
            if (r5 == 0) goto L2b
            goto L2f
        L2b:
            int r4 = r4 + 1
            goto Lc
        L2e:
            r4 = -1
        L2f:
            int r2 = r1.size()
            if (r2 <= r6) goto L36
            goto L37
        L36:
            r6 = r2
        L37:
            if (r4 >= r6) goto L3a
            goto La7
        L3a:
            java.lang.Object r2 = r1.get(r4)
            android.view.View r2 = (android.view.View) r2
            int r3 = r4 + (-1)
            java.lang.Object r1 = r1.get(r3)
            android.view.View r1 = (android.view.View) r1
            int r5 = r7.getWidth()
            int r6 = r1.getLeft()
            int r5 = r5 - r6
            int r6 = r1.getRight()
            int r8 = r7.getWidth()
            int r6 = r6 - r8
            float r5 = (float) r5
            float r8 = r0.k()
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 < 0) goto L6d
            float r5 = (float) r6
            float r6 = r0.k()
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 < 0) goto L6d
            goto La7
        L6d:
            int r2 = r2.getLeft()
            float r2 = (float) r2
            float r5 = r0.k()
            float r2 = r2 + r5
            int r5 = r7.getWidth()
            float r5 = (float) r5
            float r2 = r2 - r5
            float r4 = (float) r4
            float r2 = r2 / r4
            int r4 = r0.f280281f
            float r4 = (float) r4
            float r2 = r4 - r2
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto La7
            int r1 = r1.getRight()
            float r1 = (float) r1
            float r2 = r0.k()
            float r1 = r1 - r2
            int r2 = r7.getWidth()
            float r2 = (float) r2
            float r1 = r1 - r2
            float r2 = (float) r3
            float r1 = r1 / r2
            float r4 = r4 - r1
            int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r1 >= 0) goto La1
            goto La2
        La1:
            r5 = r4
        La2:
            java.lang.Float r1 = java.lang.Float.valueOf(r5)
            goto La8
        La7:
            r1 = 0
        La8:
            if (r1 == 0) goto Lba
            float r1 = r1.floatValue()
            int r1 = (int) r1
            int r2 = r0.f280282g
            if (r1 == r2) goto Lba
            r0.f280282g = r1
            boolean r1 = r9.f280260e
            r0.n(r1)
        Lba:
            android.widget.HorizontalScrollView r1 = r0.l()
            ji4.c0 r2 = new ji4.c0
            r2.<init>(r0)
            r1.setOnScrollChangeListener(r2)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ji4.d0.invoke():java.lang.Object");
    }
}
