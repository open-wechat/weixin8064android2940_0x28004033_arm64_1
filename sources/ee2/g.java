package ee2;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.l3;
import md2.k4;

/* loaded from: classes3.dex */
public final class g extends w62.e {

    /* renamed from: g */
    public final String f220617g;

    /* renamed from: h */
    public l3 f220618h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f220617g = "FinderLiveSecondaryEndUIC";
    }

    @Override // w62.e
    public void e(td2.b baseRouter) {
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        super.e(baseRouter);
        td2.b bVar = this.f389178c;
        if (bVar != null) {
            View viewFindViewById = bVar.findViewById(R.id.ej_);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            l3 l3Var = new l3((ViewGroup) viewFindViewById, bVar);
            this.f220618h = l3Var;
            l3Var.K0(8);
        }
    }

    public final void f() {
        if (((zd2.v0) c(zd2.v0.class)).Q4()) {
            k4.D2(k4.f304092a, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0), ((zd2.v0) c(zd2.v0.class)).f444185n, 2, 0, 8, null);
        }
    }
}
