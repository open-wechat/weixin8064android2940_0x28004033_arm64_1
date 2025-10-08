package l84;

import android.os.Build;
import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.kc0;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296693d;

    public d(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService) {
        this.f296693d = tingPlayAppMediaBrowserService;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchFieldException, SecurityException {
        int i16 = Build.VERSION.SDK_INT;
        TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService = this.f296693d;
        if (i16 == 26) {
            m2.j(tingPlayAppMediaBrowserService.f164731n, "api 26 disable notify", null);
            return;
        }
        a aVar = TingPlayAppMediaBrowserService.D;
        do5.m mVarO0 = tingPlayAppMediaBrowserService.o0();
        if ((mVarO0 != null ? ((do5.n) mVarO0).q1() : null) == kc0.Paused) {
            String str = tingPlayAppMediaBrowserService.f164731n;
            m2.j(str, "real cancel pause notification", null);
            m2.j(str, "real cancel notification ok, is not playable", null);
            tingPlayAppMediaBrowserService.f164737t = "";
            tingPlayAppMediaBrowserService.f164738u = null;
            t tVar = tingPlayAppMediaBrowserService.f164736s;
            if (tVar != null) {
                tVar.a();
            }
            tingPlayAppMediaBrowserService.j0();
        }
    }
}
