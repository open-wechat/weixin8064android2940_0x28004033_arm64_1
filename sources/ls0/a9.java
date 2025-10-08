package ls0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class a9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJBeautyAdjustmentDesc f299439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(MJBeautyAdjustmentDesc mJBeautyAdjustmentDesc) {
        super(2);
        this.f299439d = mJBeautyAdjustmentDesc;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.F(this.f299439d, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
