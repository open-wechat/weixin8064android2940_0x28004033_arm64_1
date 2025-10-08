package aj2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f3978a;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[LOOP:1: B:6:0x0034->B:25:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079 A[EDGE_INSN: B:39:0x0079->B:27:0x0079 BREAK  A[LOOP:1: B:6:0x0034->B:25:0x0075], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.util.LinkedList r12, wq4.zq0 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "objectIds"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.o.g(r13, r0)
            r11.<init>()
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r11.f3978a = r0
            r0 = 1
            java.util.LinkedList r13 = r13.getList(r0)
            java.lang.String r1 = "getObjects(...)"
            kotlin.jvm.internal.o.f(r13, r1)
            java.util.Iterator r13 = r13.iterator()
        L22:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r13.next()
            com.tencent.mm.protocal.protobuf.FinderObject r1 = (com.tencent.mm.protocal.protobuf.FinderObject) r1
            java.util.Iterator r2 = r12.iterator()
            r3 = 0
            r4 = r3
        L34:
            boolean r5 = r2.hasNext()
            r6 = -1
            if (r5 == 0) goto L78
            java.lang.Object r5 = r2.next()
            wq4.yq0 r5 = (wq4.yq0) r5
            long r7 = r5.getLong(r3)
            long r9 = r1.getId()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L71
            r7 = 2
            java.lang.String r5 = r5.getString(r7)
            java.lang.String r7 = r1.getObjectNonceId()
            boolean r5 = kotlin.jvm.internal.o.b(r5, r7)
            if (r5 == 0) goto L6f
            java.lang.String r5 = r1.getObjectNonceId()
            if (r5 == 0) goto L6b
            int r5 = r5.length()
            if (r5 != 0) goto L69
            goto L6b
        L69:
            r5 = r3
            goto L6c
        L6b:
            r5 = r0
        L6c:
            if (r5 != 0) goto L6f
            goto L71
        L6f:
            r5 = r3
            goto L72
        L71:
            r5 = r0
        L72:
            if (r5 == 0) goto L75
            goto L79
        L75:
            int r4 = r4 + 1
            goto L34
        L78:
            r4 = r6
        L79:
            if (r4 == r6) goto L22
            java.lang.Object r2 = r12.get(r4)
            wq4.yq0 r2 = (wq4.yq0) r2
            java.lang.String r2 = r2.getString(r0)
            if (r2 == 0) goto L94
            java.util.LinkedList r3 = r11.f3978a
            aj2.d r5 = new aj2.d
            kotlin.jvm.internal.o.d(r1)
            r5.<init>(r2, r1)
            r3.add(r5)
        L94:
            r12.remove(r4)
            goto L22
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aj2.a.<init>(java.util.LinkedList, wq4.zq0):void");
    }
}
