package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class yb extends mi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(MMActivity context, xb presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f103039p = false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0082  */
    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s() {
        /*
            r11 = this;
            java.lang.String r0 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderHalfScreenContract.Presenter"
            com.tencent.mm.plugin.finder.feed.l0 r1 = r11.f103031e
            kotlin.jvm.internal.o.e(r1, r0)
            com.tencent.mm.plugin.finder.feed.xb r1 = (com.tencent.mm.plugin.finder.feed.xb) r1
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = r1.f105207z
            java.lang.String r2 = "FinderHalfScreenContract"
            r3 = 0
            if (r0 == 0) goto L33
            java.lang.String r0 = "cache exist!, show cache first"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            java.util.ArrayList r0 = r1.e()
            if (r0 == 0) goto L1e
            r0.clear()
        L1e:
            java.util.ArrayList r0 = r1.e()
            if (r0 == 0) goto L2c
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = r1.f105207z
            kotlin.jvm.internal.o.d(r4)
            r0.add(r4)
        L2c:
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r11.e()
            r0.notifyDataSetChanged()
        L33:
            long r4 = r1.f105202u
            jq1.b r0 = jq1.c.f282100b
            jq1.c r0 = r0.a()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "3688+"
            r6.<init>(r7)
            java.lang.String r4 = ah0.v.t(r4)
            r6.append(r4)
            java.lang.String r4 = "+0+31"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            jq1.d r0 = r0.a(r4)
            boolean r4 = r0 instanceof bj2.b
            if (r4 == 0) goto L5d
            bj2.b r0 = (bj2.b) r0
            goto L5e
        L5d:
            r0 = r3
        L5e:
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L82
            boolean r6 = r0.d()
            if (r6 == 0) goto L7e
            wq4.p41 r6 = r0.g()
            if (r6 == 0) goto L79
            java.util.LinkedList r6 = r6.getList(r4)
            if (r6 == 0) goto L79
            int r6 = r6.size()
            goto L7a
        L79:
            r6 = r5
        L7a:
            if (r6 <= 0) goto L7e
            r6 = r4
            goto L7f
        L7e:
            r6 = r5
        L7f:
            if (r6 == 0) goto L82
            goto L83
        L82:
            r0 = r3
        L83:
            if (r0 == 0) goto L86
            goto L87
        L86:
            r4 = r5
        L87:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "onViewPrepared: hasPreloadCache="
            r0.<init>(r5)
            r0.append(r4)
            java.lang.String r5 = ", firstObjectId="
            r0.append(r5)
            long r5 = r1.f105202u
            java.lang.String r5 = ah0.v.t(r5)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            if (r4 == 0) goto Lac
            r1.m0()
            goto Lb8
        Lac:
            com.tencent.mm.view.RefreshLoadMoreLayout r5 = r11.l()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 7
            r10 = 0
            com.tencent.mm.view.RefreshLoadMoreLayout.T(r5, r6, r7, r8, r9, r10)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.yb.s():void");
    }
}
