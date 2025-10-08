package vk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f383854d = new o0();

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setAdOnClickListener$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setAdOnClickListener$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
