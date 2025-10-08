package gg5;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class h2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        try {
            j jVarC = q.c(XWalkEnvironment.f321769c.getDir("xwalkconfig", 0).getAbsolutePath() + File.separator + "updateConfig.xml");
            if (jVarC == null) {
                w3.f("XWebCommandHandler", "recheck cmds ConfigParser failed");
                return wf5.a.a();
            }
            com.tencent.xweb.b bVarM = com.tencent.xweb.b.m();
            i[] iVarArr = jVarC.f246956e;
            String str = jVarC.f246954c;
            synchronized (bVarM) {
                bVarM.b(iVarArr, str, true);
            }
            t0.d(68L, 1);
            return wf5.a.b();
        } catch (Throwable th6) {
            w3.f("XWebCommandHandler", "recheck cmds failed, error:" + th6);
            return wf5.a.a();
        }
    }
}
