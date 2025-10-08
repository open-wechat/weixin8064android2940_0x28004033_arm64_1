package r62;

import oh5.f0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f342846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(1);
        this.f342846d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l pair = (oh5.l) obj;
        kotlin.jvm.internal.o.g(pair, "pair");
        p pVar = this.f342846d;
        ah0.v.L(pVar.f342848f, false, new m(pVar, pair), 2, null);
        return f0.f319900a;
    }
}
