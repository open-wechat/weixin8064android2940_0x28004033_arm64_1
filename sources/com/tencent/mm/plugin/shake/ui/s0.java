package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ShakeActionReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h8;
import com.tencent.mm.storage.m9;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import nt0.n8;
import vr.v1;

/* loaded from: classes7.dex */
public class s0 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152579d;

    public s0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152579d = shakeSayHiListUI;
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
        ie0.a.b("com/tencent/mm/plugin/shake/ui/ShakeSayHiListUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        m9 m9Var = (m9) this.f152579d.f152461f.getItem(i16);
        if (m9Var == null || (str = m9Var.field_content) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeSayHiListUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        h8 h8VarF = h8.f(str);
        Intent intent = new Intent();
        intent.putExtra("Contact_User", h8VarF.f183435a);
        intent.putExtra("Contact_Encryptusername", h8VarF.f183458x);
        intent.putExtra("Contact_Alias", h8VarF.f183436b);
        intent.putExtra("Contact_Nick", h8VarF.f183437c);
        intent.putExtra("Contact_QuanPin", h8VarF.f183438d);
        intent.putExtra("Contact_PyInitial", h8VarF.f183439e);
        intent.putExtra("Contact_Sex", h8VarF.f183449o);
        intent.putExtra("Contact_Signature", h8VarF.f183450p);
        intent.putExtra("Contact_Scene", h8VarF.f183442h);
        intent.putExtra("Contact_FMessageCard", true);
        intent.putExtra("Contact_City", h8VarF.a());
        intent.putExtra("Contact_Province", h8VarF.d());
        intent.putExtra("Contact_Content", x8.K0(m9Var.field_sayhicontent) ? this.f152579d.getString(R.string.b26) : m9Var.field_sayhicontent);
        intent.putExtra("Contact_verify_Scene", h8VarF.f183442h);
        intent.putExtra("Contact_Uin", h8VarF.f183445k);
        intent.putExtra("Contact_QQNick", h8VarF.f183446l);
        intent.putExtra("Contact_Mobile_MD5", h8VarF.f183443i);
        intent.putExtra("User_From_Fmessage", true);
        intent.putExtra("Contact_from_msgType", 37);
        intent.putExtra("Verify_ticket", h8VarF.f183454t);
        intent.putExtra("Contact_ShowFMessageList", true);
        intent.putExtra("Contact_Source_FMessage", h8VarF.f183442h);
        d3 d3VarN = ((o3) n8.b().r()).n(h8VarF.f183435a, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) >= 0 && !d3VarN.u2()) {
            int i17 = h8VarF.f183457w;
            if (i17 == 0 || i17 == 2 || i17 == 5) {
                intent.putExtra("User_Verify", true);
            }
            intent.putExtra("Contact_IsLBSFriend", true);
            intent.putExtra("Sns_from_Scene", 18);
        }
        intent.putExtra("CONTACT_INFO_UI_SOURCE", 31);
        intent.putExtra("CONTACT_INFO_UI_SUB_SOURCE", this.f152579d.getIntent().getBooleanExtra("IntentNewSayHiMsg", false) ? 3101 : 3103);
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.i(intent, this.f152579d);
        ShakeActionReportStruct shakeActionReportStruct = new ShakeActionReportStruct();
        shakeActionReportStruct.f57410h = i16 + 1;
        shakeActionReportStruct.f57408f = shakeActionReportStruct.b("ToUsername", h8VarF.f183435a, true);
        shakeActionReportStruct.f57413k = x8.K0(h8VarF.f183450p) ? 1L : 2L;
        shakeActionReportStruct.f57411i = h8VarF.f183449o;
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(shakeActionReportStruct, 151);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/ShakeSayHiListUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
