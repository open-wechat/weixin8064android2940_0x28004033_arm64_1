package xe1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z2;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f422844d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = z2.m() && WebView.K0();
        StringBuilder sb6 = new StringBuilder("useXWebCamera: abtest[");
        n nVar = n.f422849a;
        sb6.append(nVar.a());
        sb6.append("], isXWeb[");
        sb6.append(WebView.K0());
        sb6.append("], supper[");
        sb6.append(z16);
        sb6.append(']');
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", sb6.toString(), null);
        return Boolean.valueOf(z16 && nVar.a());
    }
}
