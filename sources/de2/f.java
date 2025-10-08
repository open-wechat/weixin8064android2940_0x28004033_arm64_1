package de2;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f extends w62.b {

    /* renamed from: f */
    public final String f210379f;

    /* renamed from: g */
    public com.tencent.mm.plugin.finder.live.plugin.l3 f210380g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f210379f = "FinderLiveAnchorEndUIC";
    }

    @Override // w62.b
    public void i(td2.a baseRouter) {
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        super.i(baseRouter);
        td2.a aVar = this.f389172c;
        if (aVar != null) {
            View viewFindViewById = aVar.findViewById(R.id.ej_);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            com.tencent.mm.plugin.finder.live.plugin.l3 l3Var = new com.tencent.mm.plugin.finder.live.plugin.l3((ViewGroup) viewFindViewById, aVar);
            this.f210380g = l3Var;
            l3Var.K0(8);
        }
    }

    public final void j() {
        th0.q qVar = this.f389174e;
        if (qVar != null) {
            qVar.D(new e());
        }
    }
}
