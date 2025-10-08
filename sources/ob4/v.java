package ob4;

import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317733d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar) {
        super(1);
        this.f317733d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jm0.b iMediaCodecTransEncoder = (jm0.b) obj;
        kotlin.jvm.internal.o.g(iMediaCodecTransEncoder, "iMediaCodecTransEncoder");
        y yVar = this.f317733d;
        iMediaCodecTransEncoder.f280957c = new t(yVar);
        iMediaCodecTransEncoder.f280958d = new u(yVar);
        iMediaCodecTransEncoder.f280960f = true;
        return f0.f319900a;
    }
}
