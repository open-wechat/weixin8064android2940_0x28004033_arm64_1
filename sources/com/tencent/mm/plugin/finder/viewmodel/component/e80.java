package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class e80 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f126208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f80 f126209b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126210c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126211d;

    public e80(com.tencent.mm.ui.widget.dialog.o3 o3Var, f80 f80Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f126208a = o3Var;
        this.f126209b = f80Var;
        this.f126210c = s0Var;
        this.f126211d = baseFinderFeed;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f126208a.z();
        f80 f80Var = this.f126209b;
        f80Var.F3(null);
        fk2.x1 x1Var = fk2.x1.f230685a;
        View itemView = this.f126210c.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        BaseFinderFeed baseFinderFeed = this.f126211d;
        fk2.x1.j(x1Var, itemView, "finder_sleep_mode", "view_clk", true, f80Var.D3(baseFinderFeed), null, 32, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", "dialogGuide, click right, feedId = " + baseFinderFeed.getItemId(), null);
    }
}
