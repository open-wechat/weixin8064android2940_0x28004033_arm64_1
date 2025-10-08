package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.gb0;
import wq4.tg2;

/* loaded from: classes2.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderDishesDetailUI f96142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FinderDishesDetailUI finderDishesDetailUI) {
        super(0);
        this.f96142d = finderDishesDetailUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        ?? r56;
        String wording;
        final FinderDishesDetailUI finderDishesDetailUI = this.f96142d;
        tg2 tg2Var = finderDishesDetailUI.f96099s;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (tg2Var != null) {
            m2.j(finderDishesDetailUI.f96097q, "DishesDetail size:" + tg2Var.getList(2).size(), null);
            finderDishesDetailUI.setMMTitle(tg2Var.getString(1));
            if (tg2Var.getList(2).size() > 0) {
                View viewFindViewById = finderDishesDetailUI.findViewById(R.id.dg3);
                if (viewFindViewById == null) {
                    r56 = 0;
                } else {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    r56 = 0;
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ArrayList arrayList2 = finderDishesDetailUI.f96101u;
                LinkedList<gb0> list = tg2Var.getList(2);
                kotlin.jvm.internal.o.f(list, "getDishes_detail_list(...)");
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
                for (gb0 gb0Var : list) {
                    String string = gb0Var.getString(r56);
                    kotlin.jvm.internal.o.d(string);
                    String string2 = gb0Var.getString(1);
                    kotlin.jvm.internal.o.d(string2);
                    String string3 = gb0Var.getString(2);
                    kotlin.jvm.internal.o.d(string3);
                    String string4 = gb0Var.getString(3);
                    arrayList3.add(new l22.a(string, string2, string3, string4 == null ? "" : string4, gb0Var.getInteger(4), 0));
                }
                arrayList2.addAll(arrayList3);
                int size = arrayList2.size();
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) tg2Var.getCustom(3);
                l22.a aVar = new l22.a("", "", "", (finderJumpInfo == null || (wording = finderJumpInfo.getWording()) == null) ? "" : wording, 0, 1);
                aVar.f295297m = (FinderJumpInfo) tg2Var.getCustom(3);
                arrayList2.add(size, aVar);
                WxRecyclerView wxRecyclerView = (WxRecyclerView) finderDishesDetailUI.findViewById(R.id.qib);
                if (wxRecyclerView != 0) {
                    wxRecyclerView.N(new c());
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(finderDishesDetailUI.getContext());
                    linearLayoutManager.Q(1);
                    wxRecyclerView.setLayoutManager(linearLayoutManager);
                    wxRecyclerView.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.activity.poi.ui.FinderDishesDetailUI$buildItemCoverts$1
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            return new k22.c(finderDishesDetailUI.getIntent());
                        }
                    }, arrayList2, r56));
                    wxRecyclerView.setVisibility(r56);
                    c2 adapter = wxRecyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                }
                f0Var = null;
            } else {
                finderDishesDetailUI.U6();
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            finderDishesDetailUI.U6();
        }
        return f0Var2;
    }
}
