package dy0;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import org.libpag.PAGFile;

/* loaded from: classes9.dex */
public final class f extends e {

    /* renamed from: o */
    public final ey0.a f217003o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ey0.a loadConfig) {
        super(loadConfig);
        o.g(loadConfig, "loadConfig");
        this.f217003o = loadConfig;
    }

    @Override // dy0.e
    public void e(c result) {
        l lVar;
        o.g(result, "result");
        m2.j("PAGLoadTask", " result:" + result, null);
        boolean z16 = result instanceof b;
        ey0.a aVar = this.f217003o;
        if (z16) {
            PAGFile pAGFileLoad = PAGFile.Load(((b) result).f216993a);
            l lVar2 = aVar.f224503d;
            if (lVar2 != null) {
                lVar2.invoke(pAGFileLoad);
            }
        } else if ((result instanceof a) && (lVar = aVar.f224503d) != null) {
            lVar.invoke(null);
        }
        aVar.f224503d = null;
    }
}
