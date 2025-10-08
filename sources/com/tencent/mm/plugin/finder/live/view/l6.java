package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.yd;
import com.tencent.mm.plugin.finder.view.FinderLiveDarkModePicker;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n6 f110092d;

    public l6(n6 n6Var) {
        this.f110092d = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n6 n6Var = this.f110092d;
        yd ydVar = n6Var.f110161v;
        if (ydVar == null) {
            ydVar = new yd(n6Var.f111732d);
            ydVar.f113691h = new m6(n6Var);
        }
        n6Var.f110161v = ydVar;
        int i16 = n6Var.f110163x;
        ydVar.u();
        FinderLiveDarkModePicker finderLiveDarkModePicker = ydVar.f113692i;
        if (finderLiveDarkModePicker == null) {
            kotlin.jvm.internal.o.o("picker");
            throw null;
        }
        finderLiveDarkModePicker.c(i16 - 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveFansClubAnnouncementVisibilityPanel$initContentView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
