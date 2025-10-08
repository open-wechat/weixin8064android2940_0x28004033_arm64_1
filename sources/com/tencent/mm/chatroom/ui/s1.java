package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s1 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f61509d;

    public s1(t1 t1Var) {
        this.f61509d = t1Var;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        ns4.f fVar = (ns4.f) bVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr[2] = str == null ? "" : str;
        objArr[3] = fVar != null ? Integer.valueOf(fVar.f314069a) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("Micromsg.RoomOpLogResult", "dealDelChatroomMemberImp errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        int i18 = this.f314069a;
        t1 t1Var = this.f61509d;
        if (i18 == 0) {
            DelChatroomMemberUI delChatroomMemberUI = t1Var.f61534e.f61570d.f61593e;
            delChatroomMemberUI.f60811r = DelChatroomMemberUI.K6(delChatroomMemberUI, t1Var.f61533d.h1(), true);
            return;
        }
        ProgressDialog progressDialog = t1Var.f61534e.f61570d.f61593e.f60812s;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        v1 v1Var = t1Var.f61534e;
        DelChatroomMemberUI delChatroomMemberUI2 = v1Var.f61570d.f61593e;
        String string = delChatroomMemberUI2.getString(R.string.ign);
        w1 w1Var = v1Var.f61570d;
        tw4.e1.x(delChatroomMemberUI2, string, "", w1Var.f61593e.getString(R.string.f46478x1), new r1(this));
        DelChatroomMemberUI delChatroomMemberUI3 = w1Var.f61593e;
        if (delChatroomMemberUI3.f60808o == 1) {
            DelChatroomMemberUI.L6(delChatroomMemberUI3, delChatroomMemberUI3.f60813t, delChatroomMemberUI3.f60809p, delChatroomMemberUI3.f60805i, w1Var.getCount(), 1, 3, t1Var.f61533d.h1());
        }
    }
}
