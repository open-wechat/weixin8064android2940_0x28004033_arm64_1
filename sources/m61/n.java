package m61;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.widget.input.k2;
import com.tencent.mm.plugin.appbrand.widget.k0;

/* loaded from: classes6.dex */
public class n implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f302818d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f302819e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f302820f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f302821g;

    public n(j jVar, k0 k0Var, k2 k2Var, o oVar) {
        this.f302821g = jVar;
        this.f302818d = k0Var;
        this.f302819e = k2Var;
        this.f302820f = oVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        j jVar = this.f302821g;
        ue.p.a(jVar.f302796e.getF139119d());
        this.f302818d.f86489b.remove(jVar.f302802n);
        k2 k2Var = this.f302819e;
        if (k2Var != null) {
            k2Var.g(this.f302820f);
        }
    }
}
