package dh;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes6.dex */
public class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f211455a;

    /* renamed from: b, reason: collision with root package name */
    public final int f211456b;

    public v0(int i16, int i17) {
        this.f211455a = "/sys/devices/system/cpu/cpu" + i16 + "/cpufreq/stats/time_in_state";
        this.f211456b = i17;
    }

    public long[] a() throws IOException {
        int i16 = this.f211456b;
        long[] jArr = new long[i16];
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f211455a));
            try {
                TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(' ');
                for (int i17 = 0; i17 < i16; i17++) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    simpleStringSplitter.setString(line);
                    simpleStringSplitter.next();
                    jArr[i17] = Long.parseLong(simpleStringSplitter.next());
                }
                bufferedReader.close();
                return jArr;
            } finally {
            }
        } catch (Throwable th6) {
            throw new IOException("Failed to read cpu-freq: " + th6.getMessage(), th6);
        }
    }

    public void b() throws IOException {
        long[] jArrA = a();
        int length = jArrA.length;
        int i16 = this.f211456b;
        if (length == i16) {
            return;
        }
        throw new IOException("CpuCore Step unmatched, expect = " + i16 + ", actual = " + jArrA.length + ", path = " + this.f211455a);
    }
}
