package gu4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class r extends q {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256209f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256210g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f256211h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f256212i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f256213m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f256214n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Intent intent, String str, String str2, Intent intent2, boolean z16, Intent intent3, Context context) {
        super(intent);
        this.f256209f = str;
        this.f256210g = str2;
        this.f256211h = intent2;
        this.f256212i = z16;
        this.f256213m = intent3;
        this.f256214n = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        j0.a(2L, 1L, false);
        String str = this.f256209f;
        String str2 = this.f256210g;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s onServiceConnected() service == null", str, str2);
            return;
        }
        m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s onServiceConnected()", str, str2);
        Vector vector = f0.f256188b;
        Intent intent = this.f256211h;
        if (vector.contains(intent)) {
            try {
                try {
                    l lVarC = j.c(iBinder);
                    lVarC.startService(intent);
                    f0.f256187a.put(str2, lVarC);
                    vector.remove(intent);
                } catch (Exception e16) {
                    if (this.f256212i) {
                        j0.a(5L, 1L, false);
                        f0.e(intent, str2, false, this.f256213m);
                    }
                    j0.a(3L, 1L, false);
                    boolean z16 = x8.f182599a;
                    m2.j("MicroMsg.MMServiceHelper", "startService ClassName = %s ProcessName = %s  exception = %s stack[%s]", str, str2, e16.getMessage(), new c4());
                    f0.f256188b.remove(intent);
                }
            } catch (Throwable th6) {
                f0.f256188b.remove(intent);
                throw th6;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ConcurrentHashMap concurrentHashMap = f0.f256187a;
        String str = this.f256210g;
        concurrentHashMap.remove(str);
        this.f256214n.unbindService(this);
        m2.j("MicroMsg.MMServiceHelper", "startService() ClassName = %s ProcessName = %s onServiceDisconnected()", this.f256209f, str);
        j0.a(4L, 1L, false);
    }
}
