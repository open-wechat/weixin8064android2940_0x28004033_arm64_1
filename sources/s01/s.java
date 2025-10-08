package s01;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.Executor;
import com.tencent.unit_rc.LibraryLoader;
import com.tencent.unit_rc.ur.ErrorReportCpp;
import com.tencent.unit_rc.ur.ThreadUtilsCpp;

/* loaded from: classes14.dex */
public final class s {

    /* renamed from: a */
    public static final s f351324a = new s();

    /* renamed from: b */
    public static boolean f351325b;

    public final synchronized void a() {
        if (f351325b) {
            return;
        }
        f351325b = true;
        m2.j("MicroMsg.URInit", "init ur", null);
        LibraryLoader.Companion companion = LibraryLoader.INSTANCE;
        companion.setLoader(new n());
        companion.load("unit_rc");
        Executor.INSTANCE.setExecutor(new o());
        ErrorReportCpp.INSTANCE.registerErrorReport(p.f351321d);
        ThreadUtilsCpp.INSTANCE.registerAsyncRun(q.f351322d);
        m2.j("MicroMsg.URInit", "init ur end", null);
    }
}
