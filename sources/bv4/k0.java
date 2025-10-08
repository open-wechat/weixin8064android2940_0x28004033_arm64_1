package bv4;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public enum k0 {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final byte[] f18387d = new byte[0];

    /* renamed from: e, reason: collision with root package name */
    public final List f18388e = new ArrayList(2);

    /* renamed from: f, reason: collision with root package name */
    public int f18389f = 0;

    k0() {
    }

    public Looper h() {
        Handler handler;
        synchronized (this.f18387d) {
            if (((ArrayList) this.f18388e).size() < 2) {
                HandlerThread handlerThread = new HandlerThread("wc_lp_srvinit_" + ((ArrayList) this.f18388e).size(), -8);
                handlerThread.start();
                handler = new Handler(handlerThread.getLooper());
                ((ArrayList) this.f18388e).add(handler);
            } else {
                if (this.f18389f >= ((ArrayList) this.f18388e).size()) {
                    this.f18389f = 0;
                }
                List list = this.f18388e;
                int i16 = this.f18389f;
                this.f18389f = i16 + 1;
                handler = (Handler) ((ArrayList) list).get(i16);
            }
        }
        return handler.getLooper();
    }
}
