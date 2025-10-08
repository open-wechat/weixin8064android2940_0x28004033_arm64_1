package p23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f323905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(r0 r0Var, boolean z16) {
        super(0);
        this.f323904d = r0Var;
        this.f323905e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        j23.b0 b0Var;
        MBBuildConfig mBBuildConfig = this.f323904d.f323885f;
        if (mBBuildConfig != null && (b0Var = mBBuildConfig.f139139s) != null) {
            StringBuilder sb6 = new StringBuilder("onSwitch: ");
            boolean z16 = this.f323905e;
            sb6.append(z16);
            m2.j("MBInspectorImpl", sb6.toString(), null);
            s65.a1.f(new b43.w((b43.z) b0Var, z16));
        }
        return oh5.f0.f319900a;
    }
}
