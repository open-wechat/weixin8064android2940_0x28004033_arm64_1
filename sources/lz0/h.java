package lz0;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import iz0.x;
import rg0.j1;

/* loaded from: classes10.dex */
public class h extends y55.f {

    /* renamed from: q, reason: collision with root package name */
    public final x f301440q = new x();

    /* renamed from: r, reason: collision with root package name */
    public final iz0.k f301441r = new iz0.k();

    @Override // y55.f
    public void d() {
        super.d();
        m2.j("MicroMsg.LaunchAAInteractor", "LaunchAAInteractor, onCreate", null);
        iz0.t tVar = this.f301440q.f275195a;
        tVar.getClass();
        j1.i();
        j1.n().f345592b.a(1624, tVar);
        j1.i();
        j1.n().f345592b.a(1655, tVar);
        j1.i();
        j1.n().f345592b.a(2831, tVar);
        iz0.i iVar = this.f301441r.f275174a;
        iVar.getClass();
        m2.j("MicroMsg.AAOperationData", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        j1.i();
        j1.n().f345592b.a(1698, iVar);
    }

    @Override // y55.f
    public void e() {
        super.e();
        m2.j("MicroMsg.LaunchAAInteractor", "LaunchAAInteractor, onDestroy", null);
        iz0.t tVar = this.f301440q.f275195a;
        tVar.getClass();
        j1.i();
        j1.n().f345592b.s(1624, tVar);
        j1.i();
        j1.n().f345592b.s(1655, tVar);
        j1.i();
        j1.n().f345592b.s(2831, tVar);
        iz0.i iVar = this.f301441r.f275174a;
        iVar.getClass();
        m2.j("MicroMsg.AAOperationData", "uninit", null);
        j1.i();
        j1.n().f345592b.s(1698, iVar);
    }
}
