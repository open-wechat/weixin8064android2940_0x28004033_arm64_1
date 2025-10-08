package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes3.dex */
public final /* synthetic */ class k0 extends kotlin.jvm.internal.m implements di5.p {
    public k0(Object obj) {
        super(2, obj, RepairerVoipQoSUI.class, "onClickDelete", "onClickDelete(ILcom/tencent/mm/plugin/voip/ui/QosParams;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        w p16 = (w) obj2;
        kotlin.jvm.internal.o.g(p16, "p1");
        RepairerVoipQoSUI repairerVoipQoSUI = (RepairerVoipQoSUI) this.receiver;
        repairerVoipQoSUI.getClass();
        if (iIntValue != -1) {
            repairerVoipQoSUI.L6().remove(p16);
            ((WxRecyclerAdapter) ((oh5.n) repairerVoipQoSUI.i).getValue()).notifyItemRemoved(iIntValue);
        }
        return oh5.f0.f319900a;
    }
}
