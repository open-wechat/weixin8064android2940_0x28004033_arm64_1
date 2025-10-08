package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class d80 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f126073a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f80 f126074b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126075c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f126076d;

    public d80(com.tencent.mm.ui.widget.dialog.o3 o3Var, f80 f80Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f126073a = o3Var;
        this.f126074b = f80Var;
        this.f126075c = s0Var;
        this.f126076d = baseFinderFeed;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f126073a.z();
        f80 f80Var = this.f126074b;
        AppCompatActivity activity = f80Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((fl) d05.z.f207384a.a(activity).a(fl.class)).getActivity().onBackPressed();
        fk2.x1 x1Var = fk2.x1.f230685a;
        View itemView = this.f126075c.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        BaseFinderFeed baseFinderFeed = this.f126076d;
        fk2.x1.j(x1Var, itemView, "finder_sleep_leave", "view_clk", true, f80Var.D3(baseFinderFeed), null, 32, null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", "dialogGuide, click left, feedId = " + baseFinderFeed.getItemId(), null);
    }
}
