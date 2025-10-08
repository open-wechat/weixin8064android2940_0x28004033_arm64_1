package ji;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Build;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class b0 extends c {

    /* renamed from: e, reason: collision with root package name */
    public final BroadcastReceiver f280105e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f280106f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f280107g;

    public b0(com.tencent.matrix.resource.watcher.f fVar) {
        super(fVar);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        a0 a0Var = new a0(this);
        this.f280105e = a0Var;
        try {
            if (Build.VERSION.SDK_INT < 33 || fVar.f436675d.getApplicationInfo().targetSdkVersion < 34) {
                fVar.f34393e.f423596e.registerReceiver(a0Var, intentFilter);
            } else {
                fVar.f34393e.f423596e.registerReceiver(a0Var, intentFilter, 4);
            }
        } catch (Throwable th6) {
            vi.j.d("Matrix.LeakProcessor.SilenceAnalyse", th6, "", new Object[0]);
        }
    }

    @Override // ji.c
    public boolean b(DestroyedActivityInfo destroyedActivityInfo) throws JSONException, InterruptedException, IOException {
        c(0, di.b.NO_DUMP, destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey, "no dump", "0");
        String str = destroyedActivityInfo.mActivityName;
        String str2 = destroyedActivityInfo.mKey;
        vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", "[onLeak] activity=%s isScreenOff=%s isProcessing=%s", str, Boolean.valueOf(this.f280106f), Boolean.valueOf(this.f280107g));
        com.tencent.matrix.resource.watcher.f fVar = this.f280109a;
        if (fVar.a(str)) {
            vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", "this activity has been dumped! %s", str);
        } else {
            if (this.f280107g || !this.f280106f) {
                return false;
            }
            this.f280107g = true;
            fVar.d();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f280110b == null) {
                this.f280110b = new ei.e(fVar.f436675d);
            }
            File fileA = this.f280110b.a(false);
            di.b bVar = di.b.SILENCE_ANALYSE;
            if (fileA == null || fileA.length() <= 0) {
                c(2, bVar, str, str2, "file is null", "0");
                vi.j.b("Matrix.LeakProcessor.SilenceAnalyse", "file is null!", new Object[0]);
            } else {
                vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", String.format("dump cost=%sms refString=%s path=%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str2, fileA.getAbsolutePath()), new Object[0]);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                try {
                    try {
                        ai.a aVarA = a(fileA, str2);
                        vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", String.format("analyze cost=%sms refString=%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), str2), new Object[0]);
                        String string = aVarA.toString();
                        if (aVarA.f3576d) {
                            c(0, bVar, str, str2, string, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", string, new Object[0]);
                        } else {
                            vi.j.c("Matrix.LeakProcessor.SilenceAnalyse", "leak not found", new Object[0]);
                        }
                    } catch (OutOfMemoryError e16) {
                        c(3, bVar, str, str2, "OutOfMemoryError", "0");
                        vi.j.d("Matrix.LeakProcessor.SilenceAnalyse", e16.getCause(), "", new Object[0]);
                    }
                    fileA.delete();
                } catch (Throwable th6) {
                    fileA.delete();
                    throw th6;
                }
            }
            fVar.b(str, false);
            this.f280107g = false;
        }
        return true;
    }
}
