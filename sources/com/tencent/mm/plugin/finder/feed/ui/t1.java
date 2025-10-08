package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class t1 implements com.tencent.mm.ui.ti {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderBaseFeedUI f104740a;

    public t1(FinderBaseFeedUI finderBaseFeedUI) {
        this.f104740a = finderBaseFeedUI;
    }

    @Override // com.tencent.mm.ui.ti
    public void a() {
        y32.o oVar = this.f104740a.f103379q;
        if (oVar != null) {
            oVar.f429275m.setImageResource(R.raw.icons_outlined_merge);
        } else {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.ti
    public void b() {
        y32.o oVar = this.f104740a.f103379q;
        if (oVar != null) {
            oVar.f429275m.setImageResource(R.raw.icons_outlined_sperated);
        } else {
            kotlin.jvm.internal.o.o("finderFullActionBarLayoutBinding");
            throw null;
        }
    }
}
