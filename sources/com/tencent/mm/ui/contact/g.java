package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.ui.contact.AddressUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.i70;
import wq4.sj5;

/* loaded from: classes7.dex */
public class g implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193791d;

    public g(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193791d = addressUIFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        g gVar;
        String str2;
        String str3;
        String str4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        StringBuilder sb6 = new StringBuilder("onItemClick ");
        sb6.append(i16);
        AddressUI.AddressUIFragment addressUIFragment = this.f193791d;
        w45.u uVar = addressUIFragment.f193380r;
        Object objValueOf = uVar;
        if (uVar != null) {
            objValueOf = Boolean.valueOf(uVar.f388960x);
        }
        sb6.append(objValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", sb6.toString(), null);
        if (i16 == 0 && !"@biz.contact".equals(addressUIFragment.f193381s)) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 < addressUIFragment.f193377o.getHeaderViewsCount()) {
            ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int headerViewsCount = i16 - addressUIFragment.f193377o.getHeaderViewsCount();
        w45.u uVar2 = addressUIFragment.f193380r;
        if (uVar2 == null || !uVar2.f388960x) {
            com.tencent.mm.storage.g item = addressUIFragment.f193379q.getItem(headerViewsCount);
            if (item != null) {
                String strE = item.e();
                Activity context = addressUIFragment.getContext();
                if (strE != null && strE.length() > 0 && ((!com.tencent.mm.storage.d3.d4(strE) && !com.tencent.mm.storage.d3.e4(strE)) || com.tencent.mm.sdk.platformtools.i9.ContactWeCom.k(context, null))) {
                    if (com.tencent.mm.storage.d3.b4(strE)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressUI", "error, 4.5 do not contain this contact %s", strE);
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("Contact_User", strE);
                        if (nt0.b2.K(strE)) {
                            intent.putExtra("Is_group_card", true);
                        }
                        if (strE.length() > 0) {
                            f1.c(intent, strE);
                            intent.putExtra("CONTACT_INFO_UI_SOURCE", 4);
                            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
                            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(strE, 10L);
                        }
                    }
                }
            }
            ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        boolean zP = uVar2.p(headerViewsCount);
        boolean zV = addressUIFragment.f193380r.v(headerViewsCount);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "onItemClick " + zV, null);
        if (zV) {
            w45.u uVar3 = addressUIFragment.f193380r;
            uVar3.getClass();
            uVar3.x(new w45.o(uVar3, ""));
            gVar = this;
            str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            str = "onItemClick";
            str3 = "android/widget/AdapterView$OnItemClickListener";
        } else if (zP) {
            sj5 sj5VarU = addressUIFragment.f193380r.u(headerViewsCount);
            String str5 = sj5VarU.f409907d.f406577d;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str5, true);
            if (d3VarN.u2()) {
                Intent intent2 = new Intent();
                intent2.putExtra("Contact_User", str5);
                intent2.putExtra("Contact_Scene", 3);
                if (str5 != null && str5.length() > 0) {
                    if (d3VarN.o2()) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str5.concat(",3"));
                    }
                    f1.c(intent2, str5);
                    intent2.putExtra("CONTACT_INFO_UI_SOURCE", 4);
                    oq4.l.j(addressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                }
                str = "onItemClick";
                str4 = "android/widget/AdapterView$OnItemClickListener";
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
                str = "onItemClick";
                str4 = "android/widget/AdapterView$OnItemClickListener";
                intent3.putExtra("Contact_KSnsBgId", sj5VarU.f409926z.f399502f);
                intent3.putExtra("Contact_KSnsBgUrl", sj5VarU.f409926z.f399501e);
                i70 i70Var = sj5VarU.C;
                if (i70Var != null) {
                    try {
                        intent3.putExtra("Contact_customInfo", i70Var.toByteArray());
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AddressUI", e16, "", new Object[0]);
                    }
                }
                if ((sj5VarU.f409917q & 8) > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str5 + ",3");
                }
                intent3.putExtra("CONTACT_INFO_UI_SOURCE", 4);
                oq4.l.j(addressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
            }
            gVar = this;
            str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            str3 = str4;
        } else {
            str = "onItemClick";
            com.tencent.mm.storage.d3 item2 = addressUIFragment.f193380r.getItem(headerViewsCount);
            if (item2 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AddressUI", "on Contact ListView ItemClick, the item contact shoud not be null. count:%d, pos:%d ", Integer.valueOf(addressUIFragment.f193380r.getCount()), Integer.valueOf(headerViewsCount));
                ie0.a.h(this, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "android/widget/AdapterView$OnItemClickListener", str, "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                return;
            }
            gVar = this;
            str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            str3 = "android/widget/AdapterView$OnItemClickListener";
            String strH1 = item2.h1();
            if (com.tencent.mm.storage.d3.b4(strH1)) {
                Intent intent4 = new Intent(addressUIFragment.getContext(), (Class<?>) AddressUI.class);
                intent4.putExtra("Contact_GroupFilter_Type", "@biz.contact");
                AddressUI.AddressUIFragment addressUIFragment2 = gVar.f193791d;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent4);
                Collections.reverse(arrayList2);
                ie0.a.d(addressUIFragment2, arrayList2.toArray(), "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                addressUIFragment2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(addressUIFragment2, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                ie0.a.h(gVar, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", str3, str, str2);
                return;
            }
            Intent intent5 = new Intent();
            intent5.putExtra("Contact_User", strH1);
            intent5.putExtra("Contact_Scene", 3);
            intent5.putExtra("CONTACT_INFO_UI_SOURCE", 4);
            if (strH1 != null && strH1.length() > 0) {
                oq4.l.j(addressUIFragment.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent5, null);
            }
        }
        ie0.a.h(gVar, "com/tencent/mm/ui/contact/AddressUI$AddressUIFragment$12", str3, str, str2);
    }
}
