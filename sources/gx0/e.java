package gx0;

import android.content.Context;
import b43.z;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.g4;
import com.tencent.mm.plugin.magicbrush.g5;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import p23.p0;
import p23.r0;
import y33.i;

/* loaded from: classes8.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f256763d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f256763d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        r3 r3Var = (r3) n0.c(r3.class);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ((r4) r3Var).getClass();
        z zVar = new z(context);
        f fVar = this.f256763d;
        fVar.f256771n = zVar;
        e0 e0VarAa = ((g5) ((g4) n0.c(g4.class))).aa("MagicNewAdPlayable");
        r0 r0Var = (r0) e0VarAa;
        r0Var.u(fVar);
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = fVar;
        mBBuildConfig.f139136p = fVar;
        mBBuildConfig.f139139s = zVar;
        mBBuildConfig.f139141u = true;
        mBBuildConfig.f139140t = ((i) n0.c(i.class)).ah(0.1f);
        mBBuildConfig.a(fVar.f256773p);
        mBBuildConfig.f139131h = vs4.c.a();
        r0Var.A(mBBuildConfig);
        m2.j("MicroMsg.AppBrand.MagicNewPlayableBiz", "MagicBrush setUp", null);
        fVar.f256764d = e0VarAa;
        r0Var.w(new p0(r0Var));
        return f0.f319900a;
    }
}
