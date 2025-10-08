package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import wq4.to1;

/* loaded from: classes.dex */
public final class ds implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ to1 f111622d;

    /* renamed from: e */
    public final /* synthetic */ zs f111623e;

    public ds(to1 to1Var, zs zsVar) {
        this.f111622d = to1Var;
        this.f111623e = zsVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ac  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r14) {
        /*
            r13 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshGiftItemView$3"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r14)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r13
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            wq4.to1 r14 = r13.f111622d
            r0 = 2
            int r1 = r14.getInteger(r0)
            r2 = 0
            com.tencent.mm.plugin.finder.live.widget.zs r3 = r13.f111623e
            if (r1 == 0) goto Lac
            r4 = 3
            r5 = 1
            if (r1 == r5) goto L31
            if (r1 == r0) goto L31
            if (r1 == r4) goto Lac
            goto Lbc
        L31:
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r14 = r3.H
            java.lang.Class<y62.to> r1 = y62.to.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r14 = r14.controller(r1)
            y62.to r14 = (y62.to) r14
            r1 = 0
            if (r14 == 0) goto La8
            wq4.ko1 r6 = r14.f431840w
            if (r6 == 0) goto La8
            r7 = 6
            int r7 = r6.getInteger(r7)
            if (r7 == r5) goto La5
            if (r7 == r0) goto L4e
            if (r7 == r4) goto L4e
            goto La8
        L4e:
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = new com.tencent.mm.protocal.protobuf.FinderJumpInfo
            r0.<init>()
            r4 = 10
            com.tencent.mm.protobuf.g r4 = r6.getByteString(r4)
            if (r4 == 0) goto L60
            byte[] r4 = r4.g()
            goto L61
        L60:
            r4 = r2
        L61:
            if (r4 != 0) goto L64
            goto L74
        L64:
            r0.parseFrom(r4)     // Catch: java.lang.Exception -> L68
            goto L75
        L68:
            r0 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = "safeParser"
            java.lang.String r6 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r4, r6, r0)
        L74:
            r0 = r2
        L75:
            if (r0 == 0) goto L9a
            java.lang.Class<pp2.f5> r4 = pp2.f5.class
            bv4.m r4 = bv4.n0.c(r4)
            pp2.f5 r4 = (pp2.f5) r4
            r4.getClass()
            android.content.Context r7 = r14.B3()
            y42.t2 r6 = y42.t2.f429717a
            y42.l0 r8 = new y42.l0
            r8.<init>(r0)
            r8.f429624n = r1
            r10 = 0
            r11 = 8
            r12 = 0
            r9 = 0
            y42.t2.g(r6, r7, r8, r9, r10, r11, r12)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L9b
        L9a:
            r0 = r2
        L9b:
            if (r0 != 0) goto La8
            java.lang.String r14 = r14.f431830m
            java.lang.String r0 = "visitorNoAttendResultContainer lottery_page_jump_info null"
            com.tencent.mm.sdk.platformtools.m2.s(r14, r0, r2)
            goto La8
        La5:
            r14.X3(r5)
        La8:
            com.tencent.mm.plugin.finder.live.widget.d0.h(r3, r1, r5, r2)
            goto Lbc
        Lac:
            kotlinx.coroutines.x0 r6 = r3.E
            if (r6 == 0) goto Lbc
            r7 = 0
            r8 = 0
            com.tencent.mm.plugin.finder.live.widget.cs r9 = new com.tencent.mm.plugin.finder.live.widget.cs
            r9.<init>(r3, r14, r2)
            r10 = 3
            r11 = 0
            kotlinx.coroutines.l.d(r6, r7, r8, r9, r10, r11)
        Lbc:
            java.lang.String r14 = "onClick"
            java.lang.String r0 = "(Landroid/view/View;)V"
            java.lang.String r1 = "com/tencent/mm/plugin/finder/live/widget/FinderLivePrizePanel$refreshGiftItemView$3"
            java.lang.String r2 = "android/view/View$OnClickListener"
            ie0.a.h(r13, r1, r2, r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ds.onClick(android.view.View):void");
    }
}
