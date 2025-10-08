package xe1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f422845d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_wxa_use_xweb_input, 0) == 1;
        StringBuilder sb6 = new StringBuilder("useXWebInput: abtest[");
        sb6.append(z16);
        sb6.append("], isXWeb[");
        sb6.append(WebView.K0());
        sb6.append("], supper[");
        n nVar = n.f422849a;
        sb6.append(nVar.b());
        sb6.append(']');
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", sb6.toString(), null);
        return Boolean.valueOf(z16 && nVar.b());
    }
}
