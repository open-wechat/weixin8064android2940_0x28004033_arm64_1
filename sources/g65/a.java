package g65;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f236431b = new a();

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f236432a;

    public a() {
        HandlerThread handlerThread = new HandlerThread("Vending-HeavyWorkThread", 10);
        this.f236432a = handlerThread;
        handlerThread.start();
        new Handler(handlerThread.getLooper());
    }
}
