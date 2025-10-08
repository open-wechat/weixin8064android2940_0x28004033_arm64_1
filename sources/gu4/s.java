package gu4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class s extends q {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256215f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f256216g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f256217h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f256218i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Intent f256219m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f256220n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Intent intent, String str, String str2, Intent intent2, boolean z16, Intent intent3, Context context) {
        super(intent);
        this.f256215f = str;
        this.f256216g = str2;
        this.f256217h = intent2;
        this.f256218i = z16;
        this.f256219m = intent3;
        this.f256220n = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Intent intent = this.f256217h;
        j0.a(18L, 1L, false);
        String str = this.f256215f;
        String str2 = this.f256216g;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s onServiceConnected() service == null", str, str2);
            return;
        }
        m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s onServiceConnected()", str, str2);
        try {
            l lVarC = j.c(iBinder);
            lVarC.stopService(intent);
            f0.f256187a.put(str2, lVarC);
        } catch (Exception e16) {
            if (this.f256218i) {
                f0.f(intent, str2, false, this.f256219m);
                j0.a(21L, 1L, false);
            }
            String message = e16.getMessage();
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.MMServiceHelper", "stopService ClassName = %s ProcessName = %s onServiceConnected() exception = %s stack[%s]", str, str2, message, new c4());
            j0.a(19L, 1L, false);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ConcurrentHashMap concurrentHashMap = f0.f256187a;
        String str = this.f256216g;
        concurrentHashMap.remove(str);
        this.f256220n.unbindService(this);
        m2.j("MicroMsg.MMServiceHelper", "stopService() ClassName = %s ProcessName = %s onServiceDisconnected()", this.f256215f, str);
        j0.a(20L, 1L, false);
    }
}
