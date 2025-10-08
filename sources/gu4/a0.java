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
public class a0 extends q {

    /* renamed from: f */
    public final /* synthetic */ Intent f256159f;

    /* renamed from: g */
    public final /* synthetic */ String f256160g;

    /* renamed from: h */
    public final /* synthetic */ String f256161h;

    /* renamed from: i */
    public final /* synthetic */ Intent f256162i;

    /* renamed from: m */
    public final /* synthetic */ ServiceConnection f256163m;

    /* renamed from: n */
    public final /* synthetic */ boolean f256164n;

    /* renamed from: o */
    public final /* synthetic */ int f256165o;

    /* renamed from: p */
    public final /* synthetic */ Context f256166p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Intent intent, Intent intent2, String str, String str2, Intent intent3, ServiceConnection serviceConnection, boolean z16, int i16, Context context) {
        super(intent);
        this.f256159f = intent2;
        this.f256160g = str;
        this.f256161h = str2;
        this.f256162i = intent3;
        this.f256163m = serviceConnection;
        this.f256164n = z16;
        this.f256165o = i16;
        this.f256166p = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intent intent = this.f256159f;
        String className = intent.getComponent().getClassName();
        String str = this.f256160g;
        String str2 = this.f256161h;
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected()", className, str, str2);
        j0.a(33L, 1L, false);
        Vector vector = f0.f256189c;
        Intent intent2 = this.f256162i;
        if (vector.contains(intent2)) {
            if (iBinder == null) {
                m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected() service == null", intent.getComponent().getClassName(), str, str2);
                return;
            }
            try {
                try {
                    l lVarC = j.c(iBinder);
                    lVarC.qc(intent2, new z(this));
                    f0.f256187a.put(str2, lVarC);
                } catch (Exception e16) {
                    if (this.f256164n) {
                        f0.a(this.f256162i, this.f256163m, this.f256165o, this.f256161h, false, this.f256159f);
                        j0.a(36L, 1L, false);
                    }
                    boolean z16 = x8.f182599a;
                    m2.j("MicroMsg.MMServiceHelper", "bindService()  ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceConnected() exception = %s stack[%s]", intent.getComponent().getClassName(), str, str2, e16.getMessage(), new c4());
                    j0.a(34L, 1L, false);
                    vector = f0.f256189c;
                }
                vector.remove(intent2);
            } catch (Throwable th6) {
                f0.f256189c.remove(intent2);
                throw th6;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ConcurrentHashMap concurrentHashMap = f0.f256187a;
        String str = this.f256161h;
        concurrentHashMap.remove(str);
        this.f256166p.unbindService(this);
        m2.j("MicroMsg.MMServiceHelper", "bindService() ProcessServiceClassName = %s ClassName = %s ProcessName = %s onServiceDisconnected()", this.f256159f.getComponent().getClassName(), this.f256160g, str);
        j0.a(35L, 1L, false);
    }
}
