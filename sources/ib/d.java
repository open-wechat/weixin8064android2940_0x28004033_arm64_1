package ib;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.midas.comm.APLog;
import java.util.HashMap;

/* loaded from: classes14.dex */
public class d extends Handler {

    /* renamed from: b */
    public static d f269051b;

    /* renamed from: c */
    public static final byte[] f269052c = new byte[0];

    /* renamed from: a */
    public final HashMap f269053a = new HashMap();

    public static d a() {
        synchronized (f269052c) {
            if (f269051b == null) {
                try {
                    if (Thread.currentThread() != Looper.getMainLooper().getThread() && Looper.myLooper() == null) {
                        Looper.prepare();
                    }
                } catch (Exception e16) {
                    APLog.i("APHttpHandle", e16.toString());
                }
                f269051b = new d();
            }
        }
        return f269051b;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            int i16 = message.what;
            a aVar = (a) message.obj;
            String str = aVar.f269034a;
            HashMap map = this.f269053a;
            j jVar = (j) map.get(str);
            if (jVar != null) {
                map.remove(str);
                if (i16 == 3) {
                    jVar.onFinish(aVar);
                } else if (i16 == 4) {
                    jVar.onError(aVar);
                } else if (i16 == 5) {
                    jVar.onStop(aVar);
                }
            }
        } catch (Exception unused) {
        }
    }
}
