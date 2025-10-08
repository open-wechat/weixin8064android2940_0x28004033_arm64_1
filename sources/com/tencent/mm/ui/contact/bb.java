package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsChatRoomMemberUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class bb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f193688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cb f193689e;

    public bb(cb cbVar, com.tencent.mm.storage.d3 d3Var) {
        this.f193689e = cbVar;
        this.f193688d = d3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SnsGroupCardAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cb cbVar = this.f193689e;
        cbVar.getClass();
        com.tencent.mm.storage.d3 d3Var = this.f193688d;
        String strH1 = d3Var.h1();
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strC = nt0.x1.c(strH1);
        int iAa = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(strH1);
        Intent intent = new Intent(cbVar.f193702d, (Class<?>) SnsChatRoomMemberUI.class);
        intent.putExtra("RoomInfo_Id", strH1);
        intent.putExtra("room_member_count", iAa);
        intent.putExtra("Add_address_titile", strC);
        intent.putExtra("room_name", d3Var.h1());
        intent.putExtra("filter_open_im", true);
        intent.putExtra("CONTACT_INFO_UI_SOURCE", cbVar.f193712h);
        Context context = cbVar.f193702d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/contact/SnsGroupCardAdapter", "goToRoomMember", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/contact/SnsGroupCardAdapter", "goToRoomMember", "(Lcom/tencent/mm/storage/Contact;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/ui/contact/SnsGroupCardAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
