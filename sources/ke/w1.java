package ke;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;
import com.tencent.skyline.jni.SkylineRuntimeInfo;

/* loaded from: classes8.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f288720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(z1 z1Var, di5.a aVar) {
        super(0);
        this.f288719d = z1Var;
        this.f288720e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("id:");
        z1 z1Var = this.f288719d;
        sb6.append(z1Var.f288746d);
        sb6.append(" updateSkylineRuntimeInfo");
        m2.j("SkylineView", sb6.toString(), null);
        SkylineRuntimeInfo skylineRuntimeInfo = (SkylineRuntimeInfo) this.f288720e.invoke();
        if (skylineRuntimeInfo != null) {
            SkylineRuntime skylineRuntime = z1Var.f288747e;
            if (skylineRuntime == null) {
                kotlin.jvm.internal.o.o("mSkylineRuntime");
                throw null;
            }
            skylineRuntime.updateRuntimeInfo(z1Var.f288746d, skylineRuntimeInfo);
            m2.j("SkylineView", "updateSkylineRuntimeInfo finished", null);
        }
        return oh5.f0.f319900a;
    }
}
