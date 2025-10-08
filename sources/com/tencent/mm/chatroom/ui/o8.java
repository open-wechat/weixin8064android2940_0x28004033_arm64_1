package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f61435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f61436e;

    public o8(p8 p8Var, int i16) {
        this.f61436e = p8Var;
        this.f61435d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$InviteesAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p8 p8Var = this.f61436e;
        ArrayList arrayList2 = (ArrayList) p8Var.f61458d;
        int i16 = this.f61435d;
        String str = ((n8) arrayList2.get(i16)).f61414b;
        com.tencent.mm.storage.e2 e2Var = p8Var.f61461g.f60970e;
        String strI0 = e2Var != null ? e2Var.I0(((n8) ((ArrayList) p8Var.f61458d).get(i16)).f61413a) : null;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            String str2 = ((n8) ((ArrayList) p8Var.f61458d).get(i16)).f61413a;
            if (str2 == null) {
                str2 = "";
            }
            strI0 = o3VarFa.n(str2, true).l2();
        }
        SeeAccessVerifyInfoUI.K6(p8Var.f61461g, ((n8) ((ArrayList) p8Var.f61458d).get(i16)).f61413a, strI0, str, true);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SeeAccessVerifyInfoUI$InviteesAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
