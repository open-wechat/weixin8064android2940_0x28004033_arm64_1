package ji;

import com.tencent.matrix.resource.processor.NativeForkAnalyzeProcessor$screenStateReceiver$2$1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes11.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NativeForkAnalyzeProcessor$screenStateReceiver$2$1 f280117d;

    public i(NativeForkAnalyzeProcessor$screenStateReceiver$2$1 nativeForkAnalyzeProcessor$screenStateReceiver$2$1) {
        this.f280117d = nativeForkAnalyzeProcessor$screenStateReceiver$2$1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] fileArr;
        z zVar = (z) ((oh5.n) this.f280117d.f34377a.f280118d.f280120e).getValue();
        if (zVar != null) {
            h hVar = new h(this);
            synchronized (zVar.f280135a) {
                File file = new File(zVar.f280136b, "hprof");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                fileArr = fileArrListFiles;
            }
            int length = fileArr.length;
            for (int i16 = 0; i16 < length; i16++) {
                File hprofFile = fileArr[i16];
                File file2 = new File(zVar.f280136b, "key");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                kotlin.jvm.internal.o.f(hprofFile, "hprofFile");
                File file3 = new File(file2, hprofFile.getName());
                try {
                    if (file3.isFile()) {
                        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file3), wk5.c.f393260a);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String activity = bufferedReader.readLine();
                            String key = bufferedReader.readLine();
                            String failure = bufferedReader.readLine();
                            ai5.b.a(bufferedReader, null);
                            kotlin.jvm.internal.o.f(activity, "activity");
                            kotlin.jvm.internal.o.f(key, "key");
                            kotlin.jvm.internal.o.f(failure, "failure");
                            hVar.v(hprofFile, file3, activity, key, failure);
                        } catch (Throwable th6) {
                            try {
                                throw th6;
                            } catch (Throwable th7) {
                                ai5.b.a(bufferedReader, th6);
                                throw th7;
                            }
                        }
                    } else {
                        continue;
                    }
                } finally {
                    try {
                    } catch (Throwable th8) {
                    }
                }
                l.a(hprofFile);
                l.a(file3);
            }
        }
    }
}
