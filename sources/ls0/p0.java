package ls0;

import com.tencent.maas.camstudio.MJCamSpatialDesc;

/* loaded from: classes15.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamSpatialDesc f299906e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(f2 f2Var, MJCamSpatialDesc mJCamSpatialDesc) {
        super(1);
        this.f299905d = f2Var;
        this.f299906e = mJCamSpatialDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299905d.f299566d.k(this.f299906e, new i1(it));
        return oh5.f0.f319900a;
    }
}
