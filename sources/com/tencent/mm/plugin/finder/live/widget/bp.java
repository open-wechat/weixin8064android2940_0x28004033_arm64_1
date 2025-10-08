package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.zw2;

/* loaded from: classes.dex */
public final class bp implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep f111352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f111353b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zw2 f111354c;

    public bp(ep epVar, Continuation continuation, zw2 zw2Var) {
        this.f111352a = epVar;
        this.f111353b = continuation;
        this.f111354c = zw2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066 A[EDGE_INSN: B:35:0x0066->B:26:0x0066 BREAK  A[LOOP:0: B:7:0x0024->B:38:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[LOOP:0: B:7:0x0024->B:38:?, LOOP_END, SYNTHETIC] */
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
            kotlin.coroutines.Continuation r2 = r9.f111353b
            com.tencent.mm.plugin.finder.live.widget.ep r3 = r9.f111352a
            r4 = 0
            r5 = 0
            if (r0 != 0) goto L85
            int r0 = r10.f66521b
            if (r0 != 0) goto L85
            com.tencent.mm.protobuf.f r10 = r10.f66523d
            wq4.go1 r10 = (wq4.go1) r10
            r0 = 1
            java.util.LinkedList r10 = r10.getList(r0)
            java.lang.String r6 = "getGame_user_info_list(...)"
            kotlin.jvm.internal.o.f(r10, r6)
            java.util.Iterator r10 = r10.iterator()
        L24:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto L65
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
            if (r8 != 0) goto L61
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r0)
            wq4.zw2 r7 = (wq4.zw2) r7
            if (r7 == 0) goto L52
            java.lang.String r7 = r7.getString(r4)
            goto L53
        L52:
            r7 = r5
        L53:
            wq4.zw2 r8 = r9.f111354c
            java.lang.String r8 = r8.getString(r4)
            boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
            if (r7 == 0) goto L61
            r7 = r0
            goto L62
        L61:
            r7 = r4
        L62:
            if (r7 == 0) goto L24
            goto L66
        L65:
            r6 = r5
        L66:
            wq4.ny2 r6 = (wq4.ny2) r6
            if (r6 == 0) goto L73
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r6)
            r2.resumeWith(r10)
            r10 = r1
            goto L74
        L73:
            r10 = r5
        L74:
            if (r10 != 0) goto La3
            java.lang.String r10 = r3.H
            java.lang.String r0 = "CgiFinderLiveGetUserGameConfig error, no match game"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r5)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r5)
            r2.resumeWith(r10)
            goto La3
        L85:
            java.lang.String r10 = r3.H
            java.lang.String r0 = "CgiFinderLiveGetUserGameConfig error, toast"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r5)
            r10 = 2131763812(0x7f102264, float:1.915874E38)
            android.content.Context r0 = r3.f111497e
            java.lang.String r10 = r0.getString(r10)
            android.widget.Toast r10 = tw4.u7.makeText(r0, r10, r4)
            r10.show()
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r5)
            r2.resumeWith(r10)
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.bp.call(java.lang.Object):java.lang.Object");
    }
}
