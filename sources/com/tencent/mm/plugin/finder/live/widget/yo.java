package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import wq4.ax2;
import wq4.bx2;

/* loaded from: classes3.dex */
public final class yo implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ep f113713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ax2 f113714b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f113715c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ap f113716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wo f113717e;

    public yo(ep epVar, ax2 ax2Var, WxRefreshLayout wxRefreshLayout, ap apVar, wo woVar) {
        this.f113713a = epVar;
        this.f113714b = ax2Var;
        this.f113715c = wxRefreshLayout;
        this.f113716d = apVar;
        this.f113717e = woVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f113713a.H, "#onRefresh", null);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        ep epVar = this.f113713a;
        com.tencent.mm.sdk.platformtools.m2.j(epVar.H, "#onLoadMore", null);
        ax2 ax2Var = this.f113714b;
        if (!ax2Var.getBoolean(3)) {
            com.tencent.mm.sdk.platformtools.m2.e(epVar.H, "#onLoadMore has_next=false. return", null);
            WxRefreshLayout wxRefreshLayout = this.f113715c;
            if (wxRefreshLayout != null) {
                wxRefreshLayout.h();
            }
            return true;
        }
        bx2 bx2Var = new bx2();
        bx2Var.set(0, Integer.valueOf(ax2Var.getInteger(0)));
        bx2Var.set(1, ax2Var.getString(4));
        ma5.g gVarJ = new i62.v("", 0, false, null, false, bx2Var, 28, null).j();
        Context context = this.f113716d.f367644d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context);
        gVarJ.K(new xo(this.f113713a, this, this.f113715c, this.f113714b, this.f113717e));
        return true;
    }
}
