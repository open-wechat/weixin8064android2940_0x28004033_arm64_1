package g71;

import java.net.HttpURLConnection;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class m implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final HttpURLConnection f236505d;

    public m(HttpURLConnection httpURLConnection) {
        this.f236505d = httpURLConnection;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return Integer.valueOf(this.f236505d.getResponseCode());
    }
}
