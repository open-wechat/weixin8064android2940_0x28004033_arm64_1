package la5;

import android.os.StatFs;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.xlog.app.XLogSetup;
import iw1.d0;
import iw1.e0;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f297054d;

    public d(f fVar) {
        this.f297054d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long availableBlocks;
        r6[] r6VarArrE;
        boolean z16 = true;
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_logcat, 1);
        f fVar = this.f297054d;
        if (iSa != 1) {
            fVar.f297058b = false;
            m2.e("MicroMsg.LogcatCatcher", "no need to work", null);
            return;
        }
        fVar.f297058b = true;
        if (!fVar.f297057a) {
            m2.e("MicroMsg.LogcatCatcher", "checker not safe!", null);
            return;
        }
        fVar.getClass();
        try {
            StatFs statFs = new StatFs(vj0.b.f0());
            availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Exception unused) {
            availableBlocks = 0;
        }
        if (availableBlocks <= 0) {
            availableBlocks = 1;
        }
        StringBuilder sb6 = new StringBuilder("gree space:");
        sb6.append(availableBlocks);
        sb6.append(" |6442450944|");
        sb6.append(availableBlocks >= 6442450944L);
        m2.j("MicroMsg.LogcatCatcher", sb6.toString(), null);
        if (!(availableBlocks >= 6442450944L)) {
            m2.e("MicroMsg.LogcatCatcher", "no space!", null);
            fVar.f297057a = false;
            return;
        }
        String strA = f.a(fVar);
        if (strA.isEmpty()) {
            m2.e("MicroMsg.LogcatCatcher", "errorCheck nameprefix empty!", null);
            return;
        }
        String str = strA + "_" + new SimpleDateFormat("yyyyMMdd").format(new Date()) + ".xlog";
        r6 r6Var = new r6(XLogSetup.logPath);
        if (r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
            for (r6 r6Var2 : r6VarArrE) {
                if (r6Var2.getName().contains(str)) {
                    long jZ = r6Var2.z();
                    m2.j("MicroMsg.LogcatCatcher", "checker find target file:%s, size:%s", str, String.valueOf(jZ));
                    if (jZ > 524288000) {
                        m2.e("MicroMsg.LogcatCatcher", "maybe error! stop!", null);
                        z16 = false;
                    }
                }
            }
        }
        fVar.f297062f.removeCallbacks(fVar.f297060d);
        if (z16) {
            fVar.f297062f.postDelayed(fVar.f297060d, 60000L);
        } else {
            fVar.f297057a = false;
            g0.INSTANCE.B(1504L, 2L, 1L);
        }
    }
}
