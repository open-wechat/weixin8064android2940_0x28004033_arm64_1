package os4;

import android.os.ParcelFileDescriptor;
import bg5.m0;
import com.tencent.mm.app.j4;
import com.tencent.mm.app.k4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;
import java.io.FileNotFoundException;

/* loaded from: classes6.dex */
public class q implements m0 {
    public q(r rVar) {
    }

    public void a(String str, String str2) throws FileNotFoundException {
        m2.j("MicroMsg.XWeb.IsolatedStartupRoutine", "setupChildProcessCrashDumpFiles, crashDumpFileSuffix:" + str2, null);
        try {
            j4.b(a3.f181960a, ParcelFileDescriptor.open(new File(k4.c(a3.f181960a, str, str2)), 939524096), ParcelFileDescriptor.open(new File(k4.d(a3.f181960a, str, str2)), 939524096));
        } catch (Exception e16) {
            m2.e("MicroMsg.XWeb.IsolatedStartupRoutine", "setupChildProcessCrashDumpFiles, error:" + e16, null);
        }
    }
}
