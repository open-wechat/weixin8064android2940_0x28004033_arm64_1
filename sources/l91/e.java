package l91;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final int f296793d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f296794e;

    /* renamed from: f, reason: collision with root package name */
    public final String f296795f;

    public e(int i16, String TAG, di5.a onProgressLoadSuccess) {
        o.g(TAG, "TAG");
        o.g(onProgressLoadSuccess, "onProgressLoadSuccess");
        this.f296793d = i16;
        this.f296794e = onProgressLoadSuccess;
        this.f296795f = "AppBrandPreLoadingServiceConnection[" + TAG + ']';
        String str = z.f182616a;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rb1.c aVar;
        String str = this.f296795f;
        m2.j(str, "onServiceConnected: name = " + componentName, null);
        int i16 = rb1.b.f343927d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.appbrand.preloading.IAppBrandProgressTriggerCall");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rb1.c)) ? new rb1.a(iBinder) : (rb1.c) iInterfaceQueryLocalInterface;
        }
        try {
            if (aVar.x3(0) == 1) {
                this.f296794e.invoke();
                m2.j(str, "onServiceConnected: IPC_TRIGGER_PROGRESS_SUCCESS", null);
            }
        } catch (Exception e16) {
            m2.e(str, "onServiceConnected: ", e16);
            h.f296797a.a(this.f296793d);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j(this.f296795f, "disconnected", null);
    }
}
