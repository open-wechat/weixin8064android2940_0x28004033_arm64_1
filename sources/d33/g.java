package d33;

import hx.o1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class g implements o1 {

    /* renamed from: a */
    public final /* synthetic */ h f207790a;

    /* renamed from: b */
    public final /* synthetic */ f0 f207791b;

    /* renamed from: c */
    public final /* synthetic */ h0 f207792c;

    public g(h hVar, f0 f0Var, h0 h0Var) {
        this.f207790a = hVar;
        this.f207791b = f0Var;
        this.f207792c = h0Var;
    }

    @Override // hx.o1
    public final void d(int i16, String str) {
        h hVar = this.f207790a;
        if (i16 == 0) {
            hVar.r().invoke(hVar.k());
            return;
        }
        f0 f0Var = this.f207791b;
        f0Var.f292775d = i16;
        if (str == null) {
            str = "";
        }
        h0 h0Var = this.f207792c;
        h0Var.f292782d = str;
        hVar.r().invoke(hVar.h(f0Var.f292775d, (String) h0Var.f292782d));
    }
}
