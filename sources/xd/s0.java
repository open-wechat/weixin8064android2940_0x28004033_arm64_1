package xd;

import com.tencent.mm.websocket.libwcwss.WcwssNative;

/* loaded from: classes8.dex */
public class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f422571d;

    public s0(t0 t0Var) {
        this.f422571d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcwssNative wcwssNative = this.f422571d.f422575e.f422592h;
        if (wcwssNative != null) {
            wcwssNative.doOnRunningState();
        }
    }
}
