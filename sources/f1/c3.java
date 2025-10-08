package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f224971d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(j3 j3Var) {
        super(1);
        this.f224971d = j3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        w2.k1 k1Var = this.f224971d.f225122d.f225032e;
        if (k1Var != null) {
            it.add(k1Var);
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
