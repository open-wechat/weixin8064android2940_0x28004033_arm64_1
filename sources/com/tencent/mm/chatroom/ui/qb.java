package com.tencent.mm.chatroom.ui;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class qb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectedMemberChattingRecordUI f61494d;

    public qb(SelectedMemberChattingRecordUI selectedMemberChattingRecordUI) {
        this.f61494d = selectedMemberChattingRecordUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectedMemberChattingRecordUI selectedMemberChattingRecordUI = this.f61494d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(selectedMemberChattingRecordUI.f61064m) && nt0.w1.K(selectedMemberChattingRecordUI.f61064m)) {
            selectedMemberChattingRecordUI.f61065n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Y8(selectedMemberChattingRecordUI.f61063i);
        } else if (!nt0.w1.K(selectedMemberChattingRecordUI.f61064m)) {
            com.tencent.mm.storage.k8 k8VarKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka();
            String str = selectedMemberChattingRecordUI.f61063i;
            Cursor cursorA = k8VarKa.f183579r.a(" SELECT COUNT(*) FROM " + k8VarKa.ya(str) + " WHERE" + k8VarKa.e1(str) + k8VarKa.Ba(str) + "AND content LIKE '" + selectedMemberChattingRecordUI.f61064m + "%' ", null, 2);
            int i16 = 0;
            try {
                try {
                    if (cursorA.moveToFirst()) {
                        i16 = cursorA.getInt(0);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgInfoStorage", e16, "", new Object[0]);
                }
                cursorA.close();
                selectedMemberChattingRecordUI.f61065n = i16;
            } catch (Throwable th6) {
                cursorA.close();
                throw th6;
            }
        }
        if (selectedMemberChattingRecordUI.isFinishing() || selectedMemberChattingRecordUI.isDestroyed()) {
            return;
        }
        selectedMemberChattingRecordUI.runOnUiThread(new pb(this));
    }
}
