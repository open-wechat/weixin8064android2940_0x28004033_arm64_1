package ie2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import zd2.c6;

/* loaded from: classes.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f269535d;

    public i0(j0 j0Var) {
        this.f269535d = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingConsumedItem$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c6 c6Var = (c6) nc.f334681a.i(c6.class);
        boolean z16 = false;
        if (c6Var != null && c6Var.f443648i) {
            z16 = true;
        }
        j0 j0Var = this.f269535d;
        if (z16) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null) {
                k0Var.statusChange(aj0.b.Z1, null);
            }
        } else {
            j0Var.getClass();
            m2.e("ShoppingConsumedItem", "clicked but shopping not available!", null);
        }
        j0Var.e(2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/ShoppingConsumedItem$getView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
