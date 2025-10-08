package oh;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import vi.j;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f319486d;

    public b(String str) {
        this.f319486d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Throwable th6;
        BufferedReader bufferedReader;
        try {
            String str = this.f319486d;
            File file = new File(str);
            if (!file.exists()) {
                j.b("MemGuard", "Dump file %s does not exist, dump failure ?", str);
                return;
            }
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            try {
                                bufferedReader.close();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        j.f("MemGuard", "[DumpedIssue] >> %s", line);
                    } catch (Throwable th7) {
                        th6 = th7;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                th6 = th8;
                bufferedReader = null;
            }
        } catch (Throwable th9) {
            j.d("MemGuard", th9, "Exception was thrown when onIssueDumpped was called.", new Object[0]);
        }
    }
}
