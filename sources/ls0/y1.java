package ls0;

import com.tencent.maas.camstudio.MJCamSegmentationDesc;

/* loaded from: classes15.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamSegmentationDesc f300178e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(f2 f2Var, MJCamSegmentationDesc mJCamSegmentationDesc) {
        super(1);
        this.f300177d = f2Var;
        this.f300178e = mJCamSegmentationDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f300177d.f299566d.T(this.f300178e, new i1(it));
        return oh5.f0.f319900a;
    }
}
