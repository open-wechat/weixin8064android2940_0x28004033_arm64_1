package dh;

import android.system.Os;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public class k1 implements Callable {
    public k1(n1 n1Var) {
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws FileNotFoundException {
        for (String str : Os.getenv("CUST_POLICY_DIRS").split(":")) {
            File file = new File(str, "/xml/power_profile.xml");
            if (file.exists() && file.canRead()) {
                vi.j.c("PowerProfile", "find profile xml: " + file, new Object[0]);
                return file;
            }
        }
        throw new FileNotFoundException("/xml/power_profile.xml");
    }
}
