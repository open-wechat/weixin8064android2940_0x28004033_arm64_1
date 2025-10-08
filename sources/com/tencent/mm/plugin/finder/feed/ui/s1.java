package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class s1 implements com.tencent.mm.ui.ud {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderBaseFeedUI f104709a;

    public s1(FinderBaseFeedUI finderBaseFeedUI) {
        this.f104709a = finderBaseFeedUI;
    }

    @Override // com.tencent.mm.ui.ud
    public void a() {
        y32.o oVar = this.f104709a.f103379q;
        if (oVar != null) {
            oVar.f429275m.setImageResource(R.raw.icons_outlined_merge);
        } else {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.ud
    public void b() {
        y32.o oVar = this.f104709a.f103379q;
        if (oVar != null) {
            oVar.f429275m.setImageResource(R.raw.icons_outlined_sperated);
        } else {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
    }
}
