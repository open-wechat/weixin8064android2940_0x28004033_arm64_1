package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class nl extends hb {

    /* renamed from: p, reason: collision with root package name */
    public final String f431353p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431353p = "Micro.LiveMsgRevokeController";
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[Catch: all -> 0x0120, TryCatch #0 {, blocks: (B:7:0x0027, B:8:0x002b, B:10:0x0037, B:12:0x0047, B:14:0x004d, B:16:0x0051, B:19:0x0058, B:21:0x005e, B:23:0x0062, B:26:0x0068, B:35:0x007a, B:37:0x0080, B:43:0x008c, B:45:0x0098, B:47:0x00a4, B:49:0x00aa, B:55:0x00b6, B:57:0x00c2), top: B:101:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4 A[Catch: all -> 0x0120, TryCatch #0 {, blocks: (B:7:0x0027, B:8:0x002b, B:10:0x0037, B:12:0x0047, B:14:0x004d, B:16:0x0051, B:19:0x0058, B:21:0x005e, B:23:0x0062, B:26:0x0068, B:35:0x007a, B:37:0x0080, B:43:0x008c, B:45:0x0098, B:47:0x00a4, B:49:0x00aa, B:55:0x00b6, B:57:0x00c2), top: B:101:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y3(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nl.Y3(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    @Override // y62.hb, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveMsg(wq4.g21 r10) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nl.onLiveMsg(wq4.g21):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLiveStart(wq4.v61 r10) {
        /*
            r9 = this;
            super.onLiveStart(r10)
            if (r10 == 0) goto Lb2
            r0 = 85
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r0)
            wq4.w61 r10 = (wq4.w61) r10
            if (r10 == 0) goto Lb2
            r0 = 17
            com.tencent.mm.protobuf.f r10 = r10.getCustom(r0)
            wq4.b71 r10 = (wq4.b71) r10
            if (r10 == 0) goto Lb2
            r0 = 0
            java.util.LinkedList r10 = r10.getList(r0)
            if (r10 == 0) goto Lb2
            boolean r1 = r10.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto L2a
            goto L2b
        L2a:
            r10 = r3
        L2b:
            if (r10 == 0) goto Lb2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r10 = r10.iterator()
        L36:
            boolean r4 = r10.hasNext()
            r5 = 2
            if (r4 == 0) goto L72
            java.lang.Object r4 = r10.next()
            r6 = r4
            wq4.pf4 r6 = (wq4.pf4) r6
            java.lang.String r7 = r6.getString(r0)
            if (r7 == 0) goto L53
            int r7 = r7.length()
            if (r7 != 0) goto L51
            goto L53
        L51:
            r7 = r0
            goto L54
        L53:
            r7 = r2
        L54:
            if (r7 == 0) goto L6b
            java.lang.String r5 = r6.getString(r5)
            if (r5 == 0) goto L65
            int r5 = r5.length()
            if (r5 != 0) goto L63
            goto L65
        L63:
            r5 = r0
            goto L66
        L65:
            r5 = r2
        L66:
            if (r5 != 0) goto L69
            goto L6b
        L69:
            r5 = r0
            goto L6c
        L6b:
            r5 = r2
        L6c:
            if (r5 == 0) goto L36
            r1.add(r4)
            goto L36
        L72:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r1 = r1.iterator()
        L7b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L9c
            java.lang.Object r4 = r1.next()
            wq4.pf4 r4 = (wq4.pf4) r4
            oh5.o r6 = new oh5.o
            java.lang.String r7 = r4.getString(r0)
            java.lang.String r8 = r4.getString(r5)
            java.lang.String r4 = r4.getString(r2)
            r6.<init>(r7, r8, r4)
            r10.add(r6)
            goto L7b
        L9c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[onLiveStart] list = "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r9.f431353p
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            r9.Y3(r10)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nl.onLiveStart(wq4.v61):void");
    }
}
