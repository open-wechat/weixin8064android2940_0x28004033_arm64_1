package hr4;

import android.content.Context;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class z {

    /* renamed from: a */
    public final Context f264634a;

    /* renamed from: b */
    public final x f264635b;

    /* renamed from: c */
    public final String f264636c;

    public z(Context context) {
        this.f264634a = context;
        v vVar = new v(context, "recovery_log");
        vVar.a();
        this.f264635b = vVar;
        String absolutePath = new File(new File(context.getFilesDir().getParentFile(), "MicroMsg/recovery"), ".log").getAbsolutePath();
        String string = vVar.getString("setting_log_path", absolutePath);
        try {
            m0.b(new File(string));
            absolutePath = string;
        } catch (Throwable unused) {
            ((v) this.f264635b).e("setting_log_path");
        }
        this.f264636c = absolutePath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() throws Throwable {
        LinkedList linkedList;
        PrintWriter printWriter;
        boolean zHasNext;
        File file = new File(this.f264636c);
        List list = o0.f264608a;
        if (!file.exists()) {
            try {
                m0.b(file);
            } catch (IOException e16) {
                q0.a("MicroMsg.recovery.logFile", "create log file error", e16);
                return;
            }
        }
        synchronized (o0.class) {
            List list2 = o0.f264608a;
            linkedList = new LinkedList(list2);
            ((LinkedList) list2).clear();
        }
        PrintWriter printWriter2 = null;
        PrintWriter printWriter3 = null;
        try {
            try {
                printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file, true), ProtocolPackage.ServerEncoding));
                try {
                    Iterator it = linkedList.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        if (zHasNext == 0) {
                            break;
                        } else {
                            printWriter.println(((p0) it.next()).a());
                        }
                    }
                    m0.c(printWriter);
                    printWriter2 = zHasNext;
                } catch (IOException e17) {
                    e = e17;
                    printWriter3 = printWriter;
                    q0.a("MicroMsg.recovery.logFile", "write to file error", e);
                    m0.c(printWriter3);
                    printWriter2 = printWriter3;
                } catch (Throwable th6) {
                    th = th6;
                    m0.c(printWriter);
                    throw th;
                }
            } catch (IOException e18) {
                e = e18;
            }
        } catch (Throwable th7) {
            th = th7;
            printWriter = printWriter2;
        }
    }

    public String b() throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(this.f264636c);
        BufferedReader bufferedReader2 = null;
        if (!file.exists()) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            m0.c(bufferedReader);
                            return sb6.toString();
                        }
                        sb6.append(line);
                        sb6.append('\n');
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader2 = bufferedReader;
                        m0.c(bufferedReader2);
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                    q0.a("MicroMsg.recovery.logConfig", "read log content fail", e);
                    m0.c(bufferedReader);
                    return null;
                }
            }
        } catch (IOException e17) {
            e = e17;
            bufferedReader = null;
        } catch (Throwable th7) {
            th = th7;
            m0.c(bufferedReader2);
            throw th;
        }
    }
}
