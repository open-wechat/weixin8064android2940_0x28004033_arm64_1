package os4;

import com.tencent.mm.app.z;
import com.tencent.tinker.entry.ApplicationLike;

/* loaded from: classes11.dex */
public class i extends a {
    @Override // os4.a
    public void d(ApplicationLike applicationLike) {
        f(e(applicationLike));
        try {
            if (z.f51272c.endsWith(":fallback")) {
                com.tencent.mm.splash.a.f183155a = applicationLike.getApplication().getCacheDir().getAbsolutePath() + "/splash_cache";
            }
        } catch (Throwable unused) {
        }
    }
}
