package dy0;

import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class h extends e {

    /* renamed from: o */
    public final ey0.d f217006o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ey0.d loadConfig) {
        super(loadConfig);
        o.g(loadConfig, "loadConfig");
        this.f217006o = loadConfig;
    }

    @Override // dy0.e
    public void e(c result) {
        l lVar;
        o.g(result, "result");
        m2.j("RfxPAGLoadTask", " result:" + result, null);
        boolean z16 = result instanceof b;
        ey0.d dVar = this.f217006o;
        if (z16) {
            RfxPagFile rfxPagFileLoad = RfxPagFile.Load(((b) result).f216993a);
            l lVar2 = dVar.f224509d;
            if (lVar2 != null) {
                lVar2.invoke(rfxPagFileLoad);
            }
        } else if ((result instanceof a) && (lVar = dVar.f224509d) != null) {
            lVar.invoke(null);
        }
        dVar.f224509d = null;
    }
}
