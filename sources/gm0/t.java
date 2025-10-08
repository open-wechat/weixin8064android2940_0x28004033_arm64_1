package gm0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f254353d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(d0 d0Var) {
        super(2);
        this.f254353d = d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj2).longValue();
        d0.d(this.f254353d, (byte[]) obj, jLongValue);
        return f0.f319900a;
    }
}
