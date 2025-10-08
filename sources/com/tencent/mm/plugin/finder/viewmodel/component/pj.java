package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.wechat.aff.finder.FinderPrefetchManager;
import gf5.ld0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import wq4.mo2;

/* loaded from: classes2.dex */
public final class pj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f127423d;

    public pj(fl flVar) {
        this.f127423d = flVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        Object[] objArr;
        String str;
        String str2;
        boolean z16;
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fk2.x1 x1Var = fk2.x1.f230685a;
        fl flVar = this.f127423d;
        LinearLayout linearLayoutK3 = flVar.K3();
        kotlin.jvm.internal.o.f(linearLayoutK3, "access$getBackBtn(...)");
        LinearLayout linearLayoutK32 = flVar.K3();
        kotlin.jvm.internal.o.f(linearLayoutK32, "access$getBackBtn(...)");
        fk2.x1.j(x1Var, linearLayoutK3, "finder_return", "view_clk", true, fl.U3(flVar, linearLayoutK32), null, 32, null);
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        f80 f80Var = (f80) d05.z.f207384a.a(activity).a(f80.class);
        f80Var.getClass();
        mo2 mo2Var = f80.f126319p;
        boolean z17 = (mo2Var != null && mo2Var.getBoolean(0)) || (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.K9).getValue()).p()).intValue() == 1);
        boolean zB3 = f80Var.B3();
        boolean z18 = f80Var.f126320d ? true : z17 && zB3;
        if (z18) {
            f80Var.f126320d = false;
            f80.f126319p = null;
            WeakReference weakReference = f80Var.f126322f;
            if (weakReference == null || (s0Var = (c75.s0) weakReference.get()) == null || (baseFinderFeed = f80Var.f126321e) == null) {
                objArr = null;
                str = "Finder.FinderTingEntryUIC";
                str2 = ", allowShow: ";
                z16 = zB3;
            } else {
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(f80Var.getActivity(), 1, 0, true);
                o3Var.m(f80Var.getActivity().getResources().getString(R.string.nt_), f80Var.getActivity().getResources().getString(R.string.ntb));
                View viewInflate = LayoutInflater.from(f80Var.getContext()).inflate(R.layout.e7b, (ViewGroup) null, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                o3Var.u(f80Var.getActivity().getResources().getColor(R.color.a0c));
                o3Var.o(0);
                int color = f80Var.getActivity().getResources().getColor(R.color.f35601gj);
                Button button = o3Var.f198549u;
                if (button != null) {
                    button.setTextColor(color);
                }
                o3Var.j(viewInflate);
                o3Var.l(new c80(baseFinderFeed, viewInflate, f80Var));
                d80 d80Var = new d80(o3Var, f80Var, s0Var, baseFinderFeed);
                e80 e80Var = new e80(o3Var, f80Var, s0Var, baseFinderFeed);
                o3Var.D = d80Var;
                o3Var.E = e80Var;
                o3Var.A();
                Map mapD3 = f80Var.D3(baseFinderFeed);
                objArr = null;
                str = "Finder.FinderTingEntryUIC";
                str2 = ", allowShow: ";
                z16 = zB3;
                fk2.x1.j(x1Var, viewInflate, "findersleephalfpage", "view_exp", true, mapD3, null, 32, null);
                com.tencent.mm.sdk.platformtools.m2.j(str, "showGuide, feedId = " + baseFinderFeed.getItemId(), null);
            }
            FinderPrefetchManager.getInstance().markShowOnceEduTipsWithKey(ld0.emFinderNewbieGuideType_TingEntryGuide);
            com.tencent.mm.sdk.platformtools.m2.j(str, "checkCanShowGuide succ, isInSleepTime: " + z17 + str2 + z16, objArr);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTingEntryUIC", "checkCanShowGuide fail, isInSleepTime: " + z17 + ", allowShow: " + zB3, null);
        }
        if (!z18) {
            flVar.getActivity().onBackPressed();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
