package kj;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.sdk.platformtools.m2;
import h11.k;
import j23.o0;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import v01.m;
import vs4.c;
import y33.i;

/* loaded from: classes8.dex */
public final class a extends gj.a {

    /* renamed from: d, reason: collision with root package name */
    public final o0 f290505d;

    public a(o0 jsApiSet) {
        o.g(jsApiSet, "jsApiSet");
        this.f290505d = jsApiSet;
    }

    @Override // j23.w
    public void b() {
        m2.j("MicroMsg.MagicAdvertisePublicService", "onMainScriptInjected", null);
    }

    @Override // j23.w
    public void e(String envId, String msg) {
        o.g(envId, "envId");
        o.g(msg, "msg");
        m2.e("MicroMsg.MagicAdvertisePublicService", "onJSException envId:" + envId + ",msg:" + msg, null);
    }

    @Override // j23.w
    public void onCreated() {
        m2.j("MicroMsg.MagicAdvertisePublicService", "onCreated", null);
    }

    @Override // j23.w
    public void onDestroy() throws Exception {
        ((i11.a) ((k) n0.c(k.class))).aa("MagicAdPublicService");
        ((h11.a) ((m) n0.c(m.class))).aa("MagicAdPublicService");
        m2.j("MicroMsg.MagicAdvertisePublicService", "onDestroy", null);
    }

    @Override // j23.w
    public MBBuildConfig t() {
        m2.j("MicroMsg.MagicAdvertisePublicService", "onProvideConfig", null);
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139140t = ((i) n0.c(i.class)).ah(1.0E-5f);
        mBBuildConfig.f139131h = c.a();
        mBBuildConfig.f139132i = false;
        o0 o0Var = this.f290505d;
        mBBuildConfig.a(o0Var.f276239a);
        n4.a(mBBuildConfig, new HashSet(o0Var.f276240b));
        return mBBuildConfig;
    }
}
