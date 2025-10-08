package rg0;

import android.text.format.DateFormat;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Date;

/* loaded from: classes6.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final File f345482a;

    /* renamed from: b, reason: collision with root package name */
    public static final File f345483b;

    static {
        File file = new File(a3.f181960a.getCacheDir(), "file-disappeared-logs");
        f345482a = file;
        File file2 = new File(file, DateFormat.format("yyyy-MM-dd", new Date()).toString());
        f345483b = file2;
        m2.s("MicroMsg.FileDisappearedObserver", "FileDisappearedLogging %s", file2.getAbsoluteFile());
        try {
            if (file.isDirectory() && file.listFiles().length > 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (File file3 : file.listFiles()) {
                    if (file3.isFile()) {
                        if (jCurrentTimeMillis >= file3.lastModified()) {
                            if (jCurrentTimeMillis - file3.lastModified() >= 259200000) {
                                file3.delete();
                            }
                        } else if (jCurrentTimeMillis < file3.lastModified() && file3.lastModified() - jCurrentTimeMillis >= 259200000) {
                            file3.delete();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.FileDisappearedObserver", th6, "", new Object[0]);
        }
    }

    public static void a() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th6;
        FileInputStream fileInputStream;
        try {
            File file = f345482a;
            if (file.isDirectory()) {
                long jLastModified = 0;
                File file2 = null;
                for (File file3 : file.listFiles()) {
                    if (file3.isFile() && file3.lastModified() > jLastModified) {
                        jLastModified = file3.lastModified();
                        file2 = file3;
                    }
                }
                if (file2 == null) {
                    return;
                }
                m2.s("MicroMsg.FileDisappearedObserver", "Print content of file %s", file2.getAbsolutePath());
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        m2.s("MicroMsg.FileDisappearedObserver", line, null);
                                    }
                                } catch (Throwable th7) {
                                    th6 = th7;
                                    try {
                                        m2.n("MicroMsg.FileDisappearedObserver", th6, th6.getMessage(), new Object[0]);
                                        x8.v1(fileInputStream);
                                        x8.v1(inputStreamReader);
                                        x8.v1(bufferedReader);
                                    } catch (Throwable th8) {
                                        x8.v1(fileInputStream);
                                        x8.v1(inputStreamReader);
                                        x8.v1(bufferedReader);
                                        throw th8;
                                    }
                                }
                            }
                            x8.v1(fileInputStream);
                            x8.v1(inputStreamReader);
                        } catch (Throwable th9) {
                            bufferedReader = null;
                            th6 = th9;
                        }
                    } catch (Throwable th10) {
                        bufferedReader = null;
                        th6 = th10;
                        inputStreamReader = null;
                    }
                } catch (Throwable th11) {
                    inputStreamReader = null;
                    bufferedReader = null;
                    th6 = th11;
                    fileInputStream = null;
                }
                x8.v1(bufferedReader);
            }
        } catch (Throwable th12) {
            m2.n("MicroMsg.FileDisappearedObserver", th12, "", new Object[0]);
        }
    }
}
