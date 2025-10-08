package xh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f423828d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var) {
        super(0);
        this.f423828d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var = oh5.f0.f319900a;
        StringBuilder sb6 = new StringBuilder("[start] mixThread=");
        f0 f0Var2 = this.f423828d;
        sb6.append(f0Var2.f423857z);
        m2.j("MicroMsg.Media.VideoMixer", sb6.toString(), null);
        try {
            f0Var2.g();
            f0.c(f0Var2);
            return f0Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.Media.VideoMixer", e16, "error on startVideoMixer", new Object[0]);
            di5.r rVar = f0Var2.f423833b;
            if (rVar == null) {
                return null;
            }
            yh3.a aVar = f0Var2.f423832a;
            rVar.E(aVar.f436950e, aVar.f436951f, Boolean.FALSE, -1);
            return f0Var;
        }
    }
}
