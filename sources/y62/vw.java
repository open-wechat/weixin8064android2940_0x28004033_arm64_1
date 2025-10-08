package y62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import wq4.e42;
import wq4.wy6;

/* loaded from: classes3.dex */
public final class vw implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ gx f432024d;

    public vw(gx gxVar) {
        this.f432024d = gxVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        e42 e42Var = (e42) obj;
        if ((e42Var != null ? (wy6) e42Var.getCustom(0) : null) != null) {
            gx gxVar = this.f432024d;
            ld2.u.p(gxVar, null, null, new uw(gxVar, e42Var, null), 3, null);
        } else {
            FrameBubbleContentLayout frameBubbleContentLayoutQ3 = this.f432024d.Q3();
            if (frameBubbleContentLayoutQ3 != null) {
                frameBubbleContentLayoutQ3.c();
            }
        }
    }
}
