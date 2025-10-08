package gu4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class e0 extends q {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f256182f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f256183g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f256184h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Intent f256185i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Intent intent, String str, Context context, boolean z16, Intent intent2) {
        super(intent);
        this.f256182f = str;
        this.f256183g = context;
        this.f256184h = z16;
        this.f256185i = intent2;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str = this.f256182f;
        if (iBinder == null) {
            m2.j("MicroMsg.MMServiceHelper", "startProcessService() ProcessName = %s onServiceConnected() service == null", str);
            return;
        }
        f0.f256187a.put(str, j.c(iBinder));
        m2.j("MicroMsg.MMServiceHelper", "startProcessService() ProcessName = %s onServiceConnected()", str);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ConcurrentHashMap concurrentHashMap = f0.f256187a;
        String str = this.f256182f;
        concurrentHashMap.remove(str);
        this.f256183g.unbindService(this);
        if (this.f256184h) {
            f0.d(str, false, this.f256185i);
        }
        m2.j("MicroMsg.MMServiceHelper", "startProcessService() ProcessName = %s onServiceDisconnected()", str);
        j0.a(4L, 1L, false);
    }
}
