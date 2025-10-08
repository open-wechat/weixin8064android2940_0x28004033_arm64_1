package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.FinderAggregationSettingUI;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class di implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelfAggregationUI f104188d;

    public di(FinderSelfAggregationUI finderSelfAggregationUI) {
        this.f104188d = finderSelfAggregationUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderSelfAggregationUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        FinderSelfAggregationUI finderSelfAggregationUI = this.f104188d;
        AppCompatActivity context = finderSelfAggregationUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        intent.setClass(finderSelfAggregationUI, FinderAggregationSettingUI.class);
        finderSelfAggregationUI.startActivityForResult(intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfAggregationUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
