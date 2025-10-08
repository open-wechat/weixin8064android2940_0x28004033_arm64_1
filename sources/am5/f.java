package am5;

import bm5.o;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* loaded from: classes14.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f4538d;

    public f(h hVar) {
        this.f4538d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f4538d;
        synchronized (hVar) {
            if (hVar.f4560r) {
                return;
            }
            m mVar = hVar.f4551i;
            int i16 = hVar.f4562t ? hVar.f4561s : -1;
            hVar.f4561s++;
            hVar.f4562t = true;
            if (i16 == -1) {
                try {
                    mVar.a(9, o.f17067g);
                    return;
                } catch (IOException e16) {
                    hVar.c(e16, null);
                    return;
                }
            }
            hVar.c(new SocketTimeoutException("sent ping but didn't receive pong within " + hVar.f4546d + "ms (after " + (i16 - 1) + " successful ping/pongs)"), null);
        }
    }
}
