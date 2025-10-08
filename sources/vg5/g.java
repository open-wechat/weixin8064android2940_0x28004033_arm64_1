package vg5;

import android.os.Handler;
import android.os.HandlerThread;
import com.tme.karaoke.lib_singscore.PitchNativeBridge;
import com.tme.karaoke.lib_singscore.ScorerNativeBridge;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final l f381544a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f381545b;

    /* renamed from: c, reason: collision with root package name */
    public final PitchNativeBridge f381546c = new PitchNativeBridge();

    /* renamed from: d, reason: collision with root package name */
    public final String f381547d = "pitch_Module";

    /* renamed from: e, reason: collision with root package name */
    public Handler f381548e;

    /* renamed from: f, reason: collision with root package name */
    public HandlerThread f381549f;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f381550g;

    public g(l lVar, HandlerThread handlerThread) {
        this.f381544a = lVar;
        this.f381545b = handlerThread;
    }

    public int a() {
        ScorerNativeBridge.Companion.getClass();
        if (!ScorerNativeBridge.loadRet) {
            return -1000;
        }
        Handler handler = this.f381548e;
        if (handler == null) {
            return 0;
        }
        if (handler == null) {
            o.o("pitchHandler");
            throw null;
        }
        handler.removeCallbacksAndMessages(null);
        Handler handler2 = this.f381548e;
        if (handler2 != null) {
            handler2.post(new Runnable() { // from class: vg5.g$$c
                @Override // java.lang.Runnable
                public final void run() {
                    g this$0 = this.f381560d;
                    o.g(this$0, "this$0");
                    this$0.f381546c.unInit();
                    HandlerThread handlerThread = this$0.f381549f;
                    if (handlerThread != null) {
                        handlerThread.quit();
                    }
                }
            });
            return 0;
        }
        o.o("pitchHandler");
        throw null;
    }
}
