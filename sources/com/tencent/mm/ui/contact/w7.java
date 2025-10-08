package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.i70;
import wq4.sj5;

/* loaded from: classes7.dex */
public class w7 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194287d;

    public w7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194287d = openIMAddressUIFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String strE;
        w7 w7Var;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        StringBuilder sb6 = new StringBuilder("onItemClick ");
        sb6.append(i16);
        OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment = this.f194287d;
        w45.u uVar = openIMAddressUIFragment.f193596g;
        Object objValueOf = uVar;
        if (uVar != null) {
            objValueOf = Boolean.valueOf(uVar.f388960x);
        }
        sb6.append(objValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", sb6.toString(), null);
        int headerViewsCount = i16 - openIMAddressUIFragment.f193594e.getHeaderViewsCount();
        w45.u uVar2 = openIMAddressUIFragment.f193596g;
        if (uVar2 == null || !uVar2.f388960x) {
            com.tencent.mm.storage.g item = openIMAddressUIFragment.f193595f.getItem(headerViewsCount);
            if (item != null && (strE = item.e()) != null && strE.length() > 0) {
                if (com.tencent.mm.storage.d3.b4(strE)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenIMAddressUI", "error, 4.5 do not contain this contact %s", strE);
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("Contact_User", strE);
                    if (nt0.b2.K(strE)) {
                        intent.putExtra("Is_group_card", true);
                    }
                    if (strE.length() > 0) {
                        f1.c(intent, strE);
                        oq4.l.j(openIMAddressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean zP = uVar2.p(headerViewsCount);
        boolean zV = openIMAddressUIFragment.f193596g.v(headerViewsCount);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMAddressUI", "onItemClick " + zV, null);
        if (zV) {
            w45.u uVar3 = openIMAddressUIFragment.f193596g;
            uVar3.getClass();
            uVar3.x(new w45.o(uVar3, ""));
            w7Var = this;
            str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
        } else if (zP) {
            sj5 sj5VarU = openIMAddressUIFragment.f193596g.u(headerViewsCount);
            String str3 = sj5VarU.f409907d.f406577d;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str3, true);
            if (d3VarN.u2()) {
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", str3);
                intent2.putExtra("Contact_Scene", 3);
                if (str3 != null && str3.length() > 0) {
                    if (d3VarN.o2()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str3.concat(",3"));
                    }
                    f1.c(intent2, str3);
                    oq4.l.j(openIMAddressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                }
                str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("Contact_User", sj5VarU.f409907d.f406577d);
                intent3.putExtra("Contact_Alias", sj5VarU.f409920t);
                intent3.putExtra("Contact_Nick", sj5VarU.f409908e.f406577d);
                intent3.putExtra("Contact_Signature", sj5VarU.f409915o);
                intent3.putExtra("Contact_RegionCode", com.tencent.mm.storage.e9.q(sj5VarU.A, sj5VarU.f409913m, sj5VarU.f409914n));
                intent3.putExtra("Contact_Sex", sj5VarU.f409911h);
                intent3.putExtra("Contact_VUser_Info", sj5VarU.f409918r);
                intent3.putExtra("Contact_VUser_Info_Flag", sj5VarU.f409917q);
                intent3.putExtra("Contact_KWeibo_flag", sj5VarU.f409922v);
                intent3.putExtra("Contact_KWeibo", sj5VarU.f409919s);
                intent3.putExtra("Contact_KWeiboNick", sj5VarU.f409921u);
                intent3.putExtra("Contact_KSnsIFlag", sj5VarU.f409926z.f399500d);
                str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
                intent3.putExtra("Contact_KSnsBgId", sj5VarU.f409926z.f399502f);
                intent3.putExtra("Contact_KSnsBgUrl", sj5VarU.f409926z.f399501e);
                i70 i70Var = sj5VarU.C;
                if (i70Var != null) {
                    try {
                        intent3.putExtra("Contact_customInfo", i70Var.toByteArray());
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenIMAddressUI", e16, "", new Object[0]);
                    }
                }
                if ((sj5VarU.f409917q & 8) > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str3 + ",3");
                }
                oq4.l.j(openIMAddressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
            }
            w7Var = this;
            str = str2;
        } else {
            com.tencent.mm.storage.d3 item2 = openIMAddressUIFragment.f193596g.getItem(headerViewsCount);
            if (item2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenIMAddressUI", "on Contact ListView ItemClick, the item contact shoud not be null. count:%d, pos:%d ", Integer.valueOf(openIMAddressUIFragment.f193596g.getCount()), Integer.valueOf(headerViewsCount));
                ie0.a.h(this, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            w7Var = this;
            str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            String strH1 = item2.h1();
            if (com.tencent.mm.storage.d3.b4(strH1)) {
                Intent intent4 = new Intent(openIMAddressUIFragment.getContext(), (Class<?>) OpenIMAddressUI.class);
                intent4.putExtra("Contact_GroupFilter_Type", "@biz.contact");
                OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment2 = w7Var.f194287d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent4);
                Collections.reverse(arrayList2);
                ie0.a.d(openIMAddressUIFragment2, arrayList2.toArray(), "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                openIMAddressUIFragment2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(openIMAddressUIFragment2, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(w7Var, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
                return;
            }
            Intent intent5 = new Intent();
            intent5.putExtra("Contact_User", strH1);
            intent5.putExtra("Contact_Scene", 3);
            if (strH1 != null && strH1.length() > 0) {
                oq4.l.j(openIMAddressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent5, null);
            }
        }
        ie0.a.h(w7Var, "com/tencent/mm/ui/contact/OpenIMAddressUI$OpenIMAddressUIFragment$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
    }
}
