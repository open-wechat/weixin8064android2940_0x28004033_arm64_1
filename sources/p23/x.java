package p23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323928e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r0 r0Var, String str) {
        super(0);
        this.f323927d = r0Var;
        this.f323928e = str;
    }

    @Override // di5.a
    public Object invoke() {
        j23.b0 b0Var;
        MBBuildConfig mBBuildConfig = this.f323927d.f323885f;
        if (mBBuildConfig != null && (b0Var = mBBuildConfig.f139139s) != null) {
            String str = this.f323928e;
            kotlin.jvm.internal.o.g(str, "str");
            s65.a1.f(new b43.v((b43.z) b0Var, str));
        }
        return oh5.f0.f319900a;
    }
}
