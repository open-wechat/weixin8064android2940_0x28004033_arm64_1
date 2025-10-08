package dt;

import android.widget.ImageView;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f215893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str) {
        super(1);
        this.f215893d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws NoSuchAlgorithmException {
        ImageView it = (ImageView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        pe0.k kVar = new pe0.k(it.getWidth(), it.getHeight());
        kVar.f326714d = 0.5f;
        Charset charset = wk5.c.f393260a;
        String str = this.f215893d;
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strD = yj.k.d(bytes);
        if (strD == null) {
            strD = String.valueOf(str.hashCode());
        }
        iu0.a aVar = new iu0.a(strD);
        aVar.c(str);
        String strAa = ((wv.h) ((pe0.k0) bv4.n0.c(pe0.k0.class))).aa(kVar, aVar);
        bv4.m mVarC = bv4.n0.c(pe0.n0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ct4.z zVarBb = pe0.n0.bb((pe0.n0) mVarC, strAa, kVar, it, null, 8, null);
        zVarBb.l("KeyCdnParams", aVar);
        pe0.j.b(((wv.h) ((pe0.k0) bv4.n0.c(pe0.k0.class))).da(), zVarBb, null, 2, null);
        return oh5.f0.f319900a;
    }
}
