package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Dialog;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderOriginalRequestUI f104662d;

    public qf(FinderOriginalRequestUI finderOriginalRequestUI) {
        this.f104662d = finderOriginalRequestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderOriginalRequestUI finderOriginalRequestUI = this.f104662d;
        AppCompatActivity context = finderOriginalRequestUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strE)) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Dialog dialog = finderOriginalRequestUI.f103702y;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            finderOriginalRequestUI.f103702y = tw4.e1.P(finderOriginalRequestUI.getContext(), finderOriginalRequestUI.getContext().getString(R.string.yv), finderOriginalRequestUI.getContext().getString(R.string.zq), true, false, pf.f104630d);
        }
        AppCompatActivity context2 = finderOriginalRequestUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        rg0.j1.d().g(new g32.x5(strE, true, false, np2.c.d(context2), 4, null));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderOriginalRequestUI$refreshView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
