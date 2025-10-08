package qg;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f336626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f336627e;

    public e(m mVar, CancellationSignal cancellationSignal) {
        this.f336627e = mVar;
        this.f336626d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        boolean z16;
        c0 c0Var = this.f336627e.f336660f;
        c0Var.getClass();
        File file = new File(a0.b(c0Var));
        vi.j.c("Matrix.WarmUpDelegate", "Going to clean up saving path(%s)..", file.getAbsoluteFile());
        boolean zIsDirectory = file.isDirectory();
        s sVar = s.CleanUp;
        if (!zIsDirectory) {
            this.f336627e.f336659e.a(sVar);
            return;
        }
        try {
            a0.e(file, this.f336626d, new d(this, new HashMap()));
        } catch (OperationCanceledException unused) {
            z16 = true;
        } catch (Throwable th6) {
            vi.j.d("Matrix.WarmUpDelegate", th6, "", new Object[0]);
        }
        z16 = false;
        if (z16) {
            vi.j.c("Matrix.WarmUpDelegate", "Clean up saving path(%s) cancelled.", file.getAbsoluteFile());
            return;
        }
        File fileA = a0.a(this.f336627e.f336660f.f336603a);
        try {
            fileA.createNewFile();
            fileA.setLastModified(System.currentTimeMillis());
        } catch (IOException e16) {
            vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
        }
        this.f336627e.f336659e.a(sVar);
        vi.j.c("Matrix.WarmUpDelegate", "Clean up saving path(%s) done.", file.getAbsoluteFile());
        p pVar = m.f336654h;
        if (pVar != null) {
            ((com.tencent.mm.plugin.performance.diagnostic.c) pVar).a(o.CleanedUp, new Object[0]);
        }
    }
}
