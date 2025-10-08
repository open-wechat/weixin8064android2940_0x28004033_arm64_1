package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes13.dex */
public class o extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f90247d = new n(this);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90248e;

    public o(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90248e = chooseMsgFileUI;
    }

    public void b(boolean z16) throws Resources.NotFoundException {
        Runnable runnable = this.f90247d;
        ChooseMsgFileUI chooseMsgFileUI = this.f90248e;
        if (!z16) {
            chooseMsgFileUI.f90220p.removeCallbacks(runnable);
            chooseMsgFileUI.f90220p.postDelayed(runnable, 256L);
            return;
        }
        chooseMsgFileUI.f90220p.removeCallbacks(runnable);
        if (chooseMsgFileUI.f90220p.getVisibility() != 0) {
            chooseMsgFileUI.f90220p.clearAnimation();
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(chooseMsgFileUI.getContext(), R.anim.f34630bc);
            chooseMsgFileUI.f90220p.setVisibility(0);
            chooseMsgFileUI.f90220p.startAnimation(animationLoadAnimation);
        }
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$10", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (1 == i16) {
            b(true);
        } else if (i16 == 0) {
            b(false);
        }
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            int iW = ((LinearLayoutManager) recyclerView.getLayoutManager()).w();
            ChooseMsgFileUI chooseMsgFileUI = this.f90248e;
            if (iW == 0 && !chooseMsgFileUI.f90228x) {
                chooseMsgFileUI.f90217m.c(false, chooseMsgFileUI.f90214g, chooseMsgFileUI.f90216i);
            }
            chooseMsgFileUI.f90228x = false;
            vu0.a.b().n(i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$10", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$10", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ChooseMsgFileUI chooseMsgFileUI = this.f90248e;
        fo1.a aVarV = chooseMsgFileUI.f90217m.f90180d.v(((LinearLayoutManager) chooseMsgFileUI.f90217m.b(chooseMsgFileUI)).w());
        if (aVarV == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$10", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        long jG = aVarV.g();
        u2 u2Var = go1.d.f254804a;
        String strD = com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(jG), a3.f181960a);
        TextView textView = chooseMsgFileUI.f90220p;
        boolean z16 = x8.f182599a;
        if (strD == null) {
            strD = "";
        }
        textView.setText(strD);
        ie0.a.h(this, "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI$10", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
