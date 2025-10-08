package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class yg implements com.tencent.mm.ui.ud {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTimeLineUI f104936a;

    public yg(FinderProfileTimeLineUI finderProfileTimeLineUI) {
        this.f104936a = finderProfileTimeLineUI;
    }

    @Override // com.tencent.mm.ui.ud
    public void a() {
        int i16 = FinderProfileTimeLineUI.L;
        this.f104936a.U6().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ud
    public void b() {
        int i16 = FinderProfileTimeLineUI.L;
        this.f104936a.U6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}
