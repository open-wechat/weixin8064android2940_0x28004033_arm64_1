package n72;

/* loaded from: classes3.dex */
public final class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f309222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f309223b;

    public j(p pVar, String str) {
        this.f309222a = pVar;
        this.f309223b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[EDGE_INSN: B:36:0x0065->B:26:0x0065 BREAK  A[LOOP:0: B:7:0x0027->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[LOOP:0: B:7:0x0027->B:39:?, LOOP_END, SYNTHETIC] */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r14) {
        /*
            r13 = this;
            com.tencent.mm.modelbase.f r14 = (com.tencent.mm.modelbase.f) r14
            int r0 = r14.f66520a
            oh5.f0 r1 = oh5.f0.f319900a
            r2 = 2131763812(0x7f102264, float:1.915874E38)
            r3 = 0
            n72.p r10 = r13.f309222a
            java.lang.String r11 = "FinderLiveAnchorScreenCastLivingStatusController"
            r12 = 0
            if (r0 != 0) goto L97
            int r0 = r14.f66521b
            if (r0 != 0) goto L97
            com.tencent.mm.protobuf.f r14 = r14.f66523d
            wq4.go1 r14 = (wq4.go1) r14
            r0 = 1
            java.util.LinkedList r14 = r14.getList(r0)
            java.lang.String r4 = "getGame_user_info_list(...)"
            kotlin.jvm.internal.o.f(r14, r4)
            java.util.Iterator r14 = r14.iterator()
        L27:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L64
            java.lang.Object r4 = r14.next()
            r5 = r4
            wq4.ny2 r5 = (wq4.ny2) r5
            com.tencent.mm.protobuf.f r6 = r5.getCustom(r0)
            wq4.zw2 r6 = (wq4.zw2) r6
            if (r6 == 0) goto L41
            java.lang.String r6 = r6.getString(r3)
            goto L42
        L41:
            r6 = r12
        L42:
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            if (r6 != 0) goto L60
            com.tencent.mm.protobuf.f r5 = r5.getCustom(r0)
            wq4.zw2 r5 = (wq4.zw2) r5
            if (r5 == 0) goto L55
            java.lang.String r5 = r5.getString(r3)
            goto L56
        L55:
            r5 = r12
        L56:
            java.lang.String r6 = r13.f309223b
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 == 0) goto L60
            r5 = r0
            goto L61
        L60:
            r5 = r3
        L61:
            if (r5 == 0) goto L27
            goto L65
        L64:
            r4 = r12
        L65:
            wq4.ny2 r4 = (wq4.ny2) r4
            r10.f309232m = r4
            if (r4 == 0) goto L7e
            r5 = 0
            r6 = 0
            n72.i r7 = new n72.i
            r7.<init>(r10, r4, r12)
            r8 = 3
            r9 = 0
            r4 = r10
            kotlinx.coroutines.q2 r14 = ld2.u.p(r4, r5, r6, r7, r8, r9)
            if (r14 != 0) goto L7c
            goto L7e
        L7c:
            r1 = r14
            goto Laf
        L7e:
            java.lang.String r14 = "CgiFinderLiveGetUserGameConfig error, no match game"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r14, r12)
            android.content.Context r14 = r10.B3()
            android.content.Context r0 = r10.B3()
            java.lang.String r0 = r0.getString(r2)
            android.widget.Toast r14 = tw4.u7.makeText(r14, r0, r3)
            r14.show()
            goto Laf
        L97:
            java.lang.String r14 = "CgiFinderLiveGetUserGameConfig error, toast"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r14, r12)
            android.content.Context r14 = r10.B3()
            android.content.Context r0 = r10.B3()
            java.lang.String r0 = r0.getString(r2)
            android.widget.Toast r14 = tw4.u7.makeText(r14, r0, r3)
            r14.show()
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.j.call(java.lang.Object):java.lang.Object");
    }
}
