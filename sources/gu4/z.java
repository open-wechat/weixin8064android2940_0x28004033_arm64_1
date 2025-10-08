package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class z extends g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f256237d;

    public z(a0 a0Var) {
        this.f256237d = a0Var;
    }

    @Override // gu4.h
    public void Jb(IBinder iBinder) throws RemoteException {
        a0 a0Var = this.f256237d;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected() service == null", a0Var.f256159f.getComponent().getClassName(), a0Var.f256160g, a0Var.f256161h);
            return;
        }
        a0Var.f256163m.onServiceConnected(new ComponentName(a3.f181960a, a0Var.f256160g), iBinder);
        f0.f256191e.put(Integer.valueOf(a0Var.f256163m.hashCode()), iBinder);
        y yVar = new y(this);
        f0.f256192f.put(Integer.valueOf(a0Var.f256163m.hashCode()), yVar);
        iBinder.linkToDeath(yVar, 0);
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", a0Var.f256159f.getComponent().getClassName(), a0Var.f256160g, a0Var.f256161h);
    }
}
