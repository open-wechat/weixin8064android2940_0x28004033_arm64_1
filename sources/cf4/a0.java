package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import ef4.h4;
import wq4.b05;

/* loaded from: classes10.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f23407d;

    /* renamed from: e */
    public final /* synthetic */ b05 f23408e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(e0 e0Var, b05 b05Var) {
        super(1);
        this.f23407d = e0Var;
        this.f23408e = b05Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h4 it = (h4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        e0 e0Var = this.f23407d;
        e0Var.getClass();
        m2.j("WeCoinSubscribeLogic", "subscribe", null);
        df4.i0.f210986e.b(e0Var.f23416a.f237869a, new d0(e0Var, this.f23408e));
        return oh5.f0.f319900a;
    }
}
