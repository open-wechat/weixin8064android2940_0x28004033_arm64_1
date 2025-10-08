package bm5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* loaded from: classes14.dex */
public final class g0 extends g {

    /* renamed from: l, reason: collision with root package name */
    public final Socket f17052l;

    public g0(Socket socket) {
        kotlin.jvm.internal.o.g(socket, "socket");
        this.f17052l = socket;
    }

    @Override // bm5.g
    public IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // bm5.g
    public void l() throws IOException {
        Socket socket = this.f17052l;
        try {
            socket.close();
        } catch (AssertionError e16) {
            if (!v.c(e16)) {
                throw e16;
            }
            w.f17086a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e16);
        } catch (Exception e17) {
            w.f17086a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e17);
        }
    }
}
