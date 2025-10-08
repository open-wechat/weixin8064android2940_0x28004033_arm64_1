package ub2;

import kotlin.jvm.internal.h0;
import oh5.f0;
import ud2.c1;
import ud2.j1;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f371849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(h0 h0Var) {
        super(1);
        this.f371849d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j1 config = (j1) obj;
        kotlin.jvm.internal.o.g(config, "$this$config");
        String str = (String) this.f371849d.f292782d;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        config.f372292a = str;
        c1 c1Var = c1.f372194a;
        config.f372293b = c1Var.g();
        config.f372294c = 0;
        config.f372295d = c1Var.j();
        return f0.f319900a;
    }
}
