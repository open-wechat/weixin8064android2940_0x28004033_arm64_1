package y42;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class w implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f429724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f429725e;

    public w(Comparator comparator, int i16) {
        this.f429724d = comparator;
        this.f429725e = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int compare(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            java.util.Comparator r0 = r7.f429724d
            int r0 = r0.compare(r8, r9)
            if (r0 == 0) goto La
            goto L98
        La:
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r8 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r8
            java.util.LinkedList r8 = r8.getStyle()
            r0 = 47
            int r1 = r7.f429725e
            r2 = 1
            r3 = 0
            if (r8 == 0) goto L4e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r8 = r8.iterator()
        L21:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L3d
            java.lang.Object r5 = r8.next()
            r6 = r5
            wq4.w26 r6 = (wq4.w26) r6
            int r6 = r6.getInteger(r2)
            if (r6 != r1) goto L36
            r6 = r2
            goto L37
        L36:
            r6 = r3
        L37:
            if (r6 == 0) goto L21
            r4.add(r5)
            goto L21
        L3d:
            java.lang.Object r8 = ph5.n0.X(r4)
            wq4.w26 r8 = (wq4.w26) r8
            if (r8 == 0) goto L4e
            int r8 = r8.getInteger(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L52
        L4e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
        L52:
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r9 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r9
            java.util.LinkedList r9 = r9.getStyle()
            if (r9 == 0) goto L90
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r9 = r9.iterator()
        L63:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L7f
            java.lang.Object r5 = r9.next()
            r6 = r5
            wq4.w26 r6 = (wq4.w26) r6
            int r6 = r6.getInteger(r2)
            if (r6 != r1) goto L78
            r6 = r2
            goto L79
        L78:
            r6 = r3
        L79:
            if (r6 == 0) goto L63
            r4.add(r5)
            goto L63
        L7f:
            java.lang.Object r9 = ph5.n0.X(r4)
            wq4.w26 r9 = (wq4.w26) r9
            if (r9 == 0) goto L90
            int r9 = r9.getInteger(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L94
        L90:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
        L94:
            int r0 = rh5.a.b(r8, r9)
        L98:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.w.compare(java.lang.Object, java.lang.Object):int");
    }
}
