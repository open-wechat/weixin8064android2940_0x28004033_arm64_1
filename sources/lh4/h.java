package lh4;

import com.tencent.mapsdk.rastercore.tools.IO;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f298205d = new h();

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map = y.U;
        synchronized (map) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                u3 u3Var = (u3) ((Map.Entry) it.next()).getValue();
                if (u3Var instanceof Closeable) {
                    IO.safeClose((Closeable) u3Var);
                }
            }
            y.U.clear();
        }
    }
}
