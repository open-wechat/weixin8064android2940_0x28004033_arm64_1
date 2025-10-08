package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes3.dex */
public final /* synthetic */ class f0 extends kotlin.jvm.internal.m implements di5.l {
    public f0(Object obj) {
        super(1, obj, RepairerVoipQoSUI.class, "onAddParam", "onAddParam(Lcom/tencent/mm/plugin/voip/ui/QosParams;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w p06 = (w) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        RepairerVoipQoSUI repairerVoipQoSUI = (RepairerVoipQoSUI) this.receiver;
        repairerVoipQoSUI.getClass();
        repairerVoipQoSUI.L6().add(p06);
        ((WxRecyclerAdapter) ((oh5.n) repairerVoipQoSUI.i).getValue()).notifyItemInserted(ph5.c0.h(repairerVoipQoSUI.L6()));
        return oh5.f0.f319900a;
    }
}
