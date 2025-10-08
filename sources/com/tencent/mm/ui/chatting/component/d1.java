package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d1 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f187223d;

    public d1(e1 e1Var) {
        this.f187223d = e1Var;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChatroomComponent", "dealDelChatroomMemberImp errType:%s errCode:%s errMsg:%s ret:%s", objArr);
        int i18 = this.f314069a;
        e1 e1Var = this.f187223d;
        if (i18 == 0) {
            g2 g2Var = e1Var.f187294m;
            g2Var.f187415q = g2.i0(g2Var, e1Var.f187289e, e1Var.f187290f, e1Var.f187292h, e1Var.f187293i, e1Var.f187291g, true);
            return;
        }
        ProgressDialog progressDialog = e1Var.f187294m.f187409h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        g2 g2Var2 = e1Var.f187294m;
        tw4.e1.x(g2Var2.f186947d.g(), g2Var2.f186947d.g().getString(R.string.ign), "", g2Var2.f186947d.g().getString(R.string.f46478x1), new c1(this));
        if (e1Var.f187291g == 1) {
            g2Var2.s0(e1Var.f187289e, g2Var2.f187414p.intValue(), e1Var.f187290f, e1Var.f187292h.size(), 1, 3, (String) e1Var.f187290f.get(0));
        }
    }
}
