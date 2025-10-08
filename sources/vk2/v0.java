package vk2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import sf2.j5;
import wk2.b4;
import wq4.la0;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b4 f383911f;

    public v0(l1 l1Var, int i16, b4 b4Var) {
        this.f383909d = l1Var;
        this.f383910e = i16;
        this.f383911f = b4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j5 j5VarM = this.f383909d.M(this.f383910e);
        if (j5VarM instanceof qd2.m0) {
            StringBuilder sb6 = new StringBuilder("on product item click productId:");
            qd2.m0 m0Var = (qd2.m0) j5VarM;
            sb6.append(m0Var.f335607w);
            sb6.append(", appId:");
            la0 la0Var = m0Var.F;
            sb6.append(la0Var != null ? la0Var.getString(0) : null);
            sb6.append(",path:");
            la0 la0Var2 = m0Var.F;
            sb6.append(la0Var2 != null ? la0Var2.getString(1) : null);
            m2.j("Finder.LiveShoppingListAdapter", sb6.toString(), null);
            b4 b4Var = this.f383911f;
            kotlinx.coroutines.x0 x0Var = b4Var.f20430d;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new u0(this.f383909d, j5VarM, b4Var, this.f383910e, null), 3, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$setProductOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
