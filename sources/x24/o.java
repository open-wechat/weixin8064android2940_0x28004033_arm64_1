package x24;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.subapp.ui.pluginapp.ContactSearchResultUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e9;
import com.tencent.mm.storage.o3;
import java.io.IOException;
import java.util.ArrayList;
import nt0.n8;
import wq4.i70;
import wq4.ok5;
import wq4.sj5;

/* loaded from: classes7.dex */
public class o implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f419557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactSearchResultUI f419558e;

    public o(ContactSearchResultUI contactSearchResultUI, int i16) {
        this.f419558e = contactSearchResultUI;
        this.f419557d = i16;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ContactSearchResultUI contactSearchResultUI = this.f419558e;
        int headerViewsCount = i16 - contactSearchResultUI.f162519e.getHeaderViewsCount();
        if (headerViewsCount < 0 || headerViewsCount >= contactSearchResultUI.f162519e.getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (headerViewsCount >= contactSearchResultUI.f162520f.size()) {
            ok5 ok5Var = (ok5) contactSearchResultUI.f162521g.get(i16 - contactSearchResultUI.f162520f.size());
            contactSearchResultUI.getClass();
            Intent intent = new Intent();
            int i17 = ok5Var.f406633o;
            vj.p.b(intent, ok5Var, 2 == i17 ? 15 : 1 == i17 ? 1 : 0);
            oq4.l.j(contactSearchResultUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        sj5 sj5Var = (sj5) contactSearchResultUI.f162520f.get(headerViewsCount);
        String str = sj5Var.f409907d.f406577d;
        d3 d3VarN = ((o3) n8.b().r()).n(str, true);
        if (d3VarN.u2()) {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", str);
            intent2.putExtra("Contact_Scene", 3);
            if (str != null && str.length() > 0) {
                if (d3VarN.o2()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, str.concat(",35"));
                    intent2.putExtra("Contact_Scene", 35);
                }
                oq4.l.j(contactSearchResultUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
            }
        } else {
            if ((sj5Var.f409917q & 8) > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, sj5Var.f409907d.f406577d + ",35");
            }
            Intent intent3 = new Intent();
            intent3.putExtra("Contact_User", sj5Var.f409907d.f406577d);
            intent3.putExtra("Contact_Alias", sj5Var.f409920t);
            intent3.putExtra("Contact_Nick", sj5Var.f409908e.f406577d);
            intent3.putExtra("Contact_Signature", sj5Var.f409915o);
            intent3.putExtra("Contact_RegionCode", e9.q(sj5Var.A, sj5Var.f409913m, sj5Var.f409914n));
            intent3.putExtra("Contact_Sex", sj5Var.f409911h);
            intent3.putExtra("Contact_VUser_Info", sj5Var.f409918r);
            intent3.putExtra("Contact_VUser_Info_Flag", sj5Var.f409917q);
            intent3.putExtra("Contact_KWeibo_flag", sj5Var.f409922v);
            intent3.putExtra("Contact_KWeibo", sj5Var.f409919s);
            intent3.putExtra("Contact_KWeiboNick", sj5Var.f409921u);
            intent3.putExtra("Contact_KSnsIFlag", sj5Var.f409926z.f399500d);
            intent3.putExtra("Contact_KSnsBgId", sj5Var.f409926z.f399502f);
            intent3.putExtra("Contact_KSnsBgUrl", sj5Var.f409926z.f399501e);
            intent3.putExtra("Contact_Scene", 35);
            int i18 = this.f419557d;
            if (i18 != 0) {
                intent3.putExtra("add_more_friend_search_scene", i18);
            }
            i70 i70Var = sj5Var.C;
            if (i70Var != null) {
                try {
                    intent3.putExtra("Contact_customInfo", i70Var.toByteArray());
                } catch (IOException e16) {
                    m2.n("MicroMsg.ContactSearchResultUI", e16, "", new Object[0]);
                }
            }
            if ((sj5Var.f409917q & 8) > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10298, sj5Var.f409907d.f406577d + ",35");
            }
            oq4.l.j(contactSearchResultUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchResultUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
