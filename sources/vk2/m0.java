package vk2;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wk2.b4;
import yc2.u3;

/* loaded from: classes3.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f383844f;

    public m0(l1 l1Var, int i16, b4 b4Var) {
        this.f383842d = l1Var;
        this.f383843e = i16;
        this.f383844f = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setAdOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1.A(this.f383842d, this.f383843e, this.f383844f, u3.f434611i);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setAdOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
