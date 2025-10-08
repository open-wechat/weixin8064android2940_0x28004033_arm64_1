package l7;

import android.os.Message;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.net.Socket;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class e extends q {

    /* renamed from: i, reason: collision with root package name */
    public final l f296285i;

    /* renamed from: j, reason: collision with root package name */
    public final m7.b f296286j;

    /* renamed from: k, reason: collision with root package name */
    public b f296287k;

    public e(l lVar, m7.b bVar) {
        super(lVar, bVar);
        this.f296286j = bVar;
        this.f296285i = lVar;
    }

    @Override // l7.q
    public void c(int i16) {
        b bVar = this.f296287k;
        if (bVar != null) {
            File file = this.f296286j.f302909b;
            String str = this.f296285i.f296306c.f296322a;
            j jVar = (j) bVar;
            Message messageObtainMessage = jVar.obtainMessage();
            messageObtainMessage.arg1 = i16;
            messageObtainMessage.obj = file;
            jVar.sendMessage(messageObtainMessage);
        }
    }

    public void f(d dVar, Socket socket) throws IOException, r {
        String str;
        int i16;
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        l lVar = this.f296285i;
        synchronized (lVar) {
            if (TextUtils.isEmpty(lVar.f296306c.f296324c)) {
                lVar.b();
            }
            str = lVar.f296306c.f296324c;
        }
        boolean z16 = !TextUtils.isEmpty(str);
        long jB = this.f296286j.e() ? this.f296286j.b() : this.f296285i.c();
        boolean z17 = jB >= 0;
        boolean z18 = dVar.f296284c;
        long j16 = z18 ? jB - dVar.f296283b : jB;
        boolean z19 = z17 && z18;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(dVar.f296284c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb6.append("Accept-Ranges: bytes\n");
        sb6.append(z17 ? String.format(Locale.US, "Content-Length: %d\n", Long.valueOf(j16)) : "");
        sb6.append(z19 ? String.format(Locale.US, "Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.f296283b), Long.valueOf(jB - 1), Long.valueOf(jB)) : "");
        sb6.append(z16 ? String.format(Locale.US, "Content-Type: %s\n", str) : "");
        sb6.append("\n");
        bufferedOutputStream.write(sb6.toString().getBytes(rv.f32703b));
        long j17 = dVar.f296283b;
        long jC = this.f296285i.c();
        if ((((jC > 0L ? 1 : (jC == 0L ? 0 : -1)) > 0) && dVar.f296284c && ((float) dVar.f296283b) > ((float) this.f296286j.b()) + (((float) jC) * 0.2f)) ? false : true) {
            byte[] bArr = new byte[8192];
            while (true) {
                if (!(j17 >= 0)) {
                    throw new IllegalArgumentException("Data offset must be positive!");
                }
                while (!((m7.b) this.f296315b).e() && ((m7.b) this.f296315b).b() < 8192 + j17 && !this.f296320g) {
                    synchronized (this) {
                        boolean z26 = (this.f296319f == null || this.f296319f.getState() == Thread.State.TERMINATED) ? false : true;
                        if (!this.f296320g && !((m7.b) this.f296315b).e() && !z26) {
                            this.f296319f = new Thread(new p(this, null), "Source reader for " + this.f296314a);
                            this.f296319f.start();
                        }
                    }
                    synchronized (this.f296316c) {
                        try {
                            this.f296316c.wait(1000L);
                        } catch (InterruptedException e16) {
                            throw new r("Waiting source data is interrupted!", e16);
                        }
                    }
                    AtomicInteger atomicInteger = this.f296318e;
                    int i17 = atomicInteger.get();
                    if (i17 >= 1) {
                        atomicInteger.set(0);
                        throw new r("Error reading source " + i17 + " times");
                    }
                }
                m7.b bVar = (m7.b) this.f296315b;
                synchronized (bVar) {
                    try {
                        bVar.f302910c.seek(j17);
                        i16 = bVar.f302910c.read(bArr, 0, 8192);
                    } catch (IOException e17) {
                        throw new r(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", 8192, Long.valueOf(j17), Long.valueOf(bVar.b()), 8192), e17);
                    }
                }
                if (((m7.b) this.f296315b).e() && this.f296321h != 100) {
                    this.f296321h = 100;
                    c(100);
                }
                if (i16 == -1) {
                    bufferedOutputStream.flush();
                    return;
                } else {
                    bufferedOutputStream.write(bArr, 0, i16);
                    j17 += i16;
                }
            }
        } else {
            l lVar2 = new l(this.f296285i);
            try {
                lVar2.d((int) j17);
                byte[] bArr2 = new byte[8192];
                while (true) {
                    int iF = lVar2.f(bArr2);
                    if (iF == -1) {
                        bufferedOutputStream.flush();
                        return;
                    }
                    bufferedOutputStream.write(bArr2, 0, iF);
                }
            } finally {
                lVar2.a();
            }
        }
    }
}
