package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class a7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f424814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ha f424815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f424816f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f424817g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(FinderThumbPlayerProxy finderThumbPlayerProxy, ha haVar, long j16, long j17) {
        super(0);
        this.f424814d = finderThumbPlayerProxy;
        this.f424815e = haVar;
        this.f424816f = j16;
        this.f424817g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        u8 lifecycle = this.f424814d.getLifecycle();
        if (lifecycle != null) {
            pa.e(lifecycle, this.f424815e.f424938d, ((int) this.f424816f) / 1000, ((int) this.f424817g) / 1000, null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
