package fj2;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f229790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f229791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LinkedList linkedList, g0 g0Var) {
        super(0);
        this.f229790d = linkedList;
        this.f229791e = g0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x000b A[SYNTHETIC] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            java.util.LinkedList r0 = r11.f229790d
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r2 = "iterator(...)"
            kotlin.jvm.internal.o.f(r1, r2)
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r1.next()
            java.lang.String r3 = "next(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            dj2.m r2 = (dj2.m) r2
            java.lang.String r3 = "mergePendingList"
            fj2.g0 r4 = r11.f229791e
            r5 = 0
            fj2.g r3 = r4.e(r2, r5, r3)
            fj2.g r6 = fj2.g.f229733e
            r7 = 0
            r8 = 1
            if (r3 != r6) goto L2d
            r3 = r8
            goto L2e
        L2d:
            r3 = r7
        L2e:
            java.lang.String r6 = r4.f229743h
            java.lang.String r9 = "remove from "
            if (r3 != 0) goto L4c
            r1.remove()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r2)
            java.lang.String r2 = " for isAcceptTask"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            goto Lb
        L4c:
            java.util.HashMap r3 = r4.f229739d
            java.util.Collection r3 = r3.values()
            java.lang.String r10 = "<get-values>(...)"
            kotlin.jvm.internal.o.f(r3, r10)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r10 = r3
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L63
            goto L7e
        L63:
            java.util.Iterator r3 = r3.iterator()
        L67:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L7e
            java.lang.Object r10 = r3.next()
            dj2.m r10 = (dj2.m) r10
            kotlin.jvm.internal.o.d(r10)
            boolean r10 = r4.k(r2, r10)
            if (r10 == 0) goto L67
            r3 = r7
            goto L7f
        L7e:
            r3 = r8
        L7f:
            if (r3 != 0) goto L9a
            r1.remove()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r2)
            java.lang.String r2 = " for noneInLoadingMap"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            goto Lb
        L9a:
            java.util.LinkedList r3 = r4.f229740e
            boolean r10 = r3 instanceof java.util.Collection
            if (r10 == 0) goto La7
            boolean r10 = r3.isEmpty()
            if (r10 == 0) goto La7
            goto Lbe
        La7:
            java.util.Iterator r3 = r3.iterator()
        Lab:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r3.next()
            dj2.m r10 = (dj2.m) r10
            boolean r10 = r4.k(r2, r10)
            if (r10 == 0) goto Lab
            goto Lbf
        Lbe:
            r7 = r8
        Lbf:
            if (r7 != 0) goto Lb
            r1.remove()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r2)
            java.lang.String r2 = " for noneInWaitingList"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            goto Lb
        Lda:
            ph5.g0.s(r0)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fj2.z.invoke():java.lang.Object");
    }
}
