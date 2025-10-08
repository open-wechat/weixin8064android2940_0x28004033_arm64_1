package v31;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f377998a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final long f377999b = TimeUnit.DAYS.toMillis(1);

    /* renamed from: c, reason: collision with root package name */
    public static final r4 f378000c = r4.H("jsapi_ipc_big_data_transfer");

    public final byte[] a(String key, boolean z16) {
        o.g(key, "key");
        r4 r4Var = f378000c;
        byte[] bArrJ = r4Var.j(key);
        o.d(bArrJ);
        if (z16) {
            r4Var.remove(key);
        }
        return bArrJ;
    }

    public final l b(byte[] data) {
        o.g(data, "data");
        if (data.length < 102400) {
            return new l(Boolean.FALSE, "");
        }
        String str = SystemClock.elapsedRealtimeNanos() + "";
        f378000c.D(str, data);
        return new l(Boolean.TRUE, str);
    }
}
