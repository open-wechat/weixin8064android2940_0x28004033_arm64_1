package os4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.t;
import io.flutter.util.PathUtils;
import java.io.File;

/* loaded from: classes8.dex */
public final /* synthetic */ class a$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        oh5.g gVar = t.f222349a;
        try {
            if (((Boolean) ((oh5.n) t.f222349a).getValue()).booleanValue()) {
                String cacheDirectory = PathUtils.getCacheDirectory(a3.f181960a);
                kotlin.jvm.internal.o.f(cacheDirectory, "getCacheDirectory(...)");
                File file = new File(cacheDirectory, t.f222351c);
                if (file.exists()) {
                    m2.j("MicroMsg.FlutterCacheUtil", "removeExpiredFlutterCache", null);
                    ai5.q.e(file);
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.FlutterCacheUtil", th6, "removeExpiredFlutterCache error", new Object[0]);
        }
    }
}
