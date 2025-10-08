package u74;

import android.os.Build;
import b94.e2;
import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import com.tencent.mm.sdk.platformtools.m2;
import f74.v4;
import vj.ka;

/* loaded from: classes9.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370804d;

    public p(TingMediaBrowserService1 tingMediaBrowserService1) {
        this.f370804d = tingMediaBrowserService1;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException, SecurityException {
        if (Build.VERSION.SDK_INT == 26) {
            m2.j("MicroMsg.TingMediaBrowserService1", "api 26 disable notify", null);
            return;
        }
        int i16 = TingMediaBrowserService1.H;
        TingMediaBrowserService1 tingMediaBrowserService1 = this.f370804d;
        e2 e2VarO0 = tingMediaBrowserService1.o0();
        if ((e2VarO0 != null ? v4.b(e2VarO0) : null) == ka.f383154i) {
            m2.j("MicroMsg.TingMediaBrowserService1", "real cancel pause notification", null);
            m2.j("MicroMsg.TingMediaBrowserService1", "real cancel notification ok, is not playable", null);
            tingMediaBrowserService1.f164714s = "";
            tingMediaBrowserService1.f164715t = null;
            i84.a aVar = tingMediaBrowserService1.f164713r;
            if (aVar != null) {
                ((i84.h) aVar).a();
            }
            tingMediaBrowserService1.j0();
        }
    }
}
