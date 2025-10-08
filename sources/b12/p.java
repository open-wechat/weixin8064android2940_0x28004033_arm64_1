package b12;

import android.content.Context;
import bv4.n0;
import i40.d0;
import i40.g0;
import vz1.d2;
import wq4.hl0;

/* loaded from: classes7.dex */
public class p implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f10923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10924b;

    public p(d2 d2Var, Context context) {
        this.f10923a = d2Var;
        this.f10924b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        hl0 hl0Var = this.f10923a.field_favProto.P;
        if (hl0Var != null) {
            d0 d0Var = new d0();
            d0Var.f266622c = hl0Var.f400873p;
            d0Var.f266621b = hl0Var.f400872o;
            d0Var.f266620a = hl0Var.f400874q;
            g0 g0Var = (g0) n0.c(g0.class);
            ((com.tencent.mm.feature.lite.i) g0Var).de(this.f10924b, d0Var, new o(this, d0Var));
        }
    }
}
