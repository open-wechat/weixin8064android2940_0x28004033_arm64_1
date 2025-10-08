package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class l8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m8 f61367a;

    public l8(m8 m8Var) {
        this.f61367a = m8Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        SeeAccessVerifyInfoUI seeAccessVerifyInfoUI = this.f61367a.f61386d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = seeAccessVerifyInfoUI.F;
        if (r3Var != null && r3Var.isShowing()) {
            seeAccessVerifyInfoUI.F.dismiss();
        }
        tl.a aVarB = tl.a.b(fVar.f66522c);
        if (aVarB != null) {
            aVarB.c(seeAccessVerifyInfoUI, null, null);
        } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            if (fVar.f66524e.getType() == 774) {
                com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(seeAccessVerifyInfoUI.f60982t, seeAccessVerifyInfoUI.f60981s);
                if (i8VarCh != null) {
                    i8VarCh.t1(i8VarCh.F | 128);
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Db(i8VarCh.P0(), i8VarCh);
                    seeAccessVerifyInfoUI.D.setBackgroundResource(R.drawable.f37866jr);
                    seeAccessVerifyInfoUI.D.setTextColor(seeAccessVerifyInfoUI.getResources().getColor(R.color.f36047t5));
                    seeAccessVerifyInfoUI.D.setText(seeAccessVerifyInfoUI.getString(R.string.f48107fw3));
                    seeAccessVerifyInfoUI.D.setEnabled(false);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 23L, 1L, true);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SeeAccessVerifyInfoUI", "msgInfo == null mMsgLocalId:%s", Long.valueOf(seeAccessVerifyInfoUI.f60981s));
                }
            }
        } else if (fVar.f66524e.getType() == 774) {
            Object[] objArr = new Object[4];
            objArr[0] = 774;
            objArr[1] = Integer.valueOf(fVar.f66521b);
            objArr[2] = Integer.valueOf(fVar.f66520a);
            String str = fVar.f66522c;
            if (str == null) {
                str = "";
            }
            objArr[3] = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeAccessVerifyInfoUI", "scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
            tw4.e1.r(seeAccessVerifyInfoUI.getContext(), seeAccessVerifyInfoUI.getString(R.string.f45768bw), seeAccessVerifyInfoUI.getString(R.string.f46545yv));
        }
        return null;
    }
}
