package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class sb implements tw4.f4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SelectedMemberChattingRecordUI f61529a;

    public sb(SelectedMemberChattingRecordUI selectedMemberChattingRecordUI) {
        this.f61529a = selectedMemberChattingRecordUI;
    }

    @Override // tw4.f4
    public void onLoadMore() {
        SelectedMemberChattingRecordUI selectedMemberChattingRecordUI = this.f61529a;
        ub ubVar = selectedMemberChattingRecordUI.f61062h;
        if (ubVar != null) {
            ubVar.f61563r -= 16;
            SelectedMemberChattingRecordUI selectedMemberChattingRecordUI2 = ubVar.f61566u;
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(selectedMemberChattingRecordUI2.f61064m);
            int i16 = ubVar.f61564s;
            String str = ubVar.f61561p;
            if (!zK0 && nt0.w1.K(selectedMemberChattingRecordUI2.f61064m)) {
                ubVar.s(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s5(str, i16 - ubVar.f61563r));
            } else if (!nt0.w1.K(selectedMemberChattingRecordUI2.f61064m)) {
                ubVar.s(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Q4(str, ubVar.f61562q, i16 - ubVar.f61563r));
            }
            selectedMemberChattingRecordUI.f61062h.notifyDataSetChanged();
        }
    }
}
