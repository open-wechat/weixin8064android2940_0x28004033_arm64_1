package lk0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nk0.x f298568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f298569e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f298570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(nk0.x xVar, di5.l lVar, a0 a0Var) {
        super(0);
        this.f298568d = xVar;
        this.f298569e = lVar;
        this.f298570f = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("preLayout finish ");
        nk0.x xVar = this.f298568d;
        sb6.append(xVar);
        m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", sb6.toString(), null);
        this.f298569e.invoke(Double.valueOf(dk0.b.b(Integer.valueOf(xVar.f312500g))));
        if (!xVar.f312506m) {
            this.f298570f.o(xVar);
        }
        return f0.f319900a;
    }
}
