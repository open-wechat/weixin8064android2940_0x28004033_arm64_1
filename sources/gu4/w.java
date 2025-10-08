package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class w implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ x f256231d;

    public w(x xVar) {
        this.f256231d = xVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        x xVar = this.f256231d;
        xVar.f256235g.onServiceDisconnected(new ComponentName(a3.f181960a, xVar.f256233e));
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", xVar.f256232d.getComponent().getClassName(), xVar.f256233e, xVar.f256234f);
    }
}
