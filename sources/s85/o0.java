package s85;

import android.view.KeyEvent;
import com.tencent.mm.ui.tools.ob;

/* loaded from: classes13.dex */
public final class o0 implements ob {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f353936a;

    public o0(p0 p0Var) {
        this.f353936a = p0Var;
    }

    @Override // com.tencent.mm.ui.tools.ob
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_quick_mute_visible_to_all, 0) == 1)) {
            return false;
        }
        p0 p0Var = this.f353936a;
        if (!p0Var.C0() || p0Var.A) {
            return false;
        }
        if (i16 != 24 && i16 != 25) {
            return false;
        }
        if (p0Var.f353947g.f325897e) {
            p0Var.q0();
        }
        return true;
    }
}
