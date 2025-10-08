package qd0;

import android.app.Application;
import android.content.Intent;
import com.tencent.mm.app.b5;
import com.tencent.mm.app.o5;
import com.tencent.mm.ui.NoRomSpaceDexUI;
import com.tencent.tinker.entry.ApplicationLike;
import eo.m0;
import eo.n0;
import eo.q0;
import hr4.r0;
import ht4.b1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import jo.l;

/* loaded from: classes9.dex */
public class c extends b {
    @Override // qd0.b
    public int b(ApplicationLike applicationLike) {
        try {
            if (!new File(applicationLike.getApplication().getFilesDir(), ".newstoragealert").exists()) {
                return d(applicationLike);
            }
            Application application = applicationLike.getApplication();
            if (!o5.MATCH_MM.matches(application)) {
                return 0;
            }
            if (!q0.f222342a.d() && !l.b(application)) {
                return 0;
            }
            if (!e()) {
                r0.a().f();
                return 2;
            }
            boolean z16 = b1.f264818a;
            b1.f264818a = true;
            b1.f264820c = true;
            b1.f264819b = true;
            return 0;
        } catch (Throwable th6) {
            b5.d("MicroMsg.NoSpaceFuse", th6, "[-] Fail to do fuse action.", new Object[0]);
            return 0;
        }
    }

    @Override // qd0.b
    public String c() {
        return "nospace";
    }

    public final int d(ApplicationLike applicationLike) {
        try {
            Application application = applicationLike.getApplication();
            if (!o5.MATCH_MM.matches(application)) {
                return 0;
            }
            if (!(n0.f222326a.a() == m0.f222322f) && !l.b(application)) {
                return 0;
            }
            if (e()) {
                Intent flags = new Intent(application, (Class<?>) NoRomSpaceDexUI.class).setFlags(268435456);
                ArrayList arrayList = new ArrayList();
                arrayList.add(flags);
                Collections.reverse(arrayList);
                ie0.a.d(application, arrayList.toArray(), "com/tencent/mm/fuse/NoSpaceFuse", "checkForFuseActionOld", "(Lcom/tencent/tinker/entry/ApplicationLike;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                application.startActivity((Intent) arrayList.get(0));
                ie0.a.f(application, "com/tencent/mm/fuse/NoSpaceFuse", "checkForFuseActionOld", "(Lcom/tencent/tinker/entry/ApplicationLike;)I", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            r0.a().f();
            return 2;
        } catch (Throwable th6) {
            b5.d("MicroMsg.NoSpaceFuse", th6, "[-] Fail to do fuse action.", new Object[0]);
            return 0;
        }
    }

    public final boolean e() {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/self/cgroup")));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return false;
                    }
                    if (!line.contains("top-app")) {
                        if (line.contains("background")) {
                            break;
                        }
                    } else {
                        bufferedReader.close();
                        return true;
                    }
                } finally {
                }
            } while (!line.contains("restricted"));
            bufferedReader.close();
            return false;
        } catch (Throwable th6) {
            b5.d("MicroMsg.NoSpaceFuse", th6, "[-] Fail to read cgroup file.", new Object[0]);
            return false;
        }
    }
}
