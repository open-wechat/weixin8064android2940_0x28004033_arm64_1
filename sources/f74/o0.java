package f74;

import android.content.res.Resources;
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class o0 implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d94.i0 f226880d;

    public o0(d94.i0 i0Var) {
        this.f226880d = i0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        d94.b0 b0Var = this.f226880d.f209286f;
        if ((b0Var != null ? b0Var.isDrawerOpen : false) && b0Var != null) {
            int i16 = TingPlayerDraggableLayout.f164854u;
            b0Var.j(b0Var.edgeAttached, true);
        }
        return oh5.f0.f319900a;
    }
}
