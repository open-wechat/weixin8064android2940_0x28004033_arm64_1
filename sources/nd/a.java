package nd;

import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.xd;
import com.tencent.mm.plugin.appbrand.ui.yc;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public class a extends xd {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppBrandRuntime rt5) {
        super(rt5);
        o.g(rt5, "rt");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.xd, com.tencent.mm.plugin.appbrand.ui.zc
    public yc G3() {
        yc ycVarG3 = super.G3();
        return new yc(ycVarG3.f85126a, ycVarG3.f85127b + a(b(), R.dimen.f36863ml), a(b(), R.dimen.f36832ls) + a(b(), R.dimen.f36862mk), ycVarG3.f85129d);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.xd, com.tencent.mm.plugin.appbrand.ui.zc
    public int h3(t8 service) {
        o.g(service, "service");
        int iH3 = super.h3(service);
        if (iH3 > 0) {
            return iH3;
        }
        Rect safeAreaInsets = service.C.getSafeAreaInsets();
        return Math.max(iH3, safeAreaInsets != null ? safeAreaInsets.top : 0);
    }
}
