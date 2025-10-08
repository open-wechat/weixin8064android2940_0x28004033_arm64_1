package ll;

import java.util.HashSet;

@cv4.b
/* loaded from: classes7.dex */
public final class o extends ug0.o implements i73.i {

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f298665m = oh5.h.a(new g(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f298666n = oh5.h.a(m.f298663d);

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f298667o = oh5.h.a(n.f298664d);

    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0084 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Ca(ll.o r5, v55.m r6, boolean r7, ll.e r8) {
        /*
            r5.getClass()
            v55.t r5 = v55.t.f378974a
            r0 = 0
            java.lang.String r5 = r5.j(r6, r7, r0)
            boolean r6 = com.tencent.mm.vfs.w6.k(r5)
            if (r6 == 0) goto La0
            java.lang.Iterable r6 = com.tencent.mm.vfs.w6.t(r5, r0)
            if (r6 == 0) goto La0
            java.util.Iterator r6 = r6.iterator()
        L1a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto La0
            java.lang.Object r7 = r6.next()
            com.tencent.mm.vfs.x1 r7 = (com.tencent.mm.vfs.x1) r7
            if (r7 == 0) goto L1a
            boolean r1 = r7.f199922f
            if (r1 == 0) goto L1a
            int r1 = r8.f298649a
            r2 = 1
            int r1 = r1 + r2
            r8.f298649a = r1
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            java.lang.String r7 = r7.f199918b
            r1.<init>(r5, r7)
            java.lang.String r7 = r1.o()
            java.lang.Iterable r7 = com.tencent.mm.vfs.w6.t(r7, r0)
            if (r7 == 0) goto L99
            java.util.Iterator r7 = r7.iterator()
        L47:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L1a
            java.lang.Object r3 = r7.next()
            com.tencent.mm.vfs.x1 r3 = (com.tencent.mm.vfs.x1) r3
            if (r3 == 0) goto L47
            boolean r4 = r3.f199922f
            if (r4 == 0) goto L47
            int r4 = r8.f298649a
            int r4 = r4 + r2
            r8.f298649a = r4
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6
            java.lang.String r3 = r3.f199918b
            r4.<init>(r1, r3)
            boolean r3 = r4.m()
            if (r3 == 0) goto L8a
            boolean r3 = r4.w()
            if (r3 == 0) goto L8a
            java.lang.String[] r3 = r4.B()
            if (r3 == 0) goto L81
            int r3 = r3.length
            if (r3 != 0) goto L7c
            r3 = r2
            goto L7d
        L7c:
            r3 = r0
        L7d:
            if (r3 != r2) goto L81
            r3 = r2
            goto L82
        L81:
            r3 = r0
        L82:
            if (r3 == 0) goto L8a
            int r3 = r8.f298651c
            int r3 = r3 + r2
            r8.f298651c = r3
            goto L47
        L8a:
            int r3 = r8.f298650b
            java.lang.String[] r4 = r4.B()
            if (r4 == 0) goto L94
            int r4 = r4.length
            goto L95
        L94:
            r4 = r0
        L95:
            int r3 = r3 + r4
            r8.f298650b = r3
            goto L47
        L99:
            int r7 = r8.f298651c
            int r7 = r7 + r2
            r8.f298651c = r7
            goto L1a
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ll.o.Ca(ll.o, v55.m, boolean, ll.e):void");
    }

    @Override // ug0.o
    public void ga(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        set.add(jl.j.class);
        set.add(jl.f.class);
        set.add(jl.m.class);
    }
}
