package ke;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;

/* loaded from: classes8.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(z1 z1Var) {
        super(0);
        this.f288642d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("id:");
        z1 z1Var = this.f288642d;
        sb6.append(z1Var.f288746d);
        sb6.append(" appIsDetached");
        m2.j("SkylineView", sb6.toString(), null);
        SkylineLogic.appIsDetached(z1Var.f288746d);
        return oh5.f0.f319900a;
    }
}
