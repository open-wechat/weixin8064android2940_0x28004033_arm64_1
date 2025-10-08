package rw2;

import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* loaded from: classes8.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f350363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f350364e;

    public y(b0 b0Var, m0 m0Var) {
        this.f350364e = b0Var;
        this.f350363d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        b0 b0Var = this.f350364e;
        ObjectOutputStream objectOutputStream = b0Var.f350295e;
        if (objectOutputStream == null) {
            return;
        }
        try {
            objectOutputStream.writeUnshared(this.f350363d);
            b0Var.f350295e.reset();
        } catch (IOException e16) {
            m2.n("MicroMsg.GameLiveAppbrandAudioMgrService", e16, "io exception, try reconnect", new Object[0]);
            b0Var.fa();
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276155w, null, 0, null, 14, null), j20.q.class, new x(this));
        }
    }
}
