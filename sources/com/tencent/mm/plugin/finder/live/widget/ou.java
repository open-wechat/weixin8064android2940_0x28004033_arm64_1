package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class ou implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f112757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f112758e;

    public ou(wu wuVar, sq1 sq1Var) {
        this.f112757d = wuVar;
        this.f112758e = sq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wu wuVar = this.f112757d;
        sq1 sq1Var = this.f112758e;
        wu.a(wuVar, sq1Var);
        wuVar.e(2, sq1Var.f410099n ? od2.f9.f318164p : od2.f9.f318163o, 1, sq1Var.f410100o.f412736d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
