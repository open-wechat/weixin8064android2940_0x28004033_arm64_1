package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class t1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.d3 f61533d;

    /* renamed from: e */
    public final /* synthetic */ v1 f61534e;

    public t1(v1 v1Var, com.tencent.mm.storage.d3 d3Var) {
        this.f61534e = v1Var;
        this.f61533d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v1 v1Var = this.f61534e;
        DelChatroomMemberUI delChatroomMemberUI = v1Var.f61570d.f61593e;
        boolean z16 = delChatroomMemberUI.f60810q;
        com.tencent.mm.storage.d3 d3Var = this.f61533d;
        if (!z16) {
            DelChatroomMemberUI.K6(delChatroomMemberUI, d3Var.h1(), false);
            return;
        }
        delChatroomMemberUI.f60811r = null;
        s80.f fVarM6 = DelChatroomMemberUI.M6(delChatroomMemberUI.f60803g, delChatroomMemberUI.f60813t, 2, d3Var.h1(), new s1(this));
        DelChatroomMemberUI delChatroomMemberUI2 = v1Var.f61570d.f61593e;
        ProgressDialog progressDialog = delChatroomMemberUI2.f60812s;
        if (progressDialog == null) {
            delChatroomMemberUI2.f60812s = tw4.e1.P(delChatroomMemberUI2, delChatroomMemberUI2.getString(R.string.yv), delChatroomMemberUI2.getString(R.string.i4_), true, true, new q1(delChatroomMemberUI2, fVarM6));
        } else {
            progressDialog.show();
        }
    }
}
