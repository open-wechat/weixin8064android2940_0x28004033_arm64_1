package pg2;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.f0;
import java.util.ArrayList;
import s00.x0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f327058d;

    public n(y yVar) {
        this.f327058d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strX;
        ea.i iVarK;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f327058d;
        Fragment fragment = yVar.getFragment();
        kotlin.jvm.internal.o.d(fragment);
        d05.z zVar = d05.z.f207384a;
        String str = ((jz) zVar.b(fragment).a(jz.class)).f126832o;
        if (str == null) {
            str = "";
        }
        Intent intent = new Intent();
        intent.putExtra("key_context_id", str);
        intent.putExtra("key_click_tab_context_id", hg2.a.f261457c);
        AbsNearByFragment absNearByFragmentC3 = yVar.C3();
        if (absNearByFragmentC3 == null || (strX = absNearByFragmentC3.X()) == null) {
            strX = "";
        }
        intent.putExtra("key_click_sub_tab_context_id", strX);
        new ig2.a(yVar.getActivity()).a(intent);
        Fragment fragment2 = yVar.getFragment();
        if (fragment2 != null) {
            lf0.g gVar = new lf0.g();
            TabLayout tabLayoutE3 = yVar.E3();
            int selectedTabPosition = tabLayoutE3 != null ? tabLayoutE3.getSelectedTabPosition() : 0;
            TabLayout tabLayoutE32 = yVar.E3();
            Object obj = (tabLayoutE32 == null || (iVarK = tabLayoutE32.k(selectedTabPosition)) == null) ? null : iVarK.f219935a;
            i iVar = obj instanceof i ? (i) obj : null;
            gVar.s("tab_id", Integer.valueOf(iVar != null ? iVar.f327051c : 0));
            al2 al2VarJ3 = ((jz) zVar.b(fragment2).a(jz.class)).J3();
            FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
            boolean z16 = x8.f182599a;
            finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
            finderBroadcastEidClickStruct.u("");
            finderBroadcastEidClickStruct.p("");
            finderBroadcastEidClickStruct.B("");
            finderBroadcastEidClickStruct.y("");
            String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            finderBroadcastEidClickStruct.w(strYa);
            String string = al2VarJ3.getString(1);
            if (string == null) {
                string = "";
            }
            finderBroadcastEidClickStruct.r(string);
            ((mz.m) ((nz.q) n0.c(nz.q.class))).getClass();
            String str2 = ex1.a.f224471n;
            if (str2 == null) {
                str2 = "";
            }
            finderBroadcastEidClickStruct.q(str2);
            finderBroadcastEidClickStruct.A("");
            finderBroadcastEidClickStruct.x("");
            finderBroadcastEidClickStruct.v("");
            finderBroadcastEidClickStruct.s("more_page_search");
            finderBroadcastEidClickStruct.t(gVar.toString());
            finderBroadcastEidClickStruct.z(((v4) ((x0) n0.c(x0.class))).Md());
            finderBroadcastEidClickStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/tab/NearbyLiveSquareTabLayoutUIC$onCreate$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
