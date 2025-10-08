package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import vn.w0;

/* loaded from: classes7.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f357104d = new g();

    @Override // java.lang.Runnable
    public final void run() {
        Map mapE = w0.e();
        String str = m.f357159q;
        String str2 = (String) ((HashMap) mapE).get("hardware");
        m.f357159q = str2 != null ? wk5.i0.r(str2, ",", " ", false) : "";
        m2.j("MicroMsg.Camera.Coroutines", "get cpu name:" + m.f357159q, null);
    }
}
