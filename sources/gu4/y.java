package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class y implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ z f256236d;

    public y(z zVar) {
        this.f256236d = zVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        z zVar = this.f256236d;
        zVar.f256237d.f256163m.onServiceDisconnected(new ComponentName(a3.f181960a, zVar.f256237d.f256160g));
        String className = zVar.f256237d.f256159f.getComponent().getClassName();
        a0 a0Var = zVar.f256237d;
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", className, a0Var.f256160g, a0Var.f256161h);
    }
}
