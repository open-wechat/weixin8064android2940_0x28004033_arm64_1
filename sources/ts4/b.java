package ts4;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.z6;
import java.io.BufferedReader;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class b {
    public static Set a() {
        try {
            HashSet hashSet = new HashSet();
            BufferedReader bufferedReader = new BufferedReader(new z6("/proc/" + Process.myPid() + "/maps"));
            m2.j("MicroMsg.NativeLibraries", "Dump NativeLibrares:", null);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".so")) {
                    hashSet.add(line.substring(line.lastIndexOf(" ") + 1));
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                m2.j("MicroMsg.NativeLibraries", "" + ((String) it.next()), null);
            }
            return hashSet;
        } catch (Throwable th6) {
            m2.n("MicroMsg.NativeLibraries", th6, "", new Object[0]);
            return null;
        }
    }
}
