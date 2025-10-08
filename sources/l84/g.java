package l84;

import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;

/* loaded from: classes9.dex */
public final class g extends BaseObject implements do5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296696d;

    public g(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService) {
        this.f296696d = tingPlayAppMediaBrowserService;
    }

    @Override // do5.q
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // do5.q
    public void m(long j16, long j17, long j18) {
        TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService = this.f296696d;
        if (Math.abs(j16 - tingPlayAppMediaBrowserService.f164743z) < 1000) {
            return;
        }
        tingPlayAppMediaBrowserService.f164743z = j16;
        try {
            do5.m mVarO0 = tingPlayAppMediaBrowserService.o0();
            if (mVarO0 != null) {
                int iA = TingPlayAppMediaBrowserService.D.a(((do5.n) mVarO0).q1());
                TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService2 = this.f296696d;
                tingPlayAppMediaBrowserService2.c1(iA, tingPlayAppMediaBrowserService2.f164741x, j18, j16);
            }
        } catch (Exception e16) {
            m2.e(tingPlayAppMediaBrowserService.f164731n, "onProgressChanged Error:" + e16.getLocalizedMessage(), null);
        }
    }
}
