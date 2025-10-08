package ie2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlinx.coroutines.e1;
import wq4.cu2;
import wq4.kd1;

/* loaded from: classes3.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f269562d;

    /* renamed from: e */
    public final /* synthetic */ kd1 f269563e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f269564f;

    /* renamed from: g */
    public final /* synthetic */ e1 f269565g;

    /* renamed from: h */
    public final /* synthetic */ View f269566h;

    public o0(q0 q0Var, kd1 kd1Var, com.tencent.mm.plugin.finder.live.view.k0 k0Var, e1 e1Var, View view) {
        this.f269562d = q0Var;
        this.f269563e = kd1Var;
        this.f269564f = k0Var;
        this.f269565g = e1Var;
        this.f269566h = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n82.b viewScope;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f269562d.getClass();
        StringBuilder sb6 = new StringBuilder("on notification clicked, product = ");
        cu2 cu2Var = (cu2) this.f269563e.getCustom(0);
        sb6.append(cu2Var != null ? Long.valueOf(cu2Var.getLong(0)) : null);
        sb6.append(", curlayout = ");
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = this.f269564f;
        sb6.append(k0Var);
        m2.j("ShoppingHotSaleNotificationItem", sb6.toString(), null);
        if (k0Var != null && (viewScope = k0Var.getViewScope()) != null) {
            kotlinx.coroutines.l.d(viewScope, null, null, new n0(this.f269565g, this.f269566h, this.f269564f, this.f269562d, this.f269563e, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingHotSaleNotificationItem$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
