package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class pu implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f112868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f112869e;

    public pu(wu wuVar, sq1 sq1Var) {
        this.f112868d = wuVar;
        this.f112869e = sq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wu wuVar = this.f112868d;
        wuVar.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(wuVar.b(), false, 1);
        sq1 sq1Var = this.f112869e;
        i1Var.f198461i = new ru(wuVar, sq1Var);
        i1Var.f198469q = new su(wuVar, sq1Var);
        i1Var.u();
        wuVar.e(2, od2.f9.f318161m, 1, sq1Var.f410100o.f412736d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
