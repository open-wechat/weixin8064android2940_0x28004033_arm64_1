package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import com.tencent.mm.ui.chatting.view.MMChattingListView;

/* loaded from: classes7.dex */
public class cg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dg f187194e;

    public cg(dg dgVar, int i16) {
        this.f187194e = dgVar;
        this.f187193d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Exception {
        dg dgVar = this.f187194e;
        int iW = ((BaseChattingUIFragment) dgVar.f187266d.f186934d.f186947d.f315265m).j0().w(1, this.f187193d);
        RemittanceSearchComponent$1 remittanceSearchComponent$1 = dgVar.f187266d;
        MMChattingListView mMChattingListView = ((ChattingUIFragment) remittanceSearchComponent$1.f186934d.f186947d.f315266n).A;
        if (mMChattingListView != null) {
            mMChattingListView.setHighLightChildNew(iW);
            remittanceSearchComponent$1.f186934d.f186947d.f315268p = false;
        }
    }
}
