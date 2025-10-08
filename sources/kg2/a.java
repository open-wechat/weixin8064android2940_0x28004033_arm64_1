package kg2;

import android.view.View;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.nearby.live.square.find.FinderLiveFindPageFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import d05.z;
import ea.i;
import iw1.f0;
import java.util.ArrayList;
import lf0.g;
import s00.x0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public long f289159d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveFindPageFragment f289160e;

    public a(FinderLiveFindPageFragment finderLiveFindPageFragment) {
        this.f289160e = finderLiveFindPageFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i iVarK;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = jCurrentTimeMillis - this.f289159d < ((long) 500);
        this.f289159d = jCurrentTimeMillis;
        if (z16) {
            m2.j("NearbyLiveSquareFragment", "fast click, too fast guys.", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        FinderLiveFindPageFragment finderLiveFindPageFragment = this.f289160e;
        finderLiveFindPageFragment.f0();
        if (finderLiveFindPageFragment.getActivity() != null) {
            al2 al2VarJ3 = ((jz) z.f207384a.b(finderLiveFindPageFragment).a(jz.class)).J3();
            g gVar = new g();
            View view2 = finderLiveFindPageFragment.f193371h;
            TabLayout tabLayout = view2 != null ? (TabLayout) view2.findViewById(R.id.nv8) : null;
            Object obj = (tabLayout == null || (iVarK = tabLayout.k(tabLayout != null ? tabLayout.getSelectedTabPosition() : 0)) == null) ? null : iVarK.f219935a;
            pg2.i iVar = obj instanceof pg2.i ? (pg2.i) obj : null;
            gVar.s("tab_id", Integer.valueOf(iVar != null ? iVar.f327051c : 0));
            FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
            boolean z17 = x8.f182599a;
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
            finderBroadcastEidClickStruct.q("94");
            finderBroadcastEidClickStruct.A("");
            finderBroadcastEidClickStruct.x("");
            finderBroadcastEidClickStruct.v("");
            finderBroadcastEidClickStruct.s("more_page_star_live");
            finderBroadcastEidClickStruct.t(gVar.toString());
            finderBroadcastEidClickStruct.z(((v4) ((x0) n0.c(x0.class))).Md());
            finderBroadcastEidClickStruct.k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/find/FinderLiveFindPageFragment$onCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
