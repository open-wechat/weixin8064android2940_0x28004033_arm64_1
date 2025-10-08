package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class xg implements com.tencent.mm.ui.ti {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTimeLineUI f104895a;

    public xg(FinderProfileTimeLineUI finderProfileTimeLineUI) {
        this.f104895a = finderProfileTimeLineUI;
    }

    @Override // com.tencent.mm.ui.ti
    public void a() {
        int i16 = FinderProfileTimeLineUI.L;
        this.f104895a.U6().f429275m.setImageResource(R.raw.icons_outlined_merge);
    }

    @Override // com.tencent.mm.ui.ti
    public void b() {
        int i16 = FinderProfileTimeLineUI.L;
        this.f104895a.U6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
    }
}
