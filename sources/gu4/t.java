package gu4;

import android.content.ComponentName;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class t implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ u f256221d;

    public t(u uVar) {
        this.f256221d = uVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        u uVar = this.f256221d;
        uVar.f256222d.f256227h.onServiceDisconnected(new ComponentName(a3.f181960a, uVar.f256222d.f256224e));
        String className = uVar.f256222d.f256223d.getComponent().getClassName();
        v vVar = uVar.f256222d;
        m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() ProcessServiceClassName = %s ClassName = %s ProcessName = %s IMMServiceStub_AIDL.bindService: onServiceConnected()", className, vVar.f256224e, vVar.f256225f);
    }
}
