package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.view.MMChattingListView;

/* loaded from: classes7.dex */
public class dg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RemittanceSearchComponent$1 f187266d;

    public dg(RemittanceSearchComponent$1 remittanceSearchComponent$1) {
        this.f187266d = remittanceSearchComponent$1;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        nx4.c cVar = this.f187266d.f186934d.f186947d;
        int i16 = cVar.f315267o;
        com.tencent.mm.pluginsdk.ui.tools.m3 m3VarO = cVar.o();
        if (!(m3VarO.getFirstVisiblePosition() < i16 && i16 < m3VarO.getLastVisiblePosition())) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            cg cgVar = new cg(this, i16);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(cgVar, 200L, false);
            return;
        }
        int iW = ((BaseChattingUIFragment) this.f187266d.f186934d.f186947d.f315265m).j0().w(1, i16);
        MMChattingListView mMChattingListView = ((ChattingUIFragment) this.f187266d.f186934d.f186947d.f315266n).A;
        if (mMChattingListView != null) {
            mMChattingListView.setHighLightChildNew(iW);
            this.f187266d.f186934d.f186947d.f315268p = false;
        }
    }
}
