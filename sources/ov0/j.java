package ov0;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import hr4.m0;
import hr4.z;
import java.io.File;

/* loaded from: classes11.dex */
public abstract class j {
    public static void a(Context context) throws Throwable {
        z zVar = new z(context);
        zVar.a();
        String strB = zVar.b();
        if (TextUtils.isEmpty(strB)) {
            strB = "nothing";
        }
        m2.j("MicroMsg.recovery.reporter", ">>>>>>> dump recovery internal log (:main) <<<<<<<", null);
        m2.j("MicroMsg.recovery.reporter", "\n" + strB, null);
        m2.j("MicroMsg.recovery.reporter", ">>>>>>>>>>>>>>>>>>>>>> end <<<<<<<<<<<<<<<<<<<<<<<", null);
        m0.d(new File(zVar.f264636c));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0234  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r46) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ov0.j.b(android.content.Context):void");
    }
}
