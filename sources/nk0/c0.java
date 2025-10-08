package nk0;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import l23.g0;

/* loaded from: classes8.dex */
public final class c0 extends i {

    /* renamed from: d */
    public final Collection f312461d;

    /* renamed from: e */
    public j23.x f312462e;

    /* renamed from: f */
    public l23.q f312463f;

    public c0(Collection jsApiSet) {
        kotlin.jvm.internal.o.g(jsApiSet, "jsApiSet");
        this.f312461d = jsApiSet;
    }

    @Override // j23.w
    public void b() {
        m2.j("MicroMsg.MagicSclService", "onMainScriptInjected", null);
    }

    @Override // j23.w
    public void e(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e("MicroMsg.MagicSclService", "onJSException envId:" + envId + ",msg:" + msg, null);
    }

    @Override // j23.w
    public void i(int i16) {
        m2.j("MicroMsg.MagicSclService", "onCanvasViewFirstFrameRender " + i16, null);
    }

    @Override // j23.w
    public void onCreated() {
        m2.j("MicroMsg.MagicSclService", "onCreated", null);
    }

    @Override // j23.w
    public void onDestroy() {
        m2.j("MicroMsg.MagicSclService", "onDestroy", null);
        this.f312462e = null;
        this.f312463f = null;
        a43.o oVar = (a43.o) ((a43.j) n0.c(a43.j.class));
        oVar.getClass();
        m2.j("MicroMsg.MBExternalFinderLive", "clearAll", null);
        HashMap map = oVar.f959d;
        Collection collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((a43.v) it.next()).b();
        }
        map.clear();
    }

    @Override // j23.w
    public void s(j23.x dispatcher) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        this.f312462e = dispatcher;
    }

    @Override // j23.w
    public MBBuildConfig t() {
        m2.j("MicroMsg.MagicSclService", "onProvideConfig", null);
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        mBBuildConfig.f139140t = ((y33.i) n0.c(y33.i.class)).ah(1.0E-5f);
        mBBuildConfig.f139142v = this;
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.a(this.f312461d);
        return mBBuildConfig;
    }

    @Override // j23.v
    public g0 v(String version) {
        kotlin.jvm.internal.o.g(version, "version");
        m2.j("MicroMsg.MagicSclService", "hy: on request provide plugin from scl service", null);
        synchronized (this) {
            if (this.f312463f == null) {
                bv4.m mVarC = n0.c(j4.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                this.f312463f = (l23.q) j4.R8((j4) mVarC, "MagicSclPublicService", null, 2, null);
            }
            kotlin.jvm.internal.o.d(this.f312463f);
        }
        bv4.m mVarC2 = n0.c(j4.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        return ((j23.v) ((l23.q) j4.R8((j4) mVarC2, "MagicSclPublicService", null, 2, null))).v(version);
    }
}
