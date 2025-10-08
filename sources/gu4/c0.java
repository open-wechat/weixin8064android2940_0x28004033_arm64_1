package gu4;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class c0 extends g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f256169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ServiceConnection f256172g;

    public c0(Intent intent, String str, String str2, ServiceConnection serviceConnection) {
        this.f256169d = intent;
        this.f256170e = str;
        this.f256171f = str2;
        this.f256172g = serviceConnection;
    }

    @Override // gu4.h
    public void Jb(IBinder iBinder) throws RemoteException {
        String className = this.f256169d.getComponent().getClassName();
        String str = this.f256171f;
        String str2 = this.f256170e;
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", className, str2, str);
        if (iBinder == null) {
            return;
        }
        ComponentName componentName = new ComponentName(a3.f181960a, str2);
        ServiceConnection serviceConnection = this.f256172g;
        serviceConnection.onServiceConnected(componentName, iBinder);
        f0.f256191e.put(Integer.valueOf(serviceConnection.hashCode()), iBinder);
        iBinder.linkToDeath(new b0(this), 0);
    }
}
