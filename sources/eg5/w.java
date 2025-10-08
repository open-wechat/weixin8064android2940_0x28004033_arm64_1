package eg5;

import android.content.SharedPreferences;
import com.tencent.xweb.b2;
import com.tencent.xweb.c2;
import com.tencent.xweb.n1;
import gg5.q3;
import gg5.t0;
import gg5.w3;
import gg5.x3;
import j61.y1;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class w implements b2 {

    /* renamed from: a, reason: collision with root package name */
    public final f f221286a;

    /* renamed from: b, reason: collision with root package name */
    public final x f221287b;

    public w(f fVar, x xVar) {
        this.f221286a = fVar;
        this.f221287b = xVar;
    }

    @Override // com.tencent.xweb.b2
    public void a(int i16) {
        StringBuilder sb6 = new StringBuilder("onDownloadStarted, type:");
        sb6.append(i16);
        sb6.append(", config:");
        f fVar = this.f221286a;
        sb6.append(fVar.toString());
        w3.f("XWebRuntimeDownloadListener", sb6.toString());
        if (fVar.f221240d) {
            n1 n1Var = t0.f247072c;
            if (n1Var != null) {
                n1Var.b(577L, 25L, 1L);
            }
        } else {
            n1 n1Var2 = t0.f247072c;
            if (n1Var2 != null) {
                n1Var2.b(577L, 9L, 1L);
            }
        }
        w3.f("XWebRuntimeDownloadListener", "onXWebUpdateStarted");
        if (x3.a("XWEB_USER_INFO", false).getInt("USER_ID", 0) != 0) {
            return;
        }
        t0.e(1749L, 20L, 1L);
    }

    @Override // com.tencent.xweb.b2
    public void b(int i16) {
        w3.b("XWebRuntimeDownloadListener", "onXWebUpdateProgress, progress:" + i16);
        w3.f("XWebRuntimeUpdater", "notifyUpdateProgress, percentage:" + i16);
        h0.d("updating", i16, 0);
        fe5.c.b(new f0(i16));
    }

    @Override // com.tencent.xweb.b2
    public void c(c2 c2Var) {
        w3.f("XWebRuntimeDownloadListener", "onDownloadFailed");
        f fVar = this.f221286a;
        if (fVar.f221240d) {
            n1 n1Var = t0.f247072c;
            if (n1Var != null) {
                n1Var.b(577L, 26L, 1L);
            }
        } else {
            n1 n1Var2 = t0.f247072c;
            if (n1Var2 != null) {
                n1Var2.b(577L, 10L, 1L);
            }
        }
        dg5.h.a(c2Var, fVar);
        f(-1, fVar.f221237a);
    }

    @Override // com.tencent.xweb.b2
    public void d(c2 c2Var) {
        StringBuilder sb6 = new StringBuilder("onDownloadCompleted, apkVersion:");
        f fVar = this.f221286a;
        sb6.append(fVar.f221244h);
        w3.f("XWebRuntimeDownloadListener", sb6.toString());
        SharedPreferences sharedPreferences = q3.f247055a.f247067a;
        int i16 = sharedPreferences.getInt("VERSION", 0);
        String str = "";
        String string = sharedPreferences.getString("DATE", "");
        int i17 = sharedPreferences.getInt("COUNT", 0);
        try {
            str = new SimpleDateFormat("yyyyMMdd").format(new Date());
        } catch (Throwable unused) {
        }
        int i18 = fVar.f221244h;
        int i19 = (i16 == i18 && string.equals(str)) ? i17 + 1 : 1;
        w3.f("XWebDownloadLimiter", "Count download.[mVersion:" + i16 + "][cVersion:" + i18 + "][mDate:" + string + "][cDate:" + str + "][mCount:" + i17 + "][cCount:" + i19 + "]");
        sharedPreferences.edit().putInt("VERSION", i18).putInt("COUNT", i19).putString("DATE", str).apply();
        if (fVar.f221240d) {
            long jCurrentTimeMillis = System.currentTimeMillis() - c2Var.f204216f;
            n1 n1Var = t0.f247072c;
            if (n1Var != null && jCurrentTimeMillis > 0 && jCurrentTimeMillis < 600000) {
                n1Var.a(y1.CTRL_INDEX, y1.CTRL_INDEX, 27, 28, 1, (int) jCurrentTimeMillis);
            }
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - c2Var.f204216f;
            n1 n1Var2 = t0.f247072c;
            if (n1Var2 != null && jCurrentTimeMillis2 > 0 && jCurrentTimeMillis2 < 600000) {
                n1Var2.a(y1.CTRL_INDEX, y1.CTRL_INDEX, 11, 12, 1, (int) jCurrentTimeMillis2);
            }
        }
        dg5.h.a(c2Var, fVar);
        new v(this).e(new Void[0]);
    }

    @Override // com.tencent.xweb.b2
    public void e() {
        w3.f("XWebRuntimeDownloadListener", "onDownloadCancelled");
        w3.f("XWebRuntimeDownloadListener", "onXWebUpdateCancelled");
        i0.a();
        h0.a();
    }

    public void f(int i16, gg5.m0 m0Var) {
        w3.f("XWebRuntimeDownloadListener", "onXWebUpdateFailed, errorCode:" + i16);
        if (m0Var != null) {
            m0Var.K(i16);
        }
        i0.a();
        h0.c(3);
    }
}
