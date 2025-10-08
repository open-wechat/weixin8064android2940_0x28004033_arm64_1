package la5;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: c */
    public static final i f297065c = new i();

    /* renamed from: a */
    public String f297066a;

    /* renamed from: b */
    public final Runnable f297067b = new h(this);

    public static String a(i iVar) {
        iVar.getClass();
        String str = z.f51272c;
        return a3.q() ? "STARTUP_LOGCAT_MM" : str.endsWith(":push") ? "STARTUP_LOGCAT_PUSH" : str.endsWith(":tools") ? "STARTUP_LOGCAT_TOOLS" : str.endsWith(":appbrand0") ? "STARTUP_LOGCAT_APPBRAND0" : str.endsWith(":appbrand1") ? "STARTUP_LOGCAT_APPBRAND1" : str.endsWith(":appbrand2") ? "STARTUP_LOGCAT_APPBRAND2" : str.endsWith(":appbrand3") ? "STARTUP_LOGCAT_APPBRAND3" : str.endsWith(":appbrand4") ? "STARTUP_LOGCAT_APPBRAND4" : "";
    }
}
