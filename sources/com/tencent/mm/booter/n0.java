package com.tencent.mm.booter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mars.comm.WakerLock;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class n0 extends gu4.q {

    /* renamed from: f */
    public final /* synthetic */ String f60539f;

    /* renamed from: g */
    public final /* synthetic */ String f60540g;

    /* renamed from: h */
    public final /* synthetic */ o0 f60541h;

    /* renamed from: i */
    public final /* synthetic */ Context f60542i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Intent intent, String str, String str2, o0 o0Var, Context context) {
        super(intent);
        this.f60539f = str;
        this.f60540g = str2;
        this.f60541h = o0Var;
        this.f60542i = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        WakerLock wakerLockA;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(service, "service");
        StringBuilder sb6 = new StringBuilder("onProcessServiceConnected: class=");
        sb6.append(this.f60539f);
        sb6.append(", process=");
        String str = this.f60540g;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", sb6.toString(), null);
        gu4.j0.a(2L, 1L, false);
        try {
            try {
                gu4.l lVarC = gu4.j.c(service);
                ConcurrentHashMap concurrentHashMap = gu4.f0.f256187a;
                kotlin.jvm.internal.o.f(concurrentHashMap, "getBinderHashMap(...)");
                concurrentHashMap.put(str, lVarC);
                this.f60541h.a(this.f60542i, str);
                wakerLockA = k0.a(o0.f60626a);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "getProcessServiceAidl err: " + e16.getMessage(), null);
                gu4.j0.a(3L, 1L, false);
                wakerLockA = k0.a(o0.f60626a);
                if (wakerLockA != null) {
                }
            }
            if (wakerLockA != null) {
                wakerLockA.unLock();
            }
        } catch (Throwable th6) {
            WakerLock wakerLockA2 = k0.a(o0.f60626a);
            if (wakerLockA2 != null) {
                wakerLockA2.unLock();
            }
            throw th6;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.o.g(name, "name");
        ConcurrentHashMap concurrentHashMap = gu4.f0.f256187a;
        String str = this.f60540g;
        concurrentHashMap.remove(str);
        this.f60542i.getApplicationContext().unbindService(this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", "startService() ClassName = %s ProcessName = %s onServiceDisconnected()", this.f60539f, str);
        gu4.j0.a(4L, 1L, false);
    }
}
