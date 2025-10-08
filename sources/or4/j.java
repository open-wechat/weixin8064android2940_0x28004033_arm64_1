package or4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public class j implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f321520d;

    public j(k kVar) {
        this.f321520d = kVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        h fVar;
        int i16 = g.f321518d;
        if (iBinder == null) {
            fVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.remoteservice.ICommRemoteServer");
            fVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) ? new f(iBinder) : (h) iInterfaceQueryLocalInterface;
        }
        k kVar = this.f321520d;
        kVar.f321522b = fVar;
        List list = kVar.f321521a;
        for (Runnable runnable : (Runnable[]) ((LinkedList) list).toArray(new Runnable[((LinkedList) list).size()])) {
            if (runnable != null) {
                runnable.run();
            }
        }
        ((LinkedList) kVar.f321521a).clear();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        k kVar = this.f321520d;
        kVar.f321522b = null;
        a3.f181960a.unbindService(kVar.f321523c);
    }
}
