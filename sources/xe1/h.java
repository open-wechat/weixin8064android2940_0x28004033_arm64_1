package xe1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import kotlin.jvm.internal.q;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f422843d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = (XWalkEnvironment.o() && XWalkEnvironment.f(1012)) && WebView.K0();
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", "xwebSupportTextAreaSameLayer: " + z16, null);
        return Boolean.valueOf(z16);
    }
}
