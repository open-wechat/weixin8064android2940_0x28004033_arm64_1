package gv;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;

/* loaded from: classes8.dex */
public final class o1 extends v0 {
    public FrameLayout E;
    public final HashSet F;
    public final HashSet G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(ev.b flutterPlugin) {
        super(flutterPlugin);
        kotlin.jvm.internal.o.g(flutterPlugin, "flutterPlugin");
        hv.b bVarA = hv.a.f265256a.a("MagicBrandService");
        j23.o0 o0VarAa = ((com.tencent.mm.advertise.impl.jsapi.v) ((ej.j) bv4.n0.c(ej.j.class))).aa("MagicBrandService");
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb = ((h4) bv4.n0.c(h4.class)).Ab(508);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        r4 r4Var = (r4) ((r3) bv4.n0.c(r3.class));
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb2 = ((h4) bv4.n0.c(h4.class)).Ab(408);
        kotlin.jvm.internal.o.e(j0VarAb2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        r4 r4Var2 = (r4) ((r3) bv4.n0.c(r3.class));
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb3 = ((h4) bv4.n0.c(h4.class)).Ab(764);
        kotlin.jvm.internal.o.e(j0VarAb3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        HashSet hashSetB = ph5.p1.b(r4Var.fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, "MagicBrandService"), r4Var2.fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb2, "MagicBrandService"), ((r4) ((r3) bv4.n0.c(r3.class))).fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb3, "MagicBrandService"));
        hashSetB.addAll(bVarA.f265257a);
        hashSetB.addAll(o0VarAa.f276239a);
        this.F = hashSetB;
        String name = ((h4) bv4.n0.c(h4.class)).Ab(o8.CTRL_INDEX).getClass().getName();
        String name2 = ((h4) bv4.n0.c(h4.class)).Ab(66505).getClass().getName();
        String name3 = ((h4) bv4.n0.c(h4.class)).Ab(66506).getClass().getName();
        String name4 = ((h4) bv4.n0.c(h4.class)).Ab(66648).getClass().getName();
        new x61.a1();
        HashSet hashSetB2 = ph5.p1.b(name, name2, name3, name4, x61.a1.class.getName());
        hashSetB2.addAll(bVarA.f265258b);
        hashSetB2.addAll(o0VarAa.f276240b);
        this.G = hashSetB2;
    }

    @Override // pk0.j0, j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.F3(envId, msg);
        m2.e("MagicBrandServiceBiz", "onJSException envId:" + envId + " msg:" + msg, null);
    }

    @Override // gv.v0, pk0.j0
    public void I() {
        m2.j("MagicBrandServiceBiz", "destroyBrandServiceBiz", null);
        if (vs4.c.a()) {
            ah0.v.V(new l1(this));
        }
        super.I();
    }

    @Override // pk0.j0
    public String L() {
        return "MagicBrandService";
    }

    @Override // gv.v0, pk0.j0
    public void P() {
        super.P();
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.a(this.F);
        n4.a(mBBuildConfig, this.G);
        ((rd5.t0) rd5.t0.f344539d).g(new m1(this, mBBuildConfig));
    }

    @Override // gv.v0, pk0.j0, j23.q
    public void b() {
        super.b();
        m2.j("MagicBrandServiceBiz", "onMainScriptInjected", null);
        ((rd5.t0) rd5.t0.f344539d).p(new n1(this));
    }

    @Override // pk0.j0
    public void g0() {
        super.g0();
        m2.j("MagicBrandServiceBiz", "start", null);
    }

    @Override // gv.v0, pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
        m2.j("MagicBrandServiceBiz", "onCreated", null);
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        m2.j("MagicBrandServiceBiz", "onDestroy reason:" + i16, null);
    }
}
