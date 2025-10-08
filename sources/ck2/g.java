package ck2;

import com.tencent.mm.sdk.platformtools.m2;
import d05.o;
import kotlin.jvm.internal.h0;
import oh5.f0;
import wq4.cu2;
import wq4.mn2;
import wq4.yn1;
import xd2.m;

/* loaded from: classes3.dex */
public final class g implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ mn2 f24593a;

    /* renamed from: b */
    public final /* synthetic */ m f24594b;

    /* renamed from: c */
    public final /* synthetic */ h0 f24595c;

    public g(mn2 mn2Var, m mVar, h0 h0Var) {
        this.f24593a = mn2Var;
        this.f24594b = mVar;
        this.f24595c = h0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        cu2 cu2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        mn2 mn2Var = this.f24593a;
        if (i16 == 0 && fVar.f66521b == 0) {
            yn1 yn1Var = (yn1) fVar.f66523d;
            if (yn1Var == null || (cu2Var = (cu2) yn1Var.getCustom(3)) == null || (string = cu2Var.getString(17)) == null) {
                string = "";
            }
            cu2 cu2Var2 = (cu2) mn2Var.getCustom(4);
            if (cu2Var2 != null) {
                cu2Var2.set(17, string);
            }
            m2.j(o.TAG, "fxxkshopreport requestId replay enter cgiback, ".concat(string), null);
        }
        h.B3(this.f24594b, (String) this.f24595c.f292782d, mn2Var);
        return f0.f319900a;
    }
}
