package k21;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jd;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.kd;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandUpdateTask;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c implements kd {

    /* renamed from: d, reason: collision with root package name */
    public final g f285755d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.y f285756e = new b(this);

    public c(g gVar) {
        this.f285755d = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void C9() {
        g gVar = this.f285755d;
        if (gVar.f285773c == j.ENTERING_FULL_SCREEN) {
            c0 c0Var = (c0) gVar.f285771a;
            c0Var.getClass();
            m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onRotationDone", null);
            ((z90.n) ((aa0.r) n0.c(aa0.r.class))).da("rotationDone", c0Var.f285759c, "");
            c0Var.getClass();
            m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onFullScreenDone", null);
            ((z90.n) ((aa0.r) n0.c(aa0.r.class))).da("fullScreenDone", c0Var.f285759c, "");
            RoundCornerLinearLayout roundCornerLinearLayout = c0Var.f285768l;
            if (roundCornerLinearLayout != null) {
                roundCornerLinearLayout.setVisibility(4);
            }
            gVar.f285773c = j.FULL_SCREEN;
            LinkedList linkedList = gVar.f285774d;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            linkedList.clear();
        }
        k6 k6Var = gVar.f285772b;
        new AppBrandUpdateTask(k6Var, k6Var.l2(false), true).d();
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void W2(jd jdVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void Y8(jd jdVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void bringToFront() {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        kd kdVar = (kd) obj;
        if (kdVar instanceof c) {
            if (this.f285755d == ((c) kdVar).f285755d) {
                return 0;
            }
        }
        return hashCode() - kdVar.hashCode();
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public boolean g1() {
        return false;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return ((b) this.f285756e).f285753d;
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public w0 n8() {
        return w0.HIDE;
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public void r1() {
    }

    @Override // com.tencent.mm.plugin.appbrand.kd
    public boolean x0() {
        return this.f285755d.f285773c.ordinal() == 2;
    }
}
