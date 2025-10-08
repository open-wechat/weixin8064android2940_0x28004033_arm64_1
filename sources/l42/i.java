package l42;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.kr2;

/* loaded from: classes5.dex */
public final class i extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final i f295694d = new i();

    public i() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kr2 kr2Var = (kr2) obj;
        return Boolean.valueOf(kr2Var.f403384s != 1 && o.b(kr2Var.f403377i, "TLFollow"));
    }
}
