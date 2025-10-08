package hm3;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.voipRingToneRecommendReportStruct;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import jm3.s;
import ph5.d0;
import tw4.t4;

/* loaded from: classes9.dex */
public final class d implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingtoneHistoryUI f263361d;

    public d(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263361d = ringtoneHistoryUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        RingtoneHistoryUI activity = this.f263361d;
        if (itemId == R.id.pyz) {
            RingtoneHistoryUI.L6(activity);
            return;
        }
        if (itemId == R.id.pyy) {
            kotlin.jvm.internal.o.g(activity, "activity");
            z zVar = z.f207384a;
            com.tencent.mm.plugin.ringtone.uic.f fVar = (com.tencent.mm.plugin.ringtone.uic.f) zVar.a(activity).a(com.tencent.mm.plugin.ringtone.uic.f.class);
            ArrayList arrayList = ((zl3.b) zVar.a(activity).a(zl3.b.class)).f446166h;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((vl3.g) next).f384325d.f438791n != null) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                vl3.g gVar = (vl3.g) it5.next();
                gVar.f384329h = true;
                arrayList3.add(gVar);
            }
            final ArrayList arrayList4 = new ArrayList(arrayList3);
            fVar.getClass();
            voipRingToneRecommendReportStruct voipringtonerecommendreportstruct = new voipRingToneRecommendReportStruct();
            voipringtonerecommendreportstruct.f60275g = 13L;
            voipringtonerecommendreportstruct.f60290v = voipringtonerecommendreportstruct.b("extrainfo", "", true);
            voipringtonerecommendreportstruct.k();
            pg pgVarA = qg.a(fVar.getActivity());
            AppCompatActivity activity2 = fVar.getActivity();
            int i17 = pgVarA.f196355b;
            int i18 = i17 / 2;
            v1 v1Var = new v1(activity2, i18);
            View viewInflate = LayoutInflater.from(fVar.getActivity()).inflate(R.layout.f45424dd4, (ViewGroup) null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            constraintLayout.setMaxHeight((i17 * 3) / 4);
            constraintLayout.setMinHeight(i18);
            v1Var.f198635z = true;
            View viewFindViewById = viewInflate.findViewById(R.id.pur);
            WxRecyclerView wxRecyclerView = (WxRecyclerView) viewInflate.findViewById(R.id.q1u);
            final View viewFindViewById2 = viewInflate.findViewById(R.id.ptn);
            viewFindViewById.setOnClickListener(new com.tencent.mm.plugin.ringtone.uic.a(v1Var));
            viewFindViewById2.setOnClickListener(new com.tencent.mm.plugin.ringtone.uic.d(v1Var, arrayList4, fVar));
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(fVar.getActivity(), 1, false));
            wxRecyclerView.N(new s(fVar.getActivity()));
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.ringtone.uic.RingtoneAddTingUIC$addRingtoneToTingList$3
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new vl3.s(new e(arrayList4, viewFindViewById2));
                }
            }, arrayList4, false);
            View viewInflate2 = LayoutInflater.from(fVar.getActivity()).inflate(R.layout.bs5, (ViewGroup) null);
            View viewFindViewById3 = viewInflate2.findViewById(R.id.ili);
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC", "addRingtoneToTingList", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC", "addRingtoneToTingList", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = viewInflate2.findViewById(R.id.ilg);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC", "addRingtoneToTingList", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC", "addRingtoneToTingList", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate2.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            n0.L(wxRecyclerAdapter, viewInflate2, viewInflate2.hashCode(), false, 4, null);
            wxRecyclerView.setAdapter(wxRecyclerAdapter);
            if (arrayList4.isEmpty()) {
                viewFindViewById2.setEnabled(false);
            } else {
                viewFindViewById2.setEnabled(true);
            }
            v1Var.k(viewInflate);
            v1Var.d(true);
            v1Var.q();
        }
    }
}
