package nn5;

import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f312924a;

    /* renamed from: b, reason: collision with root package name */
    public String f312925b;

    /* renamed from: c, reason: collision with root package name */
    public final InputStream f312926c;

    public g(HttpURLConnection httpURLConnection) throws IOException {
        boolean z16;
        try {
            httpURLConnection.connect();
            this.f312924a = httpURLConnection.getResponseCode();
            HashMap map = new HashMap();
            Iterator<String> it = httpURLConnection.getHeaderFields().keySet().iterator();
            while (true) {
                z16 = false;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                map.put(next, httpURLConnection.getHeaderFields().get(next).get(0));
            }
            int i16 = this.f312924a;
            if (i16 >= 200 && i16 < 400) {
                z16 = true;
            }
            this.f312926c = z16 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        } catch (UnknownHostException e16) {
            throw new ln5.b("The IP address of a host could not be determined.", e16);
        }
    }

    public String a() throws IOException {
        int i16;
        String string = this.f312925b;
        if (string == null) {
            InputStream inputStream = this.f312926c;
            pn5.c.b(inputStream, "Cannot get String from a null object");
            try {
                char[] cArr = new char[65536];
                StringBuilder sb6 = new StringBuilder();
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, rv.f32703b);
                do {
                    i16 = inputStreamReader.read(cArr, 0, 65536);
                    if (i16 > 0) {
                        sb6.append(cArr, 0, i16);
                    }
                } while (i16 >= 0);
                inputStreamReader.close();
                string = sb6.toString();
                this.f312925b = string;
            } catch (IOException e16) {
                throw new IllegalStateException("Error while reading response body", e16);
            }
        }
        return string;
    }
}
