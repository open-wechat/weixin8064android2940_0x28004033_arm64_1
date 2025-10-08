package l7;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f296280d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f296281e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a, reason: collision with root package name */
    public final String f296282a;

    /* renamed from: b, reason: collision with root package name */
    public final long f296283b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f296284c;

    public d(String str) {
        str.getClass();
        Matcher matcher = f296280d.matcher(str);
        long j16 = matcher.find() ? Long.parseLong(matcher.group(1)) : -1L;
        this.f296283b = Math.max(0L, j16);
        this.f296284c = j16 >= 0;
        Matcher matcher2 = f296281e.matcher(str);
        if (matcher2.find()) {
            this.f296282a = matcher2.group(1);
            return;
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public static d a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, rv.f32703b));
        StringBuilder sb6 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                return new d(sb6.toString());
            }
            sb6.append(line);
            sb6.append('\n');
        }
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.f296283b + ", partial=" + this.f296284c + ", uri='" + this.f296282a + "'}";
    }
}
