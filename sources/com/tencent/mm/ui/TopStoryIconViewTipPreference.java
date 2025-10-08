package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes9.dex */
public class TopStoryIconViewTipPreference extends FinderIconViewTipPreference {
    public TopStoryIconViewTipPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.R1;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    public TopStoryIconViewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    public TopStoryIconViewTipPreference(Context context) {
        super(context, null);
    }
}
