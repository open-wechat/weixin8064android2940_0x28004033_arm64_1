package vk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f383767d;

    /* renamed from: e */
    public final /* synthetic */ c75.r0 f383768e;

    /* renamed from: f */
    public final /* synthetic */ int f383769f;

    /* renamed from: g */
    public final /* synthetic */ e f383770g;

    public g(r rVar, c75.r0 r0Var, int i16, e eVar) {
        this.f383767d = rVar;
        this.f383768e = r0Var;
        this.f383769f = i16;
        this.f383770g = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$_onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r.A(this.f383767d, this.f383768e, this.f383769f, this.f383770g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$_onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
