package kv1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f294234a;

    /* renamed from: b, reason: collision with root package name */
    public static int f294235b;

    /* renamed from: c, reason: collision with root package name */
    public static final Handler f294236c = new a(Looper.getMainLooper());

    public static /* synthetic */ int a(int i16) {
        int i17 = i16 & f294235b;
        f294235b = i17;
        return i17;
    }

    public static /* synthetic */ int b(int i16) {
        int i17 = i16 | f294235b;
        f294235b = i17;
        return i17;
    }

    public static void c(b bVar) {
        m2.j("MicroMsg.ExDeviceProcessBusyMonitor", "Operating %s", bVar);
        Handler handler = f294236c;
        handler.removeMessages(1);
        handler.sendMessage(Message.obtain(handler, 0, bVar));
    }
}
