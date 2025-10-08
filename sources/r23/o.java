package r23;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.tencent.mm.plugin.magicbrush.u3;

/* loaded from: classes8.dex */
public final class o implements u3 {

    /* renamed from: d, reason: collision with root package name */
    public final u3 f341638d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f341639e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f341640f;

    public o(u3 client, di5.l errorCallback) {
        kotlin.jvm.internal.o.g(client, "client");
        kotlin.jvm.internal.o.g(errorCallback, "errorCallback");
        this.f341638d = client;
        this.f341639e = errorCallback;
        this.f341640f = true;
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void A7(String instanceName, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new d(this, instanceName, i16, z16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Af(String instanceName, int i16, int i17, int i18, int i19, int i26, int i27) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new g(this, instanceName, i16, i17, i18, i19, i26, i27));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void Rb(String instanceName, String envId, String msg) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        c(new l(this, instanceName, envId, msg));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void X4(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new h(this, instanceName));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public String Y8(String instanceName, String event, String data, String str) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        try {
        } catch (RemoteException e16) {
            this.f341640f = false;
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            this.f341639e.invoke(stackTraceString);
        }
        String strInvoke = this.f341640f ? new b(this, instanceName, event, data, str).invoke() : "{\"errMsg\":\"Not handled\", \"errCode\": -1}";
        return (String) strInvoke;
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void aa(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new n(this, instanceName));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        IBinder iBinderAsBinder = this.f341638d.asBinder();
        kotlin.jvm.internal.o.f(iBinderAsBinder, "asBinder(...)");
        return iBinderAsBinder;
    }

    public final void c(di5.a aVar) {
        try {
            if (this.f341640f) {
                aVar.invoke();
            }
        } catch (RemoteException e16) {
            this.f341640f = false;
            String stackTraceString = Log.getStackTraceString(e16);
            kotlin.jvm.internal.o.f(stackTraceString, "getStackTraceString(...)");
            this.f341639e.invoke(stackTraceString);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void e9(String instanceName, int i16, float[] left, float[] top, float[] width, float[] height) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(left, "left");
        kotlin.jvm.internal.o.g(top, "top");
        kotlin.jvm.internal.o.g(width, "width");
        kotlin.jvm.internal.o.g(height, "height");
        c(new f(this, instanceName, i16, left, top, width, height));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ge(String instanceName, int i16, String msg) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(msg, "msg");
        c(new k(this, instanceName, i16, msg));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void l(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new i(this, instanceName));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void w8(String instanceName, int i16, int i17, int i18, int i19, int i26, int i27) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new c(this, instanceName, i16, i17, i18, i19, i26, i27));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void x8(String instanceName, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new e(this, instanceName, i16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void y8(String instanceName, boolean z16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        c(new j(this, instanceName, z16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void ya(String instanceName, String event, String data, String str, int i16) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        c(new a(this, instanceName, event, data, str, i16));
    }

    @Override // com.tencent.mm.plugin.magicbrush.u3
    public void yg(String instanceName, String logStr) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(logStr, "logStr");
        c(new m(this, instanceName, logStr));
    }
}
