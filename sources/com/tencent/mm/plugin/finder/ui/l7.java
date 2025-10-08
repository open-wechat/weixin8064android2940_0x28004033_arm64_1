package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderKitUI f121778d;

    public l7(FinderKitUI finderKitUI) {
        this.f121778d = finderKitUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderKitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(this.f121778d);
        b4Var.f198353c = "\u975e\u7d2b\u7248\u4e0d\u652f\u6301\u8986\u76d6\u66f4\u65b0";
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderKitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
