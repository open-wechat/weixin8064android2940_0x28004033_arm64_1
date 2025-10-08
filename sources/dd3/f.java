package dd3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ g f210286d;

    public f(g gVar) {
        this.f210286d = gVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cb.f dVar;
        g gVar = this.f210286d;
        try {
            int i16 = cb.e.f21485d;
            if (iBinder == null) {
                dVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.iqoo.secure.antifraud.thirdpart.IAntiFraudDetectService");
                dVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof cb.f)) ? new cb.d(iBinder) : (cb.f) iInterfaceQueryLocalInterface;
            }
            gVar.f210290e = dVar;
            int iG = ((cb.d) gVar.f210290e).g(gVar.f210289d);
            if (iG != 1) {
                m2.j("MicroMsg.VAFM", "register failed: ret=" + iG, null);
            }
            gVar.f210290e.asBinder().linkToDeath(new e(this), 0);
        } catch (Throwable th6) {
            m2.e("MicroMsg.VAFM", "connect error: " + th6, null);
            gVar.f210290e = null;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f210286d.f210290e = null;
    }
}
