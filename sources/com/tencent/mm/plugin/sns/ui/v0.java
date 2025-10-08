package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import vz0.s$$a;

/* loaded from: classes4.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AtContactWidget f160737d;

    public v0(AtContactWidget atContactWidget) {
        this.f160737d = atContactWidget;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.AtContactWidget$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/AtContactWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AtContactWidget.f156505p;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        final AtContactWidget atContactWidget = this.f160737d;
        View view2 = atContactWidget.f156507e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        View viewFindViewById = view2.findViewById(R.id.a5n);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/AtContactWidget$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/AtContactWidget$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (com.tencent.mm.plugin.sns.model.j4.b() || com.tencent.mm.plugin.sns.model.j4.c()) {
            com.tencent.mm.sdk.platformtools.r4.G().x("sns_with_together_at_contact_red", 1);
            com.tencent.mm.sdk.platformtools.r4.G().x("sns_with_together_at_contact_red_second_version", 1);
        }
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        SnsMethodCalculate.markStartTimeMs("addContact", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        if (atContactWidget.f156513n == null) {
            atContactWidget.f156513n = new LinkedList();
        }
        SnsUploadConfigView snsUploadConfigView = atContactWidget.f156512m;
        if (snsUploadConfigView == null || snsUploadConfigView.getPrivated() <= 0) {
            SnsMethodCalculate.markStartTimeMs("dealAddWithContact", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            Intent intent = new Intent();
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_withta_select_conversation, 0);
            if (com.tencent.mm.plugin.sns.model.j4.a() && iSa == 1) {
                SnsMethodCalculate.markStartTimeMs("showTeachDialog", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_withta_show_teach_dialog, false) && com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").getBoolean("SnsMMKVWithTaTeachDialog", true)) {
                    com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").C("SnsMMKVWithTaTeachDialog", false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AtContactWiget", "showTeachDialog", null);
                    com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(atContactWidget.getContext(), 2, 3);
                    o3Var.w(atContactWidget.getResources().getString(R.string.vi));
                    o3Var.F = new s$$a(o3Var);
                    o3Var.l(new com.tencent.mm.ui.widget.dialog.m3() { // from class: com.tencent.mm.plugin.sns.ui.AtContactWidget$$a
                        @Override // com.tencent.mm.ui.widget.dialog.m3
                        public final void dismiss() {
                            int i17 = AtContactWidget.f156505p;
                            atContactWidget.c();
                        }
                    });
                    o3Var.v(1);
                    o3Var.x(atContactWidget.getResources().getColor(R.color.aax));
                    o3Var.i(R.layout.cte);
                    o3Var.s(LayoutInflater.from(atContactWidget.getContext()).inflate(R.layout.ctf, (ViewGroup) null));
                    o3Var.A();
                    SnsMethodCalculate.markEndTimeMs("showTeachDialog", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                } else {
                    atContactWidget.c();
                    SnsMethodCalculate.markEndTimeMs("showTeachDialog", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
                }
            } else {
                intent.putExtra("Contact_Compose", true);
                intent.putExtra("List_Type", 1);
                if (com.tencent.mm.plugin.sns.model.j4.a()) {
                    intent.putExtra("Add_address_titile", atContactWidget.f156506d.getString(R.string.jgi));
                    intent.putExtra("address_ui_sub_title", atContactWidget.f156506d.getString(R.string.jhh));
                    intent.putExtra("footer_tip", atContactWidget.f156506d.getString(R.string.jhf));
                    intent.putExtra("no_result_tip", atContactWidget.f156506d.getString(R.string.j8y));
                } else {
                    intent.putExtra("Add_address_titile", atContactWidget.f156506d.getString(R.string.jhl));
                }
                intent.putExtra("Contact_GroupFilter_Type", "@micromsg.qq.com");
                intent.putExtra("Block_list", nt0.w1.s());
                intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(atContactWidget.f156513n, ","));
                intent.putExtra("sns_address_count", 0);
                com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
                Activity activity = atContactWidget.f156506d;
                p7Var.getClass();
                if (activity != null) {
                    intent.setClassName(activity, "com.tencent.mm.ui.contact.SnsAddressUI");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(6);
                    arrayList3.add(intent);
                    Collections.reverse(arrayList3);
                    ie0.a.k(activity, arrayList3.toArray(), "com/tencent/mm/app/WorkerUICallbackImpl", "startSnsAddressUIForResult", "(Landroid/content/Intent;Landroid/app/Activity;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                }
            }
            SnsMethodCalculate.markEndTimeMs("dealAddWithContact", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
            SnsMethodCalculate.markEndTimeMs("addContact", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        } else {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(atContactWidget.getContext());
            r1Var.t(atContactWidget.f156506d.getString(R.string.jdy));
            r1Var.m(R.string.l_e);
            r1Var.o();
            SnsMethodCalculate.markEndTimeMs("addContact", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.AtContactWidget");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/AtContactWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.AtContactWidget$1");
    }
}
