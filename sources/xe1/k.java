package xe1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f422846d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("useXWebTextArea: abtest[true], isXWeb[");
        sb6.append(WebView.K0());
        sb6.append("], supper[");
        n nVar = n.f422849a;
        sb6.append(nVar.c());
        sb6.append(']');
        m2.j("MicroMsg.AppBrand.SameLayer.XWebABTests", sb6.toString(), null);
        return Boolean.valueOf(nVar.c());
    }
}
