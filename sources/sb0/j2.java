package sb0;

import android.content.Context;

/* loaded from: classes9.dex */
public final class j2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f354330d;

    /* renamed from: e */
    public final /* synthetic */ mh4.b2 f354331e;

    /* renamed from: f */
    public final /* synthetic */ Context f354332f;

    public j2(String str, mh4.b2 b2Var, Context context) {
        this.f354330d = str;
        this.f354331e = b2Var;
        this.f354332f = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i40.e0 e0Var = new i40.e0();
        e0Var.f266646a = this.f354330d;
        e0Var.f266647b = this.f354331e.f305020b;
        e0Var.f266648c = false;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).jd(this.f354332f, e0Var);
    }
}
