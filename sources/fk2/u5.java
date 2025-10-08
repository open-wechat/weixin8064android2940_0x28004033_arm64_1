package fk2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public final class u5 extends r5 {

    /* renamed from: h */
    public t32.i0 f230663h;

    public u5() {
        b bVar = new b();
        bVar.f230213c = new t5();
        this.f230595g = bVar;
    }

    public final boolean a() {
        RecyclerView recyclerView = this.f230592d;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iW = linearLayoutManager.w();
                if (iW <= 0) {
                    iW = 0;
                }
                this.f230593e = iW;
                int iY = linearLayoutManager.y();
                if (iY <= 0) {
                    iY = 0;
                }
                this.f230594f = iY;
                int i16 = this.f230593e;
                if (i16 <= iY) {
                    while (true) {
                        t32.i0 i0Var = this.f230663h;
                        t32.t tVarH = i0Var != null ? (i16 < 0 || i16 >= i0Var.G()) ? (t32.t) i0Var.f360394n.get(i16 - i0Var.G()) : i0Var.H(i16) : null;
                        if (tVarH != null && kotlin.jvm.internal.o.b(tVarH.field_sessionId, "finder_system_message")) {
                            return true;
                        }
                        if (i16 == iY) {
                            break;
                        }
                        i16++;
                    }
                }
            }
        }
        return false;
    }
}
