package k82;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.rk;
import java.util.ArrayList;
import qb2.nc;
import qb2.w6;
import tw4.u7;
import y62.th;

/* loaded from: classes3.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f287246e;

    public v0(e1 e1Var, TextView textView) {
        this.f287245d = e1Var;
        this.f287246e = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        th thVar;
        rk rkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$customGiftContentRootEntrance$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w6 w6Var = w6.f335063a;
        e1 e1Var = this.f287245d;
        boolean zB = kotlin.jvm.internal.o.b(w6.f335071i.get(e1Var.f287141h.field_rewardProductId), Boolean.TRUE);
        TextView textView = this.f287246e;
        if (!zB) {
            u7.e(textView.getContext(), textView.getContext().getResources().getString(R.string.dbu), R.raw.gift_on);
        } else if (textView.getContext().getResources().getConfiguration().orientation == 2) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null && (rkVar = (rk) k0Var.getPlugin(rk.class)) != null) {
                String str = rk.C1;
                rkVar.n1("PORTRAIT_ACTION_PARAMS_SHOW_CUSTOM_GIFT", e1Var.f287141h.e1().toByteArray());
            }
        } else {
            LiveRoomControllerStore liveRoomControllerStore = nc.F;
            if (liveRoomControllerStore != null && (thVar = (th) liveRoomControllerStore.controller(th.class)) != null) {
                thVar.W3(e1Var.f287141h, e1Var.f287143j);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$customGiftContentRootEntrance$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
