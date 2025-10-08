package vk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f383776d;

    /* renamed from: e */
    public final /* synthetic */ c75.r0 f383777e;

    /* renamed from: f */
    public final /* synthetic */ int f383778f;

    /* renamed from: g */
    public final /* synthetic */ e f383779g;

    public h(r rVar, c75.r0 r0Var, int i16, e eVar) {
        this.f383776d = rVar;
        this.f383777e = r0Var;
        this.f383778f = i16;
        this.f383779g = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$_onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r.A(this.f383776d, this.f383777e, this.f383778f, this.f383779g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingEditAdapter$_onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
