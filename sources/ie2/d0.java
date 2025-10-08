package ie2;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.nc;
import y62.ec;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f269508d = new d0();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ec ecVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (ecVar = (ec) k0Var.getController(ec.class)) != null) {
            ecVar.N3(false, new oh5.l(26, 1), 7);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Rb(25, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem$getView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
