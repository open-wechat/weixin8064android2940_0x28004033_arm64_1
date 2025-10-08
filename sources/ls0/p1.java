package ls0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;

/* loaded from: classes15.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJBeautyAdjustmentDesc f299908e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(f2 f2Var, MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc) {
        super(1);
        this.f299907d = f2Var;
        this.f299908e = mJBeautyAdjustmentDesc;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f299907d.f299566d.F(this.f299908e, new i1(it));
        return oh5.f0.f319900a;
    }
}
