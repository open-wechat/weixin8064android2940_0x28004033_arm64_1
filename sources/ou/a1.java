package ou;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a1 extends c0 {
    public FrameLayout G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(mu.w flutterPlugin) {
        super(flutterPlugin);
        kotlin.jvm.internal.o.g(flutterPlugin, "flutterPlugin");
    }

    @Override // pk0.j0, j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.F3(envId, msg);
        m2.e("MagicEcsTLSubscribeBiz", "onJSException envId:" + envId + " msg:" + msg, null);
    }

    @Override // ou.c0, pk0.j0
    public void I() {
        m2.j("MagicEcsTLSubscribeBiz", "destroyBrandServiceBiz", null);
        if (vs4.c.a()) {
            ah0.v.V(new x0(this));
        }
        super.I();
    }

    @Override // pk0.j0
    public String L() {
        return "MagicEcsTimelineSubscribe";
    }

    @Override // ou.c0, pk0.j0
    public void P() {
        super.P();
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139131h = vs4.c.a();
        ((rd5.t0) rd5.t0.f344539d).g(new y0(this, mBBuildConfig));
    }

    @Override // ou.c0, pk0.j0, j23.q
    public void b() {
        super.b();
        m2.j("MagicEcsTLSubscribeBiz", "onMainScriptInjected", null);
        ((rd5.t0) rd5.t0.f344539d).p(z0.f322461d);
    }

    @Override // pk0.j0
    public void g0() {
        super.g0();
        m2.j("MagicEcsTLSubscribeBiz", "start", null);
    }

    @Override // ou.c0, pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
        m2.j("MagicEcsTLSubscribeBiz", "onCreated", null);
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        m2.j("MagicEcsTLSubscribeBiz", "onDestroy reason:" + i16, null);
    }
}
