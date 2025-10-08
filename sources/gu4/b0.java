package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b0 implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ c0 f256167d;

    public b0(c0 c0Var) {
        this.f256167d = c0Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        c0 c0Var = this.f256167d;
        c0Var.f256172g.onServiceDisconnected(new ComponentName(a3.f181960a, c0Var.f256170e));
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", c0Var.f256169d.getComponent().getClassName(), c0Var.f256170e, c0Var.f256171f);
    }
}
