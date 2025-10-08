package la5;

import bv4.n0;
import com.tencent.mars.xlog.Xlog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xlog.app.XLogSetup;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f297050c = new b();

    /* renamed from: a, reason: collision with root package name */
    public final List f297051a = new ArrayList(100);

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f297052b = new a(this);

    public void a() throws Throwable {
        w6.e(a3.f181960a.getFilesDir().getAbsolutePath() + "/crashFlag.live");
        if (m2.f182329b.getClass() != Xlog.class) {
            m2.e("MicroMsg.CrashLogcatCatcher", "impl is not xlog!", null);
            return;
        }
        m2.j("MicroMsg.CrashLogcatCatcher", "Log.consoleLogOpen:" + XLogSetup.isLogcatOpen, null);
        if (XLogSetup.isLogcatOpen.booleanValue()) {
            return;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_logcat_crash, 0);
        m2.j("MicroMsg.CrashLogcatCatcher", "is need work :" + iSa, null);
        if (iSa == 0) {
            return;
        }
        ((a) this.f297052b).run();
    }
}
