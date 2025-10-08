package xd;

import com.tencent.mars.comm.AndroidCertVerifyResult;
import com.tencent.mars.comm.MultiNetLinkWaysUtil;
import com.tencent.mars.comm.X509Util;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.websocket.libwcwss.WcwssNative;
import java.lang.ref.WeakReference;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes8.dex */
public class p0 implements WcwssNative.IWcWssWebSocketListener {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f422561a;

    /* renamed from: b */
    public final /* synthetic */ WeakReference f422562b;

    /* renamed from: c */
    public final /* synthetic */ x0 f422563c;

    public p0(x0 x0Var, WeakReference weakReference, WeakReference weakReference2) {
        this.f422563c = x0Var;
        this.f422561a = weakReference;
        this.f422562b = weakReference2;
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssWebSocketListener
    public WcwssNative.IWcWssWebSocketListener.BindAndDnsReturn bindSocketToCellularAndDnsByCellular(int i16, String str) {
        MultiNetLinkWaysUtil.BindAndDnsReturnKt bindAndDnsReturnKtBindSocketToCellularAndDnsByCellular = MultiNetLinkWaysUtil.INSTANCE.instance().bindSocketToCellularAndDnsByCellular(i16, str, a3.f181960a);
        bindAndDnsReturnKtBindSocketToCellularAndDnsByCellular.getHostIpStr();
        WcwssNative.IWcWssWebSocketListener.BindAndDnsReturn bindAndDnsReturn = new WcwssNative.IWcWssWebSocketListener.BindAndDnsReturn();
        bindAndDnsReturn.hostIpStr = bindAndDnsReturnKtBindSocketToCellularAndDnsByCellular.getHostIpStr();
        bindAndDnsReturn.resultCode = bindAndDnsReturnKtBindSocketToCellularAndDnsByCellular.getResultCode();
        return bindAndDnsReturn;
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssWebSocketListener
    public int doCertificateVerify(String str, long j16, String str2, byte[][] bArr) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar;
        x0 x0Var = this.f422563c;
        if ((x0Var.f422587c == null || x0Var.f422588d == null) && (lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) this.f422562b.get()) != null) {
            x0Var.f422587c = (ia1.a) lVar.b(ia1.a.class);
            ia1.a aVar = x0Var.f422587c;
            if (aVar != null) {
                x0Var.f422588d = ia1.j0.q(aVar);
                if (x0Var.f422588d == null) {
                    m2.e("Luggage.WcWssNativeInstallHelper", "MMWcWss doCertificateVerify getTrustManager fail", null);
                }
            } else {
                m2.e("Luggage.WcWssNativeInstallHelper", "MMWcWss doCertificateVerify getConfig fail", null);
            }
        }
        X509TrustManager x509TrustManager = x0Var.f422588d;
        m2.j("Luggage.WcWssNativeInstallHelper", "certifivate verify for " + str2, null);
        try {
            AndroidCertVerifyResult androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "RSA", str2, 1, x509TrustManager);
            m2.j("Luggage.WcWssNativeInstallHelper", "host %s rsa verify result %d, isknownroots %b, ishostmatched %b", str2, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByHostMatched()));
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() != 0) {
                androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "ECDSA", str2, 1, x509TrustManager);
                m2.j("Luggage.WcWssNativeInstallHelper", "host %s ecdsa verify result %d, isknownroots %b, ishostmatched %b", str2, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByHostMatched()));
            }
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() != 0) {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 7L, 1L, false);
            }
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() == 0 && !androidCertVerifyResultVerifyServerCertificates.isIssuedByHostMatched()) {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 8L, 1L, false);
            }
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() == 0 && !androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()) {
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 9L, 1L, false);
            }
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() == 0) {
                return androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot() ? 0 : -1;
            }
            return -1;
        } catch (Exception e16) {
            m2.n("Luggage.WcWssNativeInstallHelper", e16, "doCertificateVerify Exception", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssWebSocketListener
    public void onStateChange(String str, long j16, int i16) {
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) this.f422561a.get()).post(new o0(this, str, j16, i16));
    }
}
