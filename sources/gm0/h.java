package gm0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ d0 f254341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d0 d0Var) {
        super(2);
        this.f254341d = d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        byte[] audioData = (byte[]) obj;
        long jLongValue = ((Number) obj2).longValue();
        kotlin.jvm.internal.o.g(audioData, "audioData");
        d0.e(this.f254341d, audioData, jLongValue);
        return f0.f319900a;
    }
}
