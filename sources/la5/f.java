package la5;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class f {

    /* renamed from: g */
    public static final f f297056g = new f();

    /* renamed from: a */
    public boolean f297057a = true;

    /* renamed from: b */
    public boolean f297058b = true;

    /* renamed from: c */
    public final Runnable f297059c = new c(this);

    /* renamed from: d */
    public final Runnable f297060d = new d(this);

    /* renamed from: e */
    public final HandlerThread f297061e = new HandlerThread("LogcatCatcher");

    /* renamed from: f */
    public Handler f297062f = null;

    public static String a(f fVar) {
        fVar.getClass();
        String str = z.f51272c;
        return a3.q() ? "LOGCATMM" : str.endsWith(":push") ? "LOGCATPUSH" : str.endsWith(":tools") ? "LOGCATTOOLS" : str.endsWith(":appbrand0") ? "LOGCATAPPBRAND0" : str.endsWith(":appbrand1") ? "LOGCATAPPBRAND1" : str.endsWith(":appbrand2") ? "LOGCATAPPBRAND2" : str.endsWith(":appbrand3") ? "LOGCATAPPBRAND3" : str.endsWith(":appbrand4") ? "LOGCATAPPBRAND4" : "";
    }
}
