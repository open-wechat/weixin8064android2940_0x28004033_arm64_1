package gv;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class x extends v0 {
    public FrameLayout E;
    public final HashSet F;
    public final HashSet G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ev.a flutterPlugin) {
        super(flutterPlugin);
        kotlin.jvm.internal.o.g(flutterPlugin, "flutterPlugin");
        hv.b bVarA = hv.a.f265256a.a("MagicAdBrandService");
        j23.o0 o0VarAa = ((com.tencent.mm.advertise.impl.jsapi.v) ((ej.j) bv4.n0.c(ej.j.class))).aa("MagicAdBrandService");
        HashSet hashSetB = ph5.p1.b(new lv.f(), new lv.e(), new nv.a(), new lv.g());
        hashSetB.addAll(bVarA.f265257a);
        hashSetB.addAll(o0VarAa.f276239a);
        this.F = hashSetB;
        HashSet hashSet = new HashSet();
        hashSet.addAll(bVarA.f265258b);
        hashSet.addAll(o0VarAa.f276240b);
        this.G = hashSet;
    }

    @Override // pk0.j0, j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.F3(envId, msg);
        m2.e("MagicAdBrandServiceBiz", "onJSException envId:" + envId + " msg:" + msg, null);
    }

    @Override // gv.v0, pk0.j0
    public void I() {
        m2.j("MagicAdBrandServiceBiz", "destroyADBrandServiceBiz", null);
        super.I();
        if (vs4.c.a()) {
            ah0.v.V(new u(this));
        }
    }

    @Override // pk0.j0
    public String L() {
        return "MagicAdBrandService";
    }

    @Override // gv.v0, pk0.j0
    public void P() {
        super.P();
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.a(this.F);
        n4.a(mBBuildConfig, this.G);
        mBBuildConfig.a(ph5.b0.c(new ak0.e()));
        ((rd5.t0) rd5.t0.f344539d).g(new v(this, mBBuildConfig));
        m2.j("MagicAdBrandServiceBiz", "MagicAdAppBrandBizService setup", null);
    }

    @Override // gv.v0, pk0.j0, j23.q
    public void b() {
        m2.j("MagicAdBrandServiceBiz", "onMainScriptInjected", null);
        super.b();
        ((rd5.t0) rd5.t0.f344539d).p(new w(this));
    }

    @Override // pk0.j0
    public void g0() {
        super.g0();
        m2.j("MagicAdBrandServiceBiz", "start", null);
    }

    @Override // gv.v0, pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
        m2.j("MagicAdBrandServiceBiz", "onCreated", null);
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        m2.j("MagicAdBrandServiceBiz", "onDestroy reason:" + i16, null);
    }
}
