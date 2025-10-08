package gu4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class d0 extends q {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256174g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f256175h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f256176i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ServiceConnection f256177m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Intent f256178n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f256179o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Intent intent, String str, String str2, Intent intent2, boolean z16, ServiceConnection serviceConnection, Intent intent3, Context context) {
        super(intent);
        this.f256173f = str;
        this.f256174g = str2;
        this.f256175h = intent2;
        this.f256176i = z16;
        this.f256177m = serviceConnection;
        this.f256178n = intent3;
        this.f256179o = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        j0.a(48L, 1L, false);
        String str = this.f256173f;
        String str2 = this.f256174g;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s onServiceConnected() service == null", str, str2);
            return;
        }
        m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s onServiceConnected()", str, str2);
        try {
            l lVarC = j.c(iBinder);
            lVarC.fa(this.f256175h);
            f0.f256187a.put(str2, lVarC);
        } catch (Exception e16) {
            if (this.f256176i) {
                f0.g(this.f256177m, str2, false, this.f256178n);
                j0.a(51L, 1L, false);
            }
            j0.a(49L, 1L, false);
            String message = e16.getMessage();
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s onServiceConnected() exception = %s stack[%s]", str, str2, message, new c4());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        String str = this.f256173f;
        String str2 = this.f256174g;
        m2.j("MicroMsg.MMServiceHelper", "unbindService() ClassName = %s ProcessName = %s onServiceDisconnected()", str, str2);
        f0.f256187a.remove(str2);
        this.f256179o.unbindService(this);
        j0.a(50L, 1L, false);
    }
}
