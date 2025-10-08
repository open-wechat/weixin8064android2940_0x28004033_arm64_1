package xe1;

import com.tencent.mm.plugin.appbrand.jsapi.auth.v1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import kotlin.jvm.internal.q;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g f422842d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = (XWalkEnvironment.o() && XWalkEnvironment.f(v1.CTRL_INDEX)) && WebView.K0();
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "xwebSupportInputSameLayer: " + z16, null);
        return Boolean.valueOf(z16);
    }
}
