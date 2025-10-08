package rg2;

import java.util.List;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f345812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f345812d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.isEmpty()) {
            v2.f345840a.c(it);
            kotlin.jvm.internal.f0 f0Var = this.f345812d;
            int size = f0Var.f292775d - it.size();
            if (size < 0) {
                size = 0;
            }
            f0Var.f292775d = size;
        }
        return oh5.f0.f319900a;
    }
}
