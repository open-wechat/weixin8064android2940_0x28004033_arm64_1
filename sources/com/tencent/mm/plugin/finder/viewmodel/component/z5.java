package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f128451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f128452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e32.c f128453f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e32.b f128454g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e32.l0 f128455h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ uo.a f128456i;

    public z5(FinderBulletUIC finderBulletUIC, sf2.r1 r1Var, e32.c cVar, e32.b bVar, e32.l0 l0Var, uo.a aVar) {
        this.f128451d = finderBulletUIC;
        this.f128452e = r1Var;
        this.f128453f = cVar;
        this.f128454g = bVar;
        this.f128455h = l0Var;
        this.f128456i = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$bindBullet$2$3$onClickEvent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e32.c cVar = this.f128453f;
        this.f128451d.P3(this.f128452e, cVar.f218146a);
        e32.b bVar = this.f128454g;
        bVar.g(cVar);
        this.f128455h.c().d(this.f128456i, bVar);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBulletUIC$bindBullet$2$3$onClickEvent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
