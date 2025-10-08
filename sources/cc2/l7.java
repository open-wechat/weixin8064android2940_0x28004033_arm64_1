package cc2;

import android.app.Activity;
import nt0.kc;
import wq4.n85;

/* loaded from: classes.dex */
public final class l7 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f22418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p8 f22419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f22420f;

    public l7(e8 e8Var, p8 p8Var, Activity activity) {
        this.f22418d = e8Var;
        this.f22419e = p8Var;
        this.f22420f = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        qo4.w1 w1Var;
        this.f22418d.f22202c = null;
        p8 p8Var = this.f22419e;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        Activity activity = this.f22420f;
        kotlin.jvm.internal.o.g(activity, "activity");
        n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(activity, 14, n85.class);
        if (n85Var != null) {
            n85Var.f405500d = 1;
            n85Var.f405508o = (int) (kc.c() - n85Var.f405511r);
            n85Var.f405505i = 8;
            e8 e8Var = p8Var.f22525f;
            n85Var.f405504h = (e8Var == null || (w1Var = e8Var.f22210k) == null) ? 0 : ((com.tencent.mm.pluginsdk.forward.m) w1Var).f178507e;
        }
        rp4.a.f347724a.a(activity);
        dc2.e eVar = p8Var.f22529h;
        if (eVar != null) {
            eVar.d();
        }
        ((zd2.v0) p8Var.c(zd2.v0.class)).T3.postValue(Boolean.TRUE);
    }
}
