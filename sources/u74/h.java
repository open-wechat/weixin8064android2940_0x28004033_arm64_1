package u74;

import android.os.Build;
import b94.e2;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import vj.ka;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService f370785d;

    public h(TingMediaBrowserService tingMediaBrowserService) {
        this.f370785d = tingMediaBrowserService;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException, SecurityException {
        if (Build.VERSION.SDK_INT == 26) {
            m2.j("MicroMsg.TingMediaBrowserService", "api 26 disable notify", null);
            return;
        }
        e2 e2VarH0 = o74.r.f317237d.h0();
        if ((e2VarH0 != null ? v4.b(e2VarH0) : null) == ka.f383154i) {
            m2.j("MicroMsg.TingMediaBrowserService", "real cancel pause notification", null);
            e eVar = TingMediaBrowserService.C;
            TingMediaBrowserService tingMediaBrowserService = this.f370785d;
            tingMediaBrowserService.getClass();
            m2.j("MicroMsg.TingMediaBrowserService", "real cancel notification ok, is not playable", null);
            tingMediaBrowserService.f164702t = "";
            tingMediaBrowserService.f164703u = null;
            ((y74.c) ((oh5.n) tingMediaBrowserService.f164708z).getValue()).a();
            tingMediaBrowserService.j0();
        }
    }
}
