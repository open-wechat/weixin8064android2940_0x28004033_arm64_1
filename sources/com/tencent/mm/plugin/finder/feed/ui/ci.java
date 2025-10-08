package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class ci implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelfAggregationUI f104014d;

    public ci(FinderSelfAggregationUI finderSelfAggregationUI) {
        this.f104014d = finderSelfAggregationUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderSelfAggregationUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        FinderSelfAggregationUI finderSelfAggregationUI = this.f104014d;
        AppCompatActivity context = finderSelfAggregationUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        AppCompatActivity context2 = finderSelfAggregationUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        j0Var.Fd(context2, intent, 15, new ArrayList());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfAggregationUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
