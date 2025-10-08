package x8;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Queue;

/* loaded from: classes11.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final BufferedReader f421392a;

    /* renamed from: b, reason: collision with root package name */
    public final Queue f421393b;

    /* renamed from: c, reason: collision with root package name */
    public String f421394c;

    public f(Queue queue, BufferedReader bufferedReader) {
        this.f421393b = queue;
        this.f421392a = bufferedReader;
    }

    public boolean a() throws IOException {
        String strTrim;
        if (this.f421394c != null) {
            return true;
        }
        Queue queue = this.f421393b;
        if (!queue.isEmpty()) {
            this.f421394c = (String) queue.poll();
            return true;
        }
        do {
            String line = this.f421392a.readLine();
            this.f421394c = line;
            if (line == null) {
                return false;
            }
            strTrim = line.trim();
            this.f421394c = strTrim;
        } while (strTrim.isEmpty());
        return true;
    }
}
