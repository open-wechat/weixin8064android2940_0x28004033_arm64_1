package vk2;

import android.view.View;
import java.util.ArrayList;
import wk2.b4;

/* loaded from: classes3.dex */
public final class z0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f383928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383929f;

    public z0(l1 l1Var, b4 b4Var, int i16) {
        this.f383927d = l1Var;
        this.f383928e = b4Var;
        this.f383929f = i16;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        di5.q qVar = this.f383927d.f383839z;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            qVar.invoke(this.f383928e, view, Integer.valueOf(this.f383929f));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
