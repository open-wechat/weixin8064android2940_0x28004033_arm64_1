package gm0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f254355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var) {
        super(2);
        this.f254355d = d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj2).longValue();
        d0.g(this.f254355d, (byte[]) obj, jLongValue);
        return f0.f319900a;
    }
}
