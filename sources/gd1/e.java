package gd1;

import android.os.Handler;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e implements dd1.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f237540a;

    public e(Handler handler) {
        this.f237540a = handler;
    }

    @Override // dd1.v
    public final m71.r a(dd1.b0 dataSource) {
        kotlin.jvm.internal.o.g(dataSource, "dataSource");
        d dVar = new d(this.f237540a, dataSource);
        if (dataSource instanceof dd1.z) {
            return (m71.r) dVar.invoke();
        }
        if (!(dataSource instanceof dd1.a0)) {
            throw new oh5.j();
        }
        if (((dd1.a0) dataSource).f210200e) {
            iw1.e0 e0Var = (iw1.e0) n0.c(iw1.e0.class);
            boolean z16 = false;
            if (e0Var != null) {
                if (((oy1.e) e0Var).sa(iw1.d0.clicfg_appbrand_wxeb_video_support_switch_thumbplayer_for_hls, 0) == 1) {
                    z16 = true;
                }
            }
            m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "useThumbPlayerInXWebPlayHls, " + z16, null);
            if (z16) {
                return (m71.a) dVar.invoke();
            }
        } else if (!kotlin.jvm.internal.o.b("chunked", dataSource.f210205b)) {
            return (m71.a) dVar.invoke();
        }
        return null;
    }
}
