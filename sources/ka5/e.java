package ka5;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import bv4.n0;
import bv4.w;
import com.tencent.mars.xlog.Xlog;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xlog.app.XLogSetup;
import iw1.d0;
import iw1.e0;
import la5.i;
import rd5.t0;
import tq4.lf;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes8.dex */
public class e extends w {
    @Override // bv4.w
    public void onCreate(Context context) {
        i iVar = i.f297065c;
        iVar.getClass();
        if (m2.f182329b.getClass() != Xlog.class) {
            m2.e("MicroMsg.StartupLogcatCatcher", "impl is not xlog!", null);
        } else {
            m2.j("MicroMsg.StartupLogcatCatcher", "Log.consoleLogOpen:" + XLogSetup.isLogcatOpen, null);
            if (!XLogSetup.isLogcatOpen.booleanValue()) {
                int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_logcat_startup_v2, 1);
                m2.j("MicroMsg.StartupLogcatCatcher", "is need work :" + iSa, null);
                if (iSa != 0) {
                    ((t0) t0.f344539d).h(iVar.f297067b, "LogcatCatcher");
                }
            }
        }
        la5.f fVar = la5.f.f297056g;
        fVar.getClass();
        if (m2.f182329b.getClass() != Xlog.class) {
            m2.e("MicroMsg.LogcatCatcher", "impl is not xlog!", null);
            return;
        }
        m2.j("MicroMsg.LogcatCatcher", "Log.consoleLogOpen:" + XLogSetup.isLogcatOpen, null);
        if (XLogSetup.isLogcatOpen.booleanValue()) {
            return;
        }
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_logcat, 0);
        m2.j("MicroMsg.LogcatCatcher", "work clicfg_logcat:%d", Integer.valueOf(iSa2));
        if (iSa2 != 1 || lf.f366631l) {
            return;
        }
        int iSa3 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_logcat_alpha, 0);
        if (!lf.f366630k && iSa3 == 0) {
            m2.j("MicroMsg.LogcatCatcher", "id alpha false", null);
            return;
        }
        m2.j("MicroMsg.LogcatCatcher", "is need work :" + iSa2, null);
        if (iSa2 == 0) {
            return;
        }
        HandlerThread handlerThread = fVar.f297061e;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        fVar.f297062f = handler;
        handler.post(new la5.e(fVar));
    }
}
