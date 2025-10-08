package y62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;
import wq4.l35;

/* loaded from: classes3.dex */
public final class q2 extends d72.b implements d72.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(int i16, int i17, l35 l35Var, di5.q settingInvoke) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(settingInvoke, "settingInvoke");
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        kotlin.jvm.internal.o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.live.plugin.ILiveStatus");
        aj0.c cVar = (aj0.c) kcVar;
        boolean z16 = i16 == 0;
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            com.tencent.mm.plugin.finder.live.plugin.i iVarE3 = E3(com.tencent.mm.plugin.finder.live.plugin.q7.class);
            kotlin.jvm.internal.o.d(iVarE3);
            n2 n2Var = new n2(this, z16);
            com.tencent.mm.plugin.finder.live.plugin.q7 q7Var = (com.tencent.mm.plugin.finder.live.plugin.q7) E3(com.tencent.mm.plugin.finder.live.plugin.q7.class);
            y92.x0 x0Var = new y92.x0(mMActivityA3, cVar, iVarE3, n2Var, q7Var != null ? q7Var.F : null, settingInvoke);
            com.tencent.mm.plugin.finder.live.widget.d0.J(x0Var, null, false, 0, 7, null);
            x0Var.N = i17;
            x0Var.M = i17;
            x0Var.P = l35Var;
            if (ah0.v.y(i17, 16384)) {
                x0Var.S();
            } else if (ah0.v.y(i17, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                x0Var.U();
            } else if (ah0.v.y(i17, 64)) {
                x0Var.T();
            } else {
                x0Var.R();
            }
            x0Var.W();
            if (((zd2.v0) ((n2) x0Var.f433217J).a().a(zd2.v0.class)).f444177l3) {
                return;
            }
            View view = x0Var.V;
            if (view == null) {
                kotlin.jvm.internal.o.o("payModeLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "openPanel", "(ILcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "openPanel", "(ILcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (ah0.v.y(x0Var.N, TPMediaCodecProfileLevel.HEVCMainTierLevel62)) {
                return;
            }
            View view2 = x0Var.X;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("payModSettingLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "openPanel", "(ILcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicSettingModePanel", "openPanel", "(ILcom/tencent/mm/protocal/protobuf/PurchaseMicSetting;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
