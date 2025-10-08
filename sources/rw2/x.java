package rw2;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.ObjectOutputStream;

/* loaded from: classes8.dex */
public class x implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ y f350362d;

    public x(y yVar) {
        this.f350362d = yVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws IOException {
        b0 b0Var;
        LocalSocket localSocketAccept;
        y yVar = this.f350362d;
        try {
            b0 b0Var2 = yVar.f350364e;
            b0Var = yVar.f350364e;
            b0Var2.f350295e.close();
            b0Var.f350298h.close();
            b0Var.f350298h = new LocalServerSocket(b0Var.f350311x);
            localSocketAccept = b0Var.f350298h.accept();
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "vira: retry got client", null);
        } catch (IOException e16) {
            m2.n("MicroMsg.GameLiveAppbrandAudioMgrService", e16, "io exception again", new Object[0]);
        }
        if (b0Var.f350296f == null) {
            m2.s("MicroMsg.GameLiveAppbrandAudioMgrService", "handle is null!", null);
        } else {
            b0Var.f350295e = new ObjectOutputStream(localSocketAccept.getOutputStream());
            yVar.f350364e.ga();
        }
    }
}
