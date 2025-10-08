package et0;

import oh5.f0;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ long f223757d;

    /* renamed from: e */
    public final /* synthetic */ c2.n f223758e;

    /* renamed from: f */
    public final /* synthetic */ float f223759f;

    /* renamed from: g */
    public final /* synthetic */ long f223760g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16, c2.n nVar, float f16, long j17) {
        super(1);
        this.f223757d = j16;
        this.f223758e = nVar;
        this.f223759f = f16;
        this.f223760g = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c2.i Canvas = (c2.i) obj;
        kotlin.jvm.internal.o.g(Canvas, "$this$Canvas");
        q.b(Canvas, 0.0f, 360.0f, this.f223757d, this.f223758e, 0.0f, 16, null);
        q.b(Canvas, 270.0f, 360.0f * this.f223759f, this.f223760g, this.f223758e, 0.0f, 16, null);
        return f0.f319900a;
    }
}
