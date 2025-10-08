package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SeeAccessVerifyInfoUI f61278d;

    public h8(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI) {
        this.f61278d = seeAccessVerifyInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        SeeAccessVerifyInfoUI seeAccessVerifyInfoUI = this.f61278d;
        String str = seeAccessVerifyInfoUI.f60978p;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        String strS0 = d3VarN.S0();
        com.tencent.mm.storage.e2 e2Var = seeAccessVerifyInfoUI.f60970e;
        String strI0 = e2Var != null ? e2Var.I0(seeAccessVerifyInfoUI.f60978p) : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.l2();
        }
        SeeAccessVerifyInfoUI.K6(seeAccessVerifyInfoUI, seeAccessVerifyInfoUI.f60978p, strI0, strS0, false);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
