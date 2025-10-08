package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.g50;
import wq4.a72;
import wq4.g21;
import wq4.um6;
import wq4.v61;

/* loaded from: classes.dex */
public final class m extends hb {

    /* renamed from: p */
    public final String f431222p;

    /* renamed from: q */
    public g50 f431223q;

    /* renamed from: r */
    public boolean f431224r;

    /* renamed from: s */
    public boolean f431225s;

    /* renamed from: t */
    public um6 f431226t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431222p = "Micro.AnchorLivingWhiteListController";
        this.f431226t = um6.VisibilityModeOptionStatus_Enable;
    }

    public final zd2.q6 Y3() {
        return (zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444372s).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:357:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x03f7  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object[], java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a4(java.util.LinkedList r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m.a4(java.util.LinkedList, java.lang.String):void");
    }

    public final void b4(a72 a72Var, String str) {
        Object objG;
        a72 a72Var2 = (a72) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444367n).getValue();
        if (a72Var2 != null) {
            if (kotlin.jvm.internal.o.b(a72Var2.getString(5), a72Var != null ? a72Var.getString(5) : null)) {
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("[updatePoi-");
        sb6.append(str);
        sb6.append("], data = ");
        if (a72Var == null || (objG = ah0.b0.g(a72Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431222p, sb6.toString(), null);
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444367n).i(a72Var);
    }

    @Override // y62.hb, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            a4(g21Var != null ? g21Var.getList(15) : null, "onLiveMsg");
            b4(g21Var != null ? (a72) g21Var.getCustom(47) : null, "onLiveStart");
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        if (md2.k4.f304092a.C1(getStore().getLiveRoomData())) {
            a4(v61Var != null ? v61Var.getList(9) : null, "onLiveStart");
            b4(v61Var != null ? (a72) v61Var.getCustom(15) : null, "onLiveStart");
        }
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewUnmount(pluginLayout);
        this.f431223q = null;
    }
}
