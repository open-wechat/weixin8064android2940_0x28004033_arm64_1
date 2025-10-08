package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class y6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f128363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f128364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f128365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f128366g;

    public y6(FinderBulletUIC finderBulletUIC, c75.s0 s0Var, BaseFinderFeed baseFinderFeed, boolean z16) {
        this.f128363d = finderBulletUIC;
        this.f128364e = s0Var;
        this.f128365f = baseFinderFeed;
        this.f128366g = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f128363d.C3(this.f128364e, this.f128365f, this.f128366g, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$refreshBulletLayout$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
