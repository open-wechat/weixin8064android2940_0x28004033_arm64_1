package rw2;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f350360d;

    public v(b0 b0Var) {
        this.f350360d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "create handler", null);
        this.f350360d.f350296f = new q3(Looper.myLooper());
        Looper.loop();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "handler thread quited", null);
    }
}
