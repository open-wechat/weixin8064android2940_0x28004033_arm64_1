package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class c80 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f125956a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f125957b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f80 f125958c;

    public c80(BaseFinderFeed baseFinderFeed, View view, f80 f80Var) {
        this.f125956a = baseFinderFeed;
        this.f125957b = view;
        this.f125958c = f80Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        StringBuilder sb6 = new StringBuilder("dialogGuide, click left, feedId = ");
        BaseFinderFeed baseFinderFeed = this.f125956a;
        sb6.append(baseFinderFeed.getItemId());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", sb6.toString(), null);
        fk2.x1.j(fk2.x1.f230685a, this.f125957b, "findersleephalfpage", "view_unexp", true, this.f125958c.D3(baseFinderFeed), null, 32, null);
    }
}
