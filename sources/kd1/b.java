package kd1;

import com.tencent.mm.sdk.platformtools.m2;
import de5.h;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;

/* loaded from: classes8.dex */
public class b implements h {

    /* renamed from: d */
    public volatile boolean f288423d = false;

    /* renamed from: e */
    public final /* synthetic */ c f288424e;

    public b(c cVar, a aVar) {
        this.f288424e = cVar;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "WebsocketWriteThread";
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        while (!this.f288423d && !Thread.interrupted()) {
            try {
                try {
                    try {
                        try {
                            if (!this.f288424e.f288426f.f279333d.isEmpty()) {
                                ByteBuffer byteBuffer = (ByteBuffer) ((LinkedBlockingQueue) this.f288424e.f288426f.f279333d).poll(1000L, TimeUnit.MILLISECONDS);
                                if (byteBuffer != null) {
                                    this.f288424e.f288429i.write(byteBuffer.array(), 0, byteBuffer.limit());
                                    this.f288424e.f288429i.flush();
                                }
                            }
                        } catch (IOException e16) {
                            c cVar = this.f288424e;
                            cVar.getClass();
                            if (e16 instanceof SSLException) {
                                cVar.l(e16);
                            }
                            cVar.f288426f.e();
                            m2.n("MicroMsg.AppBrandNetWork.WebSocketClient", e16, "[WebsocketWriteThread] run IOException", new Object[0]);
                            m2.s("MicroMsg.AppBrandNetWork.WebSocketClient", "[WebsocketWriteThread] closeSocket", null);
                        }
                    } catch (InterruptedException unused) {
                        Iterator it = ((LinkedBlockingQueue) this.f288424e.f288426f.f279333d).iterator();
                        while (it.hasNext()) {
                            ByteBuffer byteBuffer2 = (ByteBuffer) it.next();
                            this.f288424e.f288429i.write(byteBuffer2.array(), 0, byteBuffer2.limit());
                            this.f288424e.f288429i.flush();
                        }
                    }
                } catch (Exception e17) {
                    c cVar2 = this.f288424e;
                    cVar2.getClass();
                    if (e17 instanceof SSLException) {
                        cVar2.l(e17);
                    }
                    cVar2.f288426f.e();
                    m2.n("MicroMsg.AppBrandNetWork.WebSocketClient", e17, "[WebsocketWriteThread] run Exception", new Object[0]);
                    m2.s("MicroMsg.AppBrandNetWork.WebSocketClient", "[WebsocketWriteThread] closeSocket", null);
                }
            } catch (Throwable th6) {
                m2.s("MicroMsg.AppBrandNetWork.WebSocketClient", "[WebsocketWriteThread] closeSocket", null);
                try {
                    this.f288424e.f288429i.close();
                } catch (IOException unused2) {
                }
                c.h(this.f288424e);
                throw th6;
            }
        }
        m2.s("MicroMsg.AppBrandNetWork.WebSocketClient", "[WebsocketWriteThread] closeSocket", null);
        try {
            this.f288424e.f288429i.close();
        } catch (IOException unused3) {
        }
        c.h(this.f288424e);
    }
}
