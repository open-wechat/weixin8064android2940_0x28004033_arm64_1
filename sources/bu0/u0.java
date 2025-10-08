package bu0;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.pigeon.biz.PersonalCenterJumpInfo;

/* loaded from: classes8.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PersonalCenterJumpInfo f17952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(PersonalCenterJumpInfo personalCenterJumpInfo) {
        super(1);
        this.f17952d = personalCenterJumpInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        j11.w0 w0Var = new j11.w0();
        PersonalCenterJumpInfo personalCenterJumpInfo = this.f17952d;
        Long scene = personalCenterJumpInfo.getScene();
        w0Var.f275967k = scene != null ? (int) scene.longValue() : 0;
        w0Var.f275954c = iIntValue;
        w0Var.f275968l = personalCenterJumpInfo.getSceneNote();
        w0Var.f275952b = personalCenterJumpInfo.getAppId();
        w0Var.f275960f = personalCenterJumpInfo.getEnterPath();
        ((oc) ((b5) bv4.n0.c(b5.class))).Pa(w0Var, new t0());
        return oh5.f0.f319900a;
    }
}
