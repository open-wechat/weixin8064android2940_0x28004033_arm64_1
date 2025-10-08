package pk0;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f327858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f327859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, boolean z16) {
        super(0);
        this.f327858d = c0Var;
        this.f327859e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f327858d;
        if (c0Var.f327887g == null) {
            m2.j(c0Var.f327863y, "startImpl but magicBrush null", null);
            c0Var.k0();
        }
        c0Var.H = this.f327859e;
        c0Var.G = true;
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = c0Var;
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.a(c0Var.N);
        HashSet hashSet = c0Var.f327862x.f337750d;
        if (hashSet != null) {
            n4.a(mBBuildConfig, hashSet);
        }
        c0Var.f0(mBBuildConfig);
        c0Var.g0();
        return oh5.f0.f319900a;
    }
}
