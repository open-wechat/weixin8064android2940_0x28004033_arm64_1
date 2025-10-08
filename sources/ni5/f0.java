package ni5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f311651d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(k0 k0Var) {
        super(0);
        this.f311651d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        k0 k0Var = this.f311651d;
        ti5.d dVarL = k0Var.l();
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        if (k0Var.o()) {
            i16 = 0;
        } else {
            ti5.r1 r1VarG = o4.g(dVarL);
            if (r1VarG != null) {
                arrayList.add(new u2(k0Var, 0, ki5.n.f290497d, new b0(r1VarG)));
                i16 = 1;
            } else {
                i16 = 0;
            }
            ti5.r1 r1VarA0 = dVarL.a0();
            if (r1VarA0 != null) {
                arrayList.add(new u2(k0Var, i16, ki5.n.f290498e, new c0(r1VarA0)));
                i16++;
            }
        }
        int size = dVarL.V().size();
        while (i17 < size) {
            arrayList.add(new u2(k0Var, i16, ki5.n.f290499f, new d0(dVarL, i17)));
            i17++;
            i16++;
        }
        if (k0Var.n() && (dVarL instanceof ej5.a) && arrayList.size() > 1) {
            ph5.g0.t(arrayList, new e0());
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
