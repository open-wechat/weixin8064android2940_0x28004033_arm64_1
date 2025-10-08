package com.tencent.mm.plugin.setting.ui.setting;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g8 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d */
    public int f151603d;

    /* renamed from: e */
    public final /* synthetic */ SettingsAuthUI f151604e;

    public g8(SettingsAuthUI settingsAuthUI) {
        this.f151604e = settingsAuthUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        SettingsAuthUI settingsAuthUI = this.f151604e;
        y7 y7Var = settingsAuthUI.f150939o;
        boolean z16 = false;
        if (y7Var != null && y7Var.v()) {
            z16 = true;
        }
        float f16 = 0.0f;
        if (z16) {
            settingsAuthUI.getMMTitleView().setAlpha(0.0f);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
            return;
        }
        int i18 = this.f151603d + i17;
        this.f151603d = i18;
        if (i18 >= settingsAuthUI.f150935h) {
            f16 = i18 > settingsAuthUI.f150936i ? 1.0f : ((i18 - r9) * 1.0f) / (r4 - r9);
        }
        settingsAuthUI.getMMTitleView().setAlpha(f16);
        Integer num = settingsAuthUI.f150941q;
        kotlin.jvm.internal.o.d(num);
        settingsAuthUI.setActionbarColor(com.tencent.mm.ui.gk.a(num.intValue(), (int) (f16 * 100)));
        com.tencent.mm.ui.y9 controller = settingsAuthUI.getController();
        Integer num2 = settingsAuthUI.f150941q;
        kotlin.jvm.internal.o.d(num2);
        controller.H0(num2.intValue());
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$onCreate$3$4", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
