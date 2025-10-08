package fy;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.sdk.platformtools.m2;
import j23.o0;
import j23.v;
import java.util.HashSet;
import l23.g0;

/* loaded from: classes8.dex */
public final class j extends i implements v {

    /* renamed from: d, reason: collision with root package name */
    public final o0 f234013d;

    public j(o0 jsApiSet) {
        kotlin.jvm.internal.o.g(jsApiSet, "jsApiSet");
        this.f234013d = jsApiSet;
    }

    @Override // j23.w
    public void b() {
        m2.j("MicroMsg.MagicEcsPublicService", "onMainScriptInjected", null);
    }

    @Override // j23.w
    public void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e("MicroMsg.MagicEcsPublicService", "onJSException envId:" + envId + ",msg:" + msg, null);
    }

    @Override // j23.w
    public void onCreated() {
        m2.j("MicroMsg.MagicEcsPublicService", "onCreated", null);
    }

    @Override // j23.w
    public void onDestroy() {
        m2.j("MicroMsg.MagicEcsPublicService", "onDestroy", null);
    }

    @Override // j23.w
    public MBBuildConfig t() {
        m2.j("MicroMsg.MagicEcsPublicService", "onProvideConfig", null);
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139140t = ((y33.i) n0.c(y33.i.class)).ah(1.0E-5f);
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.f139132i = false;
        o0 o0Var = this.f234013d;
        mBBuildConfig.a(o0Var.f276239a);
        n4.a(mBBuildConfig, new HashSet(o0Var.f276240b));
        return mBBuildConfig;
    }

    @Override // j23.v
    public g0 v(String version) {
        kotlin.jvm.internal.o.g(version, "version");
        bv4.m mVarC = n0.c(j4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return ((v) ((l23.q) j4.R8((j4) mVarC, "MagicEcsPublicService", null, 2, null))).v(version);
    }
}
