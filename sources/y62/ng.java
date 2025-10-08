package y62;

import com.tencent.mm.plugin.finder.live.plugin.lf0;
import com.tencent.mm.plugin.finder.live.widget.k20;
import com.tencent.mm.plugin.finder.live.widget.s10;
import wq4.gk1;
import wq4.iy2;
import wq4.ok1;

/* loaded from: classes3.dex */
public final class ng implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f431333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f431334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f431335f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gk1 f431336g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f431337h;

    public ng(sg sgVar, ok1 ok1Var, kotlin.jvm.internal.f0 f0Var, gk1 gk1Var, String str) {
        this.f431333d = sgVar;
        this.f431334e = ok1Var;
        this.f431335f = f0Var;
        this.f431336g = gk1Var;
        this.f431337h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k20 k20Var;
        sg sgVar = this.f431333d;
        zd2.v0 v0Var = (zd2.v0) sgVar.business(zd2.v0.class);
        ok1 ok1Var = this.f431334e;
        iy2 iy2Var = (iy2) ok1Var.getCustom(24);
        v0Var.f444247x2 = iy2Var != null ? iy2Var.getInteger(1) : 0;
        lf0 lf0Var = (lf0) sgVar.E3(lf0.class);
        if (lf0Var == null || (k20Var = lf0Var.f107320s) == null) {
            return;
        }
        k20Var.b(new s10(k20Var, this.f431335f.f292775d, ok1Var, this.f431336g, this.f431337h));
    }
}
