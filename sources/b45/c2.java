package b45;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public class c2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i8 f11998d;

    /* renamed from: e */
    public final /* synthetic */ i8 f11999e;

    public c2(e2 e2Var, i8 i8Var, i8 i8Var2) {
        this.f11998d = i8Var;
        this.f11999e = i8Var2;
    }

    @Override // java.lang.Runnable
    public void run() {
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        String strGa = ((u40.u) wVar).ga(this.f11998d, 2);
        if (x8.K0(strGa)) {
            return;
        }
        ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).sa(this.f11999e, 2, strGa);
    }
}
