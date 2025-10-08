package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import wq4.ax2;

/* loaded from: classes3.dex */
public final class xo implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ ep f113643a;

    /* renamed from: b */
    public final /* synthetic */ WxRefreshLayout f113644b;

    /* renamed from: c */
    public final /* synthetic */ ax2 f113645c;

    /* renamed from: d */
    public final /* synthetic */ wo f113646d;

    public xo(ep epVar, yo yoVar, WxRefreshLayout wxRefreshLayout, ax2 ax2Var, wo woVar) {
        this.f113643a = epVar;
        this.f113644b = wxRefreshLayout;
        this.f113645c = ax2Var;
        this.f113646d = woVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r12) {
        /*
            r11 = this;
            com.tencent.mm.modelbase.f r12 = (com.tencent.mm.modelbase.f) r12
            com.tencent.mm.plugin.finder.live.widget.ep r0 = r11.f113643a
            java.lang.String r1 = r0.H
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "#onLoadMore cgiBack errType="
            r2.<init>(r3)
            int r3 = r12.f66520a
            r2.append(r3)
            java.lang.String r3 = " errCode="
            r2.append(r3)
            int r3 = r12.f66521b
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            int r1 = r12.f66520a
            java.lang.String r0 = r0.H
            wq4.ax2 r2 = r11.f113645c
            com.tencent.mm.view.refreshLayout.WxRefreshLayout r4 = r11.f113644b
            r5 = 3
            r6 = 1
            if (r1 != 0) goto Ld6
            int r1 = r12.f66521b
            if (r1 != 0) goto Ld6
            com.tencent.mm.plugin.finder.assist.b3 r1 = com.tencent.mm.plugin.finder.assist.b3.f96532a
            com.tencent.mm.protobuf.f r7 = r12.f66523d
            wq4.go1 r7 = (wq4.go1) r7
            r8 = 4
            java.util.LinkedList r7 = r7.getList(r8)
            java.lang.String r9 = "getGame_category_list(...)"
            kotlin.jvm.internal.o.f(r7, r9)
            r1.e(r7)
            com.tencent.mm.protobuf.f r12 = r12.f66523d
            wq4.go1 r12 = (wq4.go1) r12
            java.util.LinkedList r12 = r12.getList(r8)
            if (r12 == 0) goto Ld0
            java.util.Iterator r12 = r12.iterator()
        L55:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L71
            java.lang.Object r1 = r12.next()
            r7 = r1
            wq4.ax2 r7 = (wq4.ax2) r7
            r9 = 0
            int r7 = r7.getInteger(r9)
            int r10 = r2.getInteger(r9)
            if (r7 != r10) goto L6e
            r9 = r6
        L6e:
            if (r9 == 0) goto L55
            goto L72
        L71:
            r1 = r3
        L72:
            wq4.ax2 r1 = (wq4.ax2) r1
            if (r1 == 0) goto Ld0
            r12 = 2
            java.util.LinkedList r7 = r2.getList(r12)
            java.util.LinkedList r9 = r1.getList(r12)
            r7.addAll(r9)
            boolean r7 = r1.getBoolean(r5)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r2.set(r5, r7)
            java.lang.String r7 = r1.getString(r8)
            r2.set(r8, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "#onLoadMore cgiBack append= "
            r7.<init>(r8)
            java.util.LinkedList r1 = r1.getList(r12)
            r7.append(r1)
            java.lang.String r1 = " total="
            r7.append(r1)
            java.util.LinkedList r12 = r2.getList(r12)
            r7.append(r12)
            java.lang.String r12 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)
            com.tencent.mm.plugin.finder.live.widget.wo r12 = r11.f113646d
            r12.notifyDataSetChanged()
            boolean r12 = r2.getBoolean(r5)
            if (r12 == 0) goto Lc6
            if (r4 == 0) goto Lcd
            r4.f(r6)
            goto Lcb
        Lc6:
            if (r4 == 0) goto Lcd
            r4.h()
        Lcb:
            r12 = r4
            goto Lce
        Lcd:
            r12 = r3
        Lce:
            if (r12 != 0) goto Ldb
        Ld0:
            if (r4 == 0) goto Ldb
            r4.f(r6)
            goto Ldb
        Ld6:
            if (r4 == 0) goto Ldb
            r4.f(r6)
        Ldb:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "#onLoadMore cgiBack finally has_next="
            r12.<init>(r1)
            boolean r1 = r2.getBoolean(r5)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.xo.call(java.lang.Object):java.lang.Object");
    }
}
