package rw2;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f350361d;

    public w(b0 b0Var) {
        this.f350361d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        LocalSocket localSocketAccept;
        Looper.prepare();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "create ipc handler", null);
        q3 q3Var = new q3(Looper.myLooper());
        b0 b0Var = this.f350361d;
        b0Var.f350297g = q3Var;
        try {
            b0Var.f350298h = new LocalServerSocket(b0Var.f350311x);
            localSocketAccept = b0Var.f350298h.accept();
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "vira: got client", null);
        } catch (IOException e16) {
            m2.n("MicroMsg.GameLiveAppbrandAudioMgrService", e16, "io exception", new Object[0]);
        }
        if (b0Var.f350296f == null) {
            m2.s("MicroMsg.GameLiveAppbrandAudioMgrService", "handle is null!", null);
            return;
        }
        b0Var.aa(false, false);
        b0Var.f350295e = new ObjectOutputStream(localSocketAccept.getOutputStream());
        Looper.loop();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "ipcHandler thread quited", null);
    }
}
