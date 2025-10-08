package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class d2 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f187224d;

    public d2(e2 e2Var) {
        this.f187224d = e2Var;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        String str2;
        ns4.f fVar = (ns4.f) bVar;
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        str2 = "";
        objArr[2] = str == null ? "" : str;
        objArr[3] = fVar != null ? Integer.valueOf(fVar.f314069a) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "revokeRecord errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        e2 e2Var = this.f187224d;
        ProgressDialog progressDialog = e2Var.f187300i.f187408g;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        LinkedList linkedList = e2Var.f187297f;
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ";");
        if (this.f314069a == 0) {
            e2Var.f187300i.s0(e2Var.f187295d, 4, e2Var.f187296e, linkedList.size(), linkedList.size(), 2, strC1);
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        g2 g2Var = e2Var.f187300i;
        if (zK0) {
            str = g2Var.f186947d.g().getString(R.string.igq);
        }
        if (fVar != null) {
            String str3 = fVar.f314070b;
            str2 = str3 != null ? str3 : "";
            str = fVar.f314071c;
            String string = g2Var.f186947d.g().getString(R.string.igq);
            if (str == null) {
                str = string;
            }
        }
        tw4.e1.x(g2Var.f186947d.g(), str, str2, g2Var.f186947d.g().getString(R.string.l_e), new c2(this));
        e2Var.f187300i.s0(e2Var.f187295d, 4, e2Var.f187296e, linkedList.size(), linkedList.size(), 3, strC1);
    }
}
