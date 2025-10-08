package q23;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b1 f332633d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f332634e;

    /* renamed from: f */
    public final /* synthetic */ boolean f332635f;

    /* renamed from: g */
    public final /* synthetic */ int f332636g;

    /* renamed from: h */
    public final /* synthetic */ int f332637h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b1 b1Var, di5.l lVar, boolean z16, int i16, int i17) {
        super(0);
        this.f332633d = b1Var;
        this.f332634e = lVar;
        this.f332635f = z16;
        this.f332636g = i16;
        this.f332637h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        MagicBrush magicBrush = this.f332633d.f332567r;
        if (magicBrush == null || magicBrush.d() || this.f332633d.G) {
            m2.j(this.f332633d.L, "hy: not initializing magicbrush", null);
            this.f332634e.invoke(null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new o(this.f332633d, this.f332634e, this.f332635f, this.f332636g, this.f332637h));
        }
        return oh5.f0.f319900a;
    }
}
