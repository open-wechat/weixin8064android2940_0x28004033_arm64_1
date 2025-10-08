package vm2;

import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class j extends kotlin.jvm.internal.m implements di5.q {
    public j(Object obj) {
        super(3, obj, m.class, "onMenuGetView", "onMenuGetView(Landroid/view/View;ILandroid/view/MenuItem;)V", 0);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        ((Number) obj2).intValue();
        MenuItem menuItem = (MenuItem) obj3;
        m mVar = (m) this.receiver;
        mVar.getClass();
        if (view != null) {
            Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
            if (numValueOf != null && numValueOf.intValue() == 3) {
                mVar.m(view, "change_product_title", 40);
            }
        }
        return oh5.f0.f319900a;
    }
}
