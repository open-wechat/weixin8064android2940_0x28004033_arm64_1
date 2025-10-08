package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderHotSearchUI f104953d;

    public z5(FinderHotSearchUI finderHotSearchUI) {
        this.f104953d = finderHotSearchUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderHotSearchUI$initSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderHotSearchUI.f103491s;
        FinderHotSearchUI finderHotSearchUI = this.f104953d;
        finderHotSearchUI.getClass();
        Intent intent = new Intent();
        fz.e(jz.f126821y1, finderHotSearchUI, intent, 0L, null, 0, 0, false, 0, 252, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context = finderHotSearchUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ed(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderHotSearchUI$initSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
