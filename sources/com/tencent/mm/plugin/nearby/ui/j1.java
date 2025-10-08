package com.tencent.mm.plugin.nearby.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AddFMessageCardClickEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.w7;
import java.util.ArrayList;
import r53.i3;
import vr.v1;

/* loaded from: classes7.dex */
public class j1 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143325d;

    public j1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143325d = nearbySayHiListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        NearbySayHiListUI nearbySayHiListUI = this.f143325d;
        w7 w7Var = (w7) nearbySayHiListUI.f143284f.getItem(nearbySayHiListUI.f143285g.getHeaderViewsCount() > 0 ? i16 - nearbySayHiListUI.f143285g.getHeaderViewsCount() : i16);
        if (w7Var == null || (str = w7Var.field_content) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        h8 h8VarF = h8.f(str);
        Intent intent = new Intent();
        if (oo4.a.c()) {
            intent.putExtra("Chat_User", w7Var.field_sayhiencryptuser);
            intent.putExtra("lbs_mode", true);
            intent.putExtra("add_scene", 18);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.h(intent, nearbySayHiListUI);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("CONTACT_INFO_UI_SOURCE", 5);
            intent2.putExtra("CONTACT_INFO_UI_SUB_SOURCE", nearbySayHiListUI.f143293r ? 503 : 502);
            intent2.putExtra("Contact_User", x8.K0(h8VarF.f183435a) ? w7Var.field_sayhiuser : h8VarF.f183435a);
            intent2.putExtra("Contact_Alias", h8VarF.f183436b);
            intent2.putExtra("Contact_Nick", h8VarF.f183437c);
            intent2.putExtra("Contact_QuanPin", h8VarF.f183438d);
            intent2.putExtra("Contact_PyInitial", h8VarF.f183439e);
            intent2.putExtra("Contact_Sex", h8VarF.f183449o);
            intent2.putExtra("Contact_Signature", h8VarF.f183450p);
            intent2.putExtra("Contact_Scene", h8VarF.f183442h);
            intent2.putExtra("Contact_FMessageCard", true);
            intent2.putExtra("Contact_City", h8VarF.a());
            intent2.putExtra("Contact_Province", h8VarF.d());
            intent2.putExtra("Contact_Content", x8.K0(w7Var.field_sayhicontent) ? nearbySayHiListUI.getString(R.string.b26) : w7Var.field_sayhicontent);
            intent2.putExtra("Contact_verify_Scene", h8VarF.f183442h);
            intent2.putExtra("Contact_Uin", h8VarF.f183445k);
            intent2.putExtra("Contact_QQNick", h8VarF.f183446l);
            intent2.putExtra("Contact_Mobile_MD5", h8VarF.f183443i);
            intent2.putExtra("User_From_Fmessage", true);
            intent2.putExtra("Contact_from_msgType", 37);
            intent2.putExtra("Verify_ticket", h8VarF.f183454t);
            intent2.putExtra("Contact_Source_FMessage", h8VarF.f183442h);
            intent2.putExtra("Contact_ShowFMessageList", true);
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(h8VarF.f183435a, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) >= 0 && !d3VarN.u2()) {
                int i17 = h8VarF.f183457w;
                if (i17 == 0 || i17 == 2 || i17 == 5) {
                    intent2.putExtra("User_Verify", true);
                }
                intent2.putExtra("Contact_IsLBSFriend", true);
                intent2.putExtra("Sns_from_Scene", 18);
            }
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent2, nearbySayHiListUI);
            dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
            int i18 = h8VarF.f183449o;
            ((vf2.k) gVar).getClass();
            qh2.u.c(qh2.u.f337101a, null, null, null, null, 0L, 6L, 0L, 0L, 0L, 0L, i16 + 1, i18, 0L, 5087, null);
        }
        AddFMessageCardClickEvent addFMessageCardClickEvent = new AddFMessageCardClickEvent();
        addFMessageCardClickEvent.f51317g.getClass();
        addFMessageCardClickEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
