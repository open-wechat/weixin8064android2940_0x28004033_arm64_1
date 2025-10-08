package ie2;

import android.view.View;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import wq4.ak1;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ he2.o0 f269531d;

    /* renamed from: e */
    public final /* synthetic */ k f269532e;

    /* renamed from: f */
    public final /* synthetic */ ak1 f269533f;

    /* renamed from: g */
    public final /* synthetic */ View f269534g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(he2.o0 o0Var, k kVar, ak1 ak1Var, View view) {
        super(1);
        this.f269531d = o0Var;
        this.f269532e = kVar;
        this.f269533f = ak1Var;
        this.f269534g = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        he2.o0 o0Var = this.f269531d;
        o0Var.f260870j = zBooleanValue;
        ak1 ak1Var = this.f269533f;
        k kVar = this.f269532e;
        if (zBooleanValue) {
            kVar.e(3, ak1Var.getList(0).size());
            o0Var.b().l(-1);
        } else {
            kVar.e(4, ak1Var.getList(0).size());
            q2 q2Var = kVar.f269541e;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            kVar.f269541e = ld2.u.n(o0Var.f260862b, null, null, new h(kVar, o0Var, this.f269534g, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
