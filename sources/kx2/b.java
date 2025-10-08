package kx2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b implements ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f294468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f294469e;

    public b(i iVar, g gVar) {
        this.f294469e = iVar;
        this.f294468d = gVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b7.c aVar;
        g gVar = this.f294468d;
        i iVar = this.f294469e;
        iVar.getClass();
        int i16 = b7.b.f12837d;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
            aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b7.c)) ? new b7.a(iBinder) : (b7.c) iInterfaceQueryLocalInterface;
        }
        iVar.f294484b = aVar;
        String packageName = iVar.f294483a.getPackageName();
        try {
            int iG = ((b7.a) iVar.f294484b).g(3, packageName, "inapp");
            if (iG != 0) {
                if (gVar != null) {
                    gVar.a(new j(iG, "Error checking for billing v3 support."));
                }
            } else {
                ((b7.a) iVar.f294484b).g(3, packageName, "subs");
                iVar.f294486d = true;
                if (gVar != null) {
                    gVar.a(new j(0, "Setup successful."));
                }
            }
        } catch (RemoteException e16) {
            if (gVar != null) {
                gVar.a(new j(TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "RemoteException while setting up in-app billing."));
            }
            m2.n("MicroMsg.IabHelper", e16, "", new Object[0]);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        i iVar = this.f294469e;
        iVar.getClass();
        iVar.f294484b = null;
    }
}
