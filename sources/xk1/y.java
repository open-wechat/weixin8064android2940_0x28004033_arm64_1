package xk1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424404d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var) {
        super(1);
        this.f424404d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.o.g(value, "value");
        d0 d0Var = this.f424404d;
        m2.j(d0Var.B1(), "onPageAuthOK, jsContent evaluateJavascript cb, ret = " + value + ", view " + d0Var.f171880a.getRandomStr(), null);
        return oh5.f0.f319900a;
    }
}
