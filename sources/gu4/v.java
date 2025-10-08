package gu4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class v implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ Intent f256223d;

    /* renamed from: e */
    public final /* synthetic */ String f256224e;

    /* renamed from: f */
    public final /* synthetic */ String f256225f;

    /* renamed from: g */
    public final /* synthetic */ Intent f256226g;

    /* renamed from: h */
    public final /* synthetic */ ServiceConnection f256227h;

    /* renamed from: i */
    public final /* synthetic */ boolean f256228i;

    /* renamed from: m */
    public final /* synthetic */ int f256229m;

    /* renamed from: n */
    public final /* synthetic */ Context f256230n;

    public v(Intent intent, String str, String str2, Intent intent2, ServiceConnection serviceConnection, boolean z16, int i16, Context context) {
        this.f256223d = intent;
        this.f256224e = str;
        this.f256225f = str2;
        this.f256226g = intent2;
        this.f256227h = serviceConnection;
        this.f256228i = z16;
        this.f256229m = i16;
        this.f256230n = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intent intent = this.f256223d;
        String className = intent.getComponent().getClassName();
        String str = this.f256224e;
        String str2 = this.f256225f;
        m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected()", className, str, str2);
        j0.a(33L, 1L, false);
        Vector vector = f0.f256189c;
        Intent intent2 = this.f256226g;
        if (!vector.contains(intent2)) {
            f0.f256193g = false;
            return;
        }
        if (iBinder == null) {
            f0.f256193g = false;
            m2.j("MicroMsg.MMServiceHelper", "bindServiceNotAutoCreate() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected() service == null", intent.getComponent().getClassName(), str, str2);
            return;
        }
        try {
            try {
                l lVarC = j.c(iBinder);
                lVarC.qc(intent2, new u(this));
                f0.f256187a.put(str2, lVarC);
            } catch (Exception e16) {
                f0.f256193g = false;
                if (this.f256228i) {
                    f0.a(this.f256226g, this.f256227h, this.f256229m, this.f256225f, false, this.f256223d);
                    j0.a(36L, 1L, false);
                }
                boolean z16 = x8.f182599a;
                m2.n("MicroMsg.MMServiceHelper", e16, "bindServiceNotAutoCreate()  ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected() exception = %s stack[%s]", intent.getComponent().getClassName(), str, str2, e16.getMessage(), new c4());
                j0.a(34L, 1L, false);
                vector = f0.f256189c;
            }
            vector.remove(intent2);
        } catch (Throwable th6) {
            f0.f256189c.remove(intent2);
            throw th6;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ConcurrentHashMap concurrentHashMap = f0.f256187a;
        String str = this.f256225f;
        concurrentHashMap.remove(str);
        this.f256230n.unbindService(this);
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceDisconnected()", this.f256223d.getComponent().getClassName(), this.f256224e, str);
        j0.a(35L, 1L, false);
    }
}
