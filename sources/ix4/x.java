package ix4;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c70.x2;
import com.tencent.mm.R;
import com.tencent.mm.feature.performance.q1;
import com.tencent.mm.repairer.config.chatting.RepairerConfigScrollFpsDetector;
import com.tencent.mm.ui.chatting.layoutmanager.ChattingLinearLayoutManager;

@ym.c(exportInterface = j0.class)
/* loaded from: classes14.dex */
public final class x extends com.tencent.mm.ui.chatting.component.a implements j0 {

    /* renamed from: e, reason: collision with root package name */
    public boolean f275049e;

    /* renamed from: f, reason: collision with root package name */
    public final u f275050f = new u();

    /* renamed from: g, reason: collision with root package name */
    public final v f275051g = new v(this);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (this.f275049e) {
            ViewGroup view = this.f186947d.o().d();
            kotlin.jvm.internal.o.g(view, "view");
            v listener = this.f275051g;
            kotlin.jvm.internal.o.g(listener, "listener");
            if (pg.d.c() && (view instanceof RecyclerView)) {
                Object tag = view.getTag(R.id.mca);
                if ((tag instanceof i0 ? (i0) tag : null) == null) {
                    i0 i0Var = new i0("chatting", null, listener, 2, null);
                    ((RecyclerView) view).f(i0Var);
                    view.setTag(R.id.mca, i0Var);
                }
            }
            u uVar = this.f275050f;
            uVar.getClass();
            uVar.f275035g.f274988d = System.currentTimeMillis() - uVar.f275032d;
            uVar.f275030b.f();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        i0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (this.f275049e) {
            u uVar = this.f275050f;
            uVar.getClass();
            uVar.f275036h.f274988d = System.currentTimeMillis() - uVar.f275033e;
            uVar.f275031c.f();
            i0();
            this.f186947d.p().postDelayed(new w(this, this.f186947d.v()), 50L);
            ChattingLinearLayoutManager.f189712v = null;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        if (this.f275049e) {
            u uVar = this.f275050f;
            uVar.getClass();
            uVar.f275033e = System.currentTimeMillis();
            g0 g0Var = uVar.f275031c;
            g0Var.getClass();
            ((q1) ((x2) n0.c(x2.class))).aa(g0Var);
            de5.c cVar = uVar.f275034f;
            if (cVar != null) {
                cVar.cancel(false);
            }
            uVar.f275034f = null;
            uVar.f275029a = false;
        }
    }

    public final void i0() {
        ViewGroup view = this.f186947d.o().d();
        kotlin.jvm.internal.o.g(view, "view");
        if (pg.d.c() && (view instanceof RecyclerView)) {
            Object tag = view.getTag(R.id.mca);
            i0 i0Var = tag instanceof i0 ? (i0) tag : null;
            if (i0Var != null) {
                i0Var.f275011e.f();
                ((RecyclerView) view).U0(i0Var);
                view.setTag(R.id.mca, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        boolean z16 = qy1.d.g().c(new RepairerConfigScrollFpsDetector()) == 1;
        this.f275049e = z16;
        if (z16) {
            u uVar = this.f275050f;
            ChattingLinearLayoutManager.f189712v = uVar;
            uVar.getClass();
            uVar.f275032d = System.currentTimeMillis();
            g0 g0Var = uVar.f275030b;
            g0Var.getClass();
            ((q1) ((x2) n0.c(x2.class))).aa(g0Var);
        }
    }
}
