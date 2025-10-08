package s72;

/* loaded from: classes2.dex */
public final class g1 extends u42.c implements u42.h, v42.b {

    /* renamed from: e */
    public final String f352968e;

    /* renamed from: f */
    public final char f352969f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352968e = "LiveConvertLikeGuideController";
        this.f352969f = '\u2005';
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x004c  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3() {
        /*
            r7 = this;
            u42.g r0 = r7.f369882d
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = r0.f369889h
            r1 = 0
            if (r0 == 0) goto L12
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r0.getFeedObject()
            if (r0 == 0) goto L12
            wq4.an0 r0 = r0.getStyleInfo()
            goto L13
        L12:
            r0 = r1
        L13:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4c
            r4 = 12
            java.util.LinkedList r0 = r0.getList(r4)
            if (r0 == 0) goto L4c
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r0.next()
            r5 = r4
            wq4.jp3 r5 = (wq4.jp3) r5
            int r5 = r5.getInteger(r3)
            r6 = 24
            if (r5 != r6) goto L3a
            r5 = r2
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 == 0) goto L23
            goto L3f
        L3e:
            r4 = r1
        L3f:
            wq4.jp3 r4 = (wq4.jp3) r4
            if (r4 == 0) goto L4c
            r0 = 15
            com.tencent.mm.protobuf.f r0 = r4.getCustom(r0)
            wq4.t36 r0 = (wq4.t36) r0
            goto L4d
        L4c:
            r0 = r1
        L4d:
            rg0.b0 r4 = rg0.j1.u()
            com.tencent.mm.storage.r2 r4 = r4.d()
            com.tencent.mm.storage.y2 r5 = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LIKE_BTN_GUIDE_BOOLEAN_SYNC
            boolean r4 = r4.o(r5, r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[onBind] hasShown="
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r6 = ", config = "
            r5.append(r6)
            if (r0 == 0) goto L72
            org.json.JSONObject r6 = ah0.b0.g(r0)
            if (r6 != 0) goto L74
        L72:
            java.lang.String r6 = "null"
        L74:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = r7.f352968e
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r1)
            if (r0 == 0) goto L87
            int r0 = r0.getInteger(r3)
            goto L88
        L87:
            r0 = -1
        L88:
            x52.nl r1 = x52.nl.f420402a
            oh5.g r1 = x52.nl.f420609z6
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            q32.a r1 = (q32.a) r1
            java.lang.Object r1 = r1.p()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto La1
            goto La2
        La1:
            r2 = r0
        La2:
            if (r2 <= 0) goto Lb5
            if (r4 != 0) goto Lb5
            java.lang.Class<s72.d1> r0 = s72.d1.class
            u42.c r0 = r7.A3(r0)
            s72.d1 r0 = (s72.d1) r0
            if (r0 == 0) goto Lb5
            s72.b1 r1 = s72.b1.f352799g
            r0.N3(r1)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.g1.C3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0056  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() {
        /*
            r11 = this;
            oh5.g r0 = x52.nl.A6
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.h r0 = (o32.h) r0
            u42.g r0 = r11.f369882d
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = r0.f369889h
            r2 = 0
            if (r1 == 0) goto L1c
            com.tencent.mm.plugin.finder.storage.FinderItem r1 = r1.getFeedObject()
            if (r1 == 0) goto L1c
            wq4.an0 r1 = r1.getStyleInfo()
            goto L1d
        L1c:
            r1 = r2
        L1d:
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L56
            r5 = 12
            java.util.LinkedList r1 = r1.getList(r5)
            if (r1 == 0) goto L56
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L48
            java.lang.Object r5 = r1.next()
            r6 = r5
            wq4.jp3 r6 = (wq4.jp3) r6
            int r6 = r6.getInteger(r4)
            r7 = 24
            if (r6 != r7) goto L44
            r6 = r3
            goto L45
        L44:
            r6 = r4
        L45:
            if (r6 == 0) goto L2d
            goto L49
        L48:
            r5 = r2
        L49:
            wq4.jp3 r5 = (wq4.jp3) r5
            if (r5 == 0) goto L56
            r1 = 15
            com.tencent.mm.protobuf.f r1 = r5.getCustom(r1)
            wq4.t36 r1 = (wq4.t36) r1
            goto L57
        L56:
            r1 = r2
        L57:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[onFocusFeedCenter] config = "
            r5.<init>(r6)
            if (r1 == 0) goto L66
            org.json.JSONObject r6 = ah0.b0.g(r1)
            if (r6 != 0) goto L68
        L66:
            java.lang.String r6 = "null"
        L68:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = r11.f352968e
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            if (r1 == 0) goto L7b
            int r1 = r1.getInteger(r4)
            goto L7c
        L7b:
            r1 = -1
        L7c:
            x52.nl r5 = x52.nl.f420402a
            oh5.g r5 = x52.nl.f420609z6
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            q32.a r5 = (q32.a) r5
            java.lang.Object r5 = r5.p()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L95
            r1 = r3
        L95:
            java.lang.Class<s72.d1> r5 = s72.d1.class
            u42.c r5 = r11.A3(r5)
            s72.d1 r5 = (s72.d1) r5
            if (r5 == 0) goto La8
            s72.b1 r6 = s72.b1.f352799g
            boolean r5 = r5.M3(r6)
            if (r5 != r3) goto La8
            goto La9
        La8:
            r3 = r4
        La9:
            if (r3 == 0) goto Lc6
            long r3 = (long) r1
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            c75.s0 r0 = r0.f369890i
            if (r0 == 0) goto Lc6
            kotlinx.coroutines.x0 r5 = r0.f20430d
            if (r5 == 0) goto Lc6
            kotlinx.coroutines.o0 r0 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            r7 = 0
            s72.f1 r8 = new s72.f1
            r8.<init>(r3, r11, r2)
            r9 = 2
            r10 = 0
            kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.g1.D3():void");
    }
}
