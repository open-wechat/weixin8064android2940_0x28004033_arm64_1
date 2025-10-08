package rn1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class b implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f347552d;

    public b(f fVar) {
        this.f347552d = fVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        on1.c aVar;
        m2.j("MicroMsg.CDNDownloadClient", "onServiceConnected", null);
        f fVar = this.f347552d;
        int i16 = on1.b.f321088d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.mm.plugin.cdndownloader.aidl.ICDNDownloadService");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof on1.c)) ? new on1.a(iBinder) : (on1.c) iInterfaceQueryLocalInterface;
        }
        fVar.f347559e = aVar;
        f fVar2 = this.f347552d;
        fVar2.getClass();
        try {
            m2.j("MicroMsg.CDNDownloadClient", "registerCallback", null);
            fVar2.f347559e.Ke(fVar2.f347565n);
        } catch (RemoteException e16) {
            m2.e("MicroMsg.CDNDownloadClient", "registerCallback: " + e16.getMessage(), null);
        }
        f fVar3 = this.f347552d;
        fVar3.getClass();
        m2.j("MicroMsg.CDNDownloadClient", "resumeTaskWhenSvrConnected", null);
        HashSet hashSet = (HashSet) fVar3.f347561g;
        if (hashSet.size() > 0) {
            fVar3.b();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            CDNTaskInfo cDNTaskInfo = (CDNTaskInfo) it.next();
            m2.j("MicroMsg.CDNDownloadClient", "resumeTaskWhenSvrConnected, url: %s, resume: %b", cDNTaskInfo.f90118e, Boolean.valueOf(cDNTaskInfo.f90127q));
            try {
                if (cDNTaskInfo.f90127q) {
                    fVar3.f347559e.X8(cDNTaskInfo);
                } else {
                    fVar3.f347559e.i2(cDNTaskInfo);
                }
                ((d) fVar3.f347565n).v2(cDNTaskInfo.f90119f, 1, 0, "");
            } catch (RemoteException e17) {
                m2.e("MicroMsg.CDNDownloadClient", "resumeTaskWhenSvrConnected: " + e17, null);
                g0.INSTANCE.idkeyStat(710L, 0L, 1L, false);
            }
        }
        try {
            Object obj = f.f347557p;
            synchronized (obj) {
                obj.notifyAll();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.CDNDownloadClient", "onServiceDisconnected", null);
        f fVar = this.f347552d;
        if (((HashSet) fVar.f347561g).size() != 0) {
            Iterator it = ((HashSet) fVar.f347561g).iterator();
            while (it.hasNext()) {
                ((CDNTaskInfo) it.next()).f90127q = true;
            }
        }
    }
}
