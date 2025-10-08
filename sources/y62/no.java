package y62;

import kotlin.coroutines.Continuation;
import wq4.ko1;

/* loaded from: classes.dex */
public final class no implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ to f431356d;

    public no(to toVar) {
        this.f431356d = toVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        int iIntValue = ((Number) obj).intValue();
        to toVar = this.f431356d;
        if (iIntValue == 2 || iIntValue == 3) {
            ko1 ko1Var = toVar.f431840w;
            String string = ko1Var != null ? ko1Var.getString(0) : null;
            if (string != null && !kotlin.jvm.internal.o.b(toVar.f431838u, string)) {
                com.tencent.mm.sdk.platformtools.m2.j(toVar.f431830m, "autoShow:" + string + ", lastStatus:" + toVar.f431839v, null);
                if (md2.k4.f304092a.A1()) {
                    to toVar2 = this.f431356d;
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    ld2.u.p(toVar2, kotlinx.coroutines.internal.b0.f293133a, null, new mo(toVar2, null), 2, null);
                } else if (toVar.f431839v == 1 && toVar.S3(toVar.f431840w)) {
                    toVar.X3(false);
                }
                toVar.f431838u = string;
            }
        }
        toVar.f431839v = iIntValue;
        return oh5.f0.f319900a;
    }
}
