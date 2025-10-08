package ba4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* loaded from: classes11.dex */
public class n implements de5.h {

    /* renamed from: d */
    public final List f13952d;

    /* renamed from: e */
    public final String[] f13953e;

    public n(String[] strArr, List list) {
        this.f13953e = strArr;
        this.f13952d = list;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MMTraceRouteCMDExecutor_watcher";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.ProcessBuilder] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // java.lang.Runnable
    public void run() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Process process;
        StringBuilder sb6 = new StringBuilder();
        ?? processBuilder = new ProcessBuilder(this.f13953e);
        processBuilder.redirectErrorStream(true);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Process process2 = null;
        try {
            try {
                processBuilder = processBuilder.start();
            } catch (IOException e16) {
                e = e16;
                processBuilder = 0;
                bufferedReader2 = null;
            } catch (InterruptedException e17) {
                e = e17;
                processBuilder = 0;
                bufferedReader2 = null;
            } catch (Exception e18) {
                e = e18;
                processBuilder = 0;
                bufferedReader2 = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = null;
                o.a(process2, bufferedReader);
                throw th;
            }
            try {
                x8.v1(processBuilder.getOutputStream());
                jCurrentTimeMillis2 = System.currentTimeMillis();
                bufferedReader2 = new BufferedReader(new InputStreamReader(processBuilder.getInputStream()), 8096);
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb6.append(line);
                        }
                    } catch (IOException e19) {
                        e = e19;
                        m2.e("MicroMsg.MMTraceRoute", "run cmd err, io exception: " + e.getMessage(), null);
                        process = processBuilder;
                        o.a(process, bufferedReader2);
                        String string = sb6.toString();
                        List list = this.f13952d;
                        list.add(string);
                        list.add(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                        m2.j("MicroMsg.MMTraceRoute", "stringbuilder: " + sb6.toString(), null);
                    } catch (InterruptedException e26) {
                        e = e26;
                        m2.e("MicroMsg.MMTraceRoute", "run cmd err, interruptedexception: " + e.getMessage(), null);
                        process = processBuilder;
                        o.a(process, bufferedReader2);
                        String string2 = sb6.toString();
                        List list2 = this.f13952d;
                        list2.add(string2);
                        list2.add(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                        m2.j("MicroMsg.MMTraceRoute", "stringbuilder: " + sb6.toString(), null);
                    } catch (Exception e27) {
                        e = e27;
                        m2.e("MicroMsg.MMTraceRoute", "run cmd err: " + e.getMessage(), null);
                        process = processBuilder;
                        o.a(process, bufferedReader2);
                        String string22 = sb6.toString();
                        List list22 = this.f13952d;
                        list22.add(string22);
                        list22.add(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                        m2.j("MicroMsg.MMTraceRoute", "stringbuilder: " + sb6.toString(), null);
                    }
                }
                processBuilder.waitFor();
                process = processBuilder;
            } catch (IOException e28) {
                e = e28;
                bufferedReader2 = null;
            } catch (InterruptedException e29) {
                e = e29;
                bufferedReader2 = null;
            } catch (Exception e36) {
                e = e36;
                bufferedReader2 = null;
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
                process2 = processBuilder;
                o.a(process2, bufferedReader);
                throw th;
            }
            o.a(process, bufferedReader2);
            String string222 = sb6.toString();
            List list222 = this.f13952d;
            list222.add(string222);
            list222.add(Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            m2.j("MicroMsg.MMTraceRoute", "stringbuilder: " + sb6.toString(), null);
        } catch (Throwable th8) {
            th = th8;
        }
    }
}
