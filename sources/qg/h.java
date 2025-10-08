package qg;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.CancellationException;

/* loaded from: classes11.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f336641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f336642e;

    public h(m mVar, CancellationSignal cancellationSignal) {
        this.f336642e = mVar;
        this.f336641d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        File file = new File(this.f336642e.f336656b);
        boolean zIsDirectory = file.isDirectory();
        s sVar = s.DiskUsage;
        if (!zIsDirectory) {
            this.f336642e.f336659e.a(sVar);
            return;
        }
        long[] jArr = new long[2];
        try {
            a0.e(file, this.f336641d, new g(this, jArr));
            this.f336642e.f336659e.a(sVar);
            a0.f(this.f336642e.f336660f.f336603a);
            vi.j.c("Matrix.WarmUpDelegate", "Compute disk usage, file count(%s), disk usage(%s)", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]));
            p pVar = m.f336654h;
            if (pVar != null) {
                ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.DiskUsage, Long.valueOf(jArr[0]), Long.valueOf(jArr[1]));
            }
        } catch (OperationCanceledException | CancellationException unused) {
            this.f336642e.f336659e.a(sVar);
            a0.f(this.f336642e.f336660f.f336603a);
            vi.j.c("Matrix.WarmUpDelegate", "Compute disk usage, file count(%s), disk usage(%s)", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]));
        } catch (Throwable th6) {
            this.f336642e.f336659e.a(sVar);
            a0.f(this.f336642e.f336660f.f336603a);
            vi.j.c("Matrix.WarmUpDelegate", "Compute disk usage, file count(%s), disk usage(%s)", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]));
            throw th6;
        }
    }
}
