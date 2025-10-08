package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes6.dex */
public final class t1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e2 f110953a;

    /* renamed from: b */
    public final /* synthetic */ String f110954b;

    public t1(e2 e2Var, String str) {
        this.f110953a = e2Var;
        this.f110954b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0062 A[EDGE_INSN: B:77:0x0062->B:67:0x0062 BREAK  A[LOOP:0: B:48:0x0024->B:81:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[LOOP:0: B:48:0x0024->B:81:?, LOOP_END, SYNTHETIC] */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r10) {
        /*
            r9 = this;
            com.tencent.mm.modelbase.f r10 = (com.tencent.mm.modelbase.f) r10
            int r0 = r10.f66520a
            oh5.f0 r1 = oh5.f0.f319900a
            java.lang.String r2 = "Finder.FinderGameLiveSearchUIC"
            com.tencent.mm.plugin.finder.live.viewmodel.e2 r3 = r9.f110953a
            r4 = 0
            r5 = 0
            if (r0 != 0) goto L78
            int r0 = r10.f66521b
            if (r0 != 0) goto L78
            com.tencent.mm.protobuf.f r10 = r10.f66523d
            wq4.go1 r10 = (wq4.go1) r10
            r0 = 1
            java.util.LinkedList r10 = r10.getList(r0)
            java.lang.String r6 = "getGame_user_info_list(...)"
            kotlin.jvm.internal.o.f(r10, r6)
            java.util.Iterator r10 = r10.iterator()
        L24:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto L61
            java.lang.Object r6 = r10.next()
            r7 = r6
            wq4.ny2 r7 = (wq4.ny2) r7
            com.tencent.mm.protobuf.f r8 = r7.getCustom(r0)
            wq4.zw2 r8 = (wq4.zw2) r8
            if (r8 == 0) goto L3e
            java.lang.String r8 = r8.getString(r4)
            goto L3f
        L3e:
            r8 = r5
        L3f:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r8 != 0) goto L5d
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r0)
            wq4.zw2 r7 = (wq4.zw2) r7
            if (r7 == 0) goto L52
            java.lang.String r7 = r7.getString(r4)
            goto L53
        L52:
            r7 = r5
        L53:
            java.lang.String r8 = r9.f110954b
            boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
            if (r7 == 0) goto L5d
            r7 = r0
            goto L5e
        L5d:
            r7 = r4
        L5e:
            if (r7 == 0) goto L24
            goto L62
        L61:
            r6 = r5
        L62:
            wq4.ny2 r6 = (wq4.ny2) r6
            if (r6 == 0) goto L6f
            di5.l r10 = r3.f110619x
            if (r10 == 0) goto L6f
            r10.invoke(r6)
            r10 = r1
            goto L70
        L6f:
            r10 = r5
        L70:
            if (r10 != 0) goto L9b
            java.lang.String r10 = "CgiFinderLiveGetUserGameConfig error, no match game"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r5)
            goto L9b
        L78:
            java.lang.String r10 = "CgiFinderLiveGetUserGameConfig error, toast"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r5)
            androidx.appcompat.app.AppCompatActivity r10 = r3.f110602d
            com.tencent.mm.ui.MMActivity r10 = (com.tencent.mm.ui.MMActivity) r10
            androidx.appcompat.app.AppCompatActivity r10 = r10.getContext()
            androidx.appcompat.app.AppCompatActivity r0 = r3.f110602d
            com.tencent.mm.ui.MMActivity r0 = (com.tencent.mm.ui.MMActivity) r0
            androidx.appcompat.app.AppCompatActivity r0 = r0.getContext()
            r2 = 2131763812(0x7f102264, float:1.915874E38)
            java.lang.String r0 = r0.getString(r2)
            android.widget.Toast r10 = tw4.u7.makeText(r10, r0, r4)
            r10.show()
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.t1.call(java.lang.Object):java.lang.Object");
    }
}
