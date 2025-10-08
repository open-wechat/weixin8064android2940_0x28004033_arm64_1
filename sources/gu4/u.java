package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class u extends g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f256222d;

    public u(v vVar) {
        this.f256222d = vVar;
    }

    @Override // gu4.h
    public void Jb(IBinder iBinder) throws RemoteException {
        f0.f256193g = false;
        v vVar = this.f256222d;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected() service == null", vVar.f256223d.getComponent().getClassName(), vVar.f256224e, vVar.f256225f);
            return;
        }
        vVar.f256227h.onServiceConnected(new ComponentName(a3.f181960a, vVar.f256224e), iBinder);
        f0.f256191e.put(Integer.valueOf(vVar.f256227h.hashCode()), iBinder);
        t tVar = new t(this);
        f0.f256192f.put(Integer.valueOf(vVar.f256227h.hashCode()), tVar);
        iBinder.linkToDeath(tVar, 0);
        m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", vVar.f256223d.getComponent().getClassName(), vVar.f256224e, vVar.f256225f);
    }
}
