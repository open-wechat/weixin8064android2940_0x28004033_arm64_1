package l7;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;

/* loaded from: classes11.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Socket f296288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f296289e;

    public g(i iVar, Socket socket) {
        this.f296289e = iVar;
        this.f296288d = socket;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        Socket socket = this.f296288d;
        i iVar = this.f296289e;
        iVar.getClass();
        try {
            try {
                d dVarA = d.a(socket.getInputStream());
                dVarA.toString();
                iVar.b(s.a(dVarA.f296282a)).b(dVarA, socket);
            } catch (SocketException unused) {
            } catch (IOException e16) {
                e = e16;
                new r("Error processing request", e);
            } catch (r e17) {
                e = e17;
                new r("Error processing request", e);
            }
        } finally {
            iVar.d(socket);
            iVar.c();
        }
    }
}
