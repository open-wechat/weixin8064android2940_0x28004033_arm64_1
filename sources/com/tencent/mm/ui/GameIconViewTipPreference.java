package com.tencent.mm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class GameIconViewTipPreference extends FinderIconViewTipPreference {
    public GameIconViewTipPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N1 = false;
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference
    public int T() {
        return ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().a() ? R.layout.bzh : R.layout.bzi;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.R1;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        if (((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().a()) {
            return super.j(z16);
        }
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        if (((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().a()) {
            super.p(qVar, z16);
        }
        ((i60.o) ((j60.m) bv4.n0.c(j60.m.class))).getClass();
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    public GameIconViewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N1 = false;
    }

    public GameIconViewTipPreference(Context context) {
        super(context, null);
        this.N1 = false;
    }
}
