package g65;

import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f236433b = new b();

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f236434a;

    public b() {
        HandlerThread handlerThread = new HandlerThread("Vending-LogicThread");
        this.f236434a = handlerThread;
        handlerThread.start();
        new Handler(handlerThread.getLooper());
    }
}
