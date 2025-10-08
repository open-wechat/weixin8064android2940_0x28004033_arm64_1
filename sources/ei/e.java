package ei;

import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a */
    public final Context f221366a;

    /* renamed from: b */
    public final Handler f221367b;

    public e(Context context) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f221366a = context;
        this.f221367b = handler;
    }

    public File a(boolean z16) throws IOException {
        File fileF;
        try {
            fileF = k.f221376e.f("", false);
        } catch (FileNotFoundException e16) {
            vi.j.d("Matrix.AndroidHeapDumper", e16, "", new Object[0]);
            fileF = null;
        }
        if (fileF == null) {
            vi.j.f("Matrix.AndroidHeapDumper", "hprof file is null.", new Object[0]);
            return null;
        }
        File parentFile = fileF.getParentFile();
        if (parentFile == null) {
            vi.j.f("Matrix.AndroidHeapDumper", "hprof file path: %s does not indicate a full path.", fileF.getAbsolutePath());
            return null;
        }
        if (!parentFile.canWrite()) {
            vi.j.f("Matrix.AndroidHeapDumper", "hprof file path: %s cannot be written.", fileF.getAbsolutePath());
            return null;
        }
        if (parentFile.getFreeSpace() < 1.610612736E9d) {
            vi.j.f("Matrix.AndroidHeapDumper", "hprof file path: %s free space not enough", parentFile.getAbsolutePath());
            return null;
        }
        if (!z16) {
            try {
                Debug.dumpHprofData(fileF.getAbsolutePath());
                return fileF;
            } catch (Exception e17) {
                vi.j.d("Matrix.AndroidHeapDumper", e17, "failed to dump heap into file: %s.", fileF.getAbsolutePath());
                return null;
            }
        }
        ii.a aVar = new ii.a();
        b bVar = new b(this, aVar);
        Handler handler = this.f221367b;
        handler.post(bVar);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        CountDownLatch countDownLatch = aVar.f270142b;
        try {
            if (!countDownLatch.await(5L, timeUnit)) {
                vi.j.f("Matrix.AndroidHeapDumper", "give up dumping heap, waiting for toast too long.", new Object[0]);
                return null;
            }
            try {
                Debug.dumpHprofData(fileF.getAbsolutePath());
                if (countDownLatch.getCount() > 0) {
                    throw new IllegalStateException("Call wait() and check its result");
                }
                handler.post(new c(this, (Toast) aVar.f270141a.get()));
                return fileF;
            } catch (Exception e18) {
                vi.j.d("Matrix.AndroidHeapDumper", e18, "failed to dump heap into file: %s.", fileF.getAbsolutePath());
                return null;
            }
        } catch (InterruptedException e19) {
            throw new RuntimeException("Did not expect thread to be interrupted", e19);
        }
    }
}
