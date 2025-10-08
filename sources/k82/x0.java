package k82;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import java.util.ArrayList;
import qb2.nc;
import y62.ti;

/* loaded from: classes3.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287256d;

    public x0(e1 e1Var) {
        this.f287256d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ti tiVar;
        rk rkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$customTextEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f287256d;
        e1Var.f();
        e1Var.f287136c.invoke();
        if (e1Var.f287134a.getResources().getConfiguration().orientation == 2) {
            nc ncVar = nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null && (rkVar = (rk) k0Var.getPlugin(rk.class)) != null) {
                String str = rk.C1;
                rkVar.n1("PORTRAIT_ACTION_PARAMS_SHOW_CUSTOM_TEXT_PANEL", e1Var.f287141h.e1().toByteArray());
            }
        } else {
            nc ncVar2 = nc.f334681a;
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (tiVar = (ti) liveRoomControllerStore.controller(ti.class)) != null) {
                tiVar.T3(e1Var.f287141h);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$customTextEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
