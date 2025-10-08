package dc4;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f210095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var) {
        super(1);
        this.f210095d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mj3.d dVar;
        mj3.d dVar2;
        mj3.d dVar3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f0 f0Var = this.f210095d;
        if (zBooleanValue) {
            kj3.a aVar = f0Var.f210013t;
            if (aVar != null && (dVar = aVar.f290587c) != null) {
                dVar.d(0L, 2147483647L);
            }
        } else {
            kj3.a aVar2 = f0Var.f210013t;
            if (aVar2 != null) {
                aVar2.f290586b = null;
            }
            if (aVar2 != null && (dVar3 = aVar2.f290587c) != null) {
                dVar3.d(f0Var.f210011r, f0Var.f210012s);
            }
            kj3.a aVar3 = f0Var.f210013t;
            long jC = (aVar3 == null || (dVar2 = aVar3.f290587c) == null) ? f0Var.f210009p : dVar2.c();
            f0Var.f210013t = null;
            ui3.y yVar = ui3.y.f373207b2;
            Bundle bundle = new Bundle();
            bundle.putLong("PARAM_1_LONG", jC);
            f0Var.f289929d.l(yVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
