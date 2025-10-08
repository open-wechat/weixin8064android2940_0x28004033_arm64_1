package ne;

import io.flutter.plugin.platform.SkylineTextureLogic;

/* loaded from: classes8.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f310577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f310578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f310579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f310580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(Integer num, int i16, float f16, float f17) {
        super(0);
        this.f310577d = num;
        this.f310578e = i16;
        this.f310579f = f16;
        this.f310580g = f17;
    }

    @Override // di5.a
    public Object invoke() {
        SkylineTextureLogic.updateSkylineTextureScale(this.f310577d.intValue(), this.f310578e, this.f310579f, this.f310580g);
        return oh5.f0.f319900a;
    }
}
