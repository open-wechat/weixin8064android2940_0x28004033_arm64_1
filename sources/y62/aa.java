package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.b25;
import wq4.ux1;

/* loaded from: classes.dex */
public final class aa extends d72.b {

    /* renamed from: m */
    public d72.c0 f430215m;

    /* renamed from: n */
    public kotlinx.coroutines.q2 f430216n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final ViewGroup N3() {
        ViewGroup viewGroup = (ViewGroup) G3(R.id.eju, R.id.ejt);
        if (viewGroup == null) {
            return null;
        }
        viewGroup.setOnTouchListener(new x9(this));
        return viewGroup;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        b25 b25Var;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroupN3 = N3();
        if (viewGroupN3 != null) {
            d72.c0 c0Var = new d72.c0(viewGroupN3, new v9());
            this.f208505i = new w9(c0Var);
            this.f430215m = c0Var;
        }
        ux1 ux1Var = ((zd2.v0) business(zd2.v0.class)).U;
        if (ux1Var == null || (b25Var = (b25) ux1Var.getCustom(2)) == null) {
            return;
        }
        if (b25Var.getLong(0) == 2) {
            String string = b25Var.getString(1);
            if (string == null || string.length() == 0) {
                return;
            }
            String string2 = b25Var.getString(1);
            if (string2 == null) {
                string2 = "";
            }
            String str = string2;
            long integer = 1000 * b25Var.getInteger(3);
            kotlinx.coroutines.q2 q2Var = this.f430216n;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.f430216n = ld2.u.p(this, null, null, new z9(this, str, integer, null), 3, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        d72.c0 c0Var = this.f430215m;
        if (c0Var != null) {
            c0Var.c(8);
        }
        kotlinx.coroutines.q2 q2Var = this.f430216n;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
