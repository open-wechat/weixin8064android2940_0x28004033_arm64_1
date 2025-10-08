package r23;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.Surface;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.plugin.magicbrush.u3;

/* loaded from: classes8.dex */
public final class h0 implements e4 {

    /* renamed from: d, reason: collision with root package name */
    public final e4 f341618d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f341619e;

    public h0(e4 service, di5.l errorCallback) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(errorCallback, "errorCallback");
        this.f341618d = service;
        this.f341619e = errorCallback;
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void D6(String instanceName, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new f0(this, instanceName, z16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void G3(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new g0(this, instanceName));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public String K7() {
        String strK7 = this.f341618d.K7();
        kotlin.jvm.internal.o.f(strK7, "getServerHostProcessName(...)");
        return strK7;
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void N7(String instanceName, String event, String data) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        c(new z(this, instanceName, event, data));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void Oe(String process, u3 mgr) {
        kotlin.jvm.internal.o.g(process, "process");
        kotlin.jvm.internal.o.g(mgr, "mgr");
        c(new d0(this, process, mgr));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void P3(String instanceName, MBBuildConfig config) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(config, "config");
        c(new y(this, instanceName, config));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void Zd(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new e0(this, instanceName));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        IBinder iBinderAsBinder = this.f341618d.asBinder();
        kotlin.jvm.internal.o.f(iBinderAsBinder, "asBinder(...)");
        return iBinderAsBinder;
    }

    public final void c(di5.a aVar) {
        try {
            aVar.invoke();
        } catch (RemoteException e16) {
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            this.f341619e.invoke(stackTraceString);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void e7(String instanceName, String script, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(script, "script");
        c(new t(this, instanceName, script, i16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void ef(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new u(this, instanceName, i16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void k3(String instanceName, int i16, Surface surface, int i17, int i18) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(surface, "surface");
        c(new a0(this, instanceName, i16, surface, i17, i18));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void le(String instanceName, int i16, int i17, int i18, long j16, int[] pointerIds, float[] x16, float[] y16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(pointerIds, "pointerIds");
        kotlin.jvm.internal.o.g(x16, "x");
        kotlin.jvm.internal.o.g(y16, "y");
        c(new x(this, instanceName, i16, i17, i18, j16, pointerIds, x16, y16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void lh(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new b0(this, instanceName, i16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void se(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new w(this, instanceName));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void u7(String instanceName, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new c0(this, instanceName, i16, i17, i18));
    }

    @Override // com.tencent.mm.plugin.magicbrush.e4
    public void w6(String instanceName, int i16, String result) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(result, "result");
        c(new v(this, instanceName, i16, result));
    }
}
