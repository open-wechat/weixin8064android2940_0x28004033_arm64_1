package es1;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f223613d;

    public j(k kVar) {
        this.f223613d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        m2.j("MicroMsg.DevTools.DevToolsService", "start", null);
        while (true) {
            k kVar = this.f223613d;
            if (!kVar.f223618e) {
                kVar.release();
                m2.j("MicroMsg.DevTools.DevToolsService", "end", null);
                return;
            }
            try {
                LocalSocket localSocketAccept = ((LocalServerSocket) ((oh5.n) kVar.f223617d).getValue()).accept();
                fs1.c cVar = new fs1.c(new BufferedInputStream(localSocketAccept.getInputStream(), 1024));
                k kVar2 = this.f223613d;
                fs1.d dVar = new fs1.d(new BufferedOutputStream(localSocketAccept.getOutputStream()));
                OutputStream outputStream = localSocketAccept.getOutputStream();
                kotlin.jvm.internal.o.f(outputStream, "getOutputStream(...)");
                d dVar2 = k.f223614i;
                fs1.h hVar = new fs1.h();
                d.b(dVar2, hVar, cVar);
                k.aa(kVar2, localSocketAccept, dVar, outputStream, hVar, new fs1.i());
            } catch (IOException unused) {
                m2.e("MicroMsg.DevTools.DevToolsService", "Could not start server", null);
                kVar.f223618e = false;
            }
        }
    }
}
