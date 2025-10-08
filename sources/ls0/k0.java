package ls0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299738d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(f2 f2Var) {
        super(1);
        this.f299738d = f2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJCamSession mJCamSession = this.f299738d.f299566d;
        i1 i1Var = new i1(it);
        mJCamSession.getClass();
        mJCamSession.F(new MJBeautyAdjustmentDesc(), i1Var);
        return oh5.f0.f319900a;
    }
}
