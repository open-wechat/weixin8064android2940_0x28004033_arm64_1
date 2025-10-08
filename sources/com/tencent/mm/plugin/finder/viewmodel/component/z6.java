package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class z6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f128460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f128462f;

    public z6(FinderBulletUIC finderBulletUIC, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f128460d = finderBulletUIC;
        this.f128461e = s0Var;
        this.f128462f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128460d.C3(this.f128461e, this.f128462f, false, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
