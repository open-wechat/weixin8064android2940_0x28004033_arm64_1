package a81;

import com.tencent.mars.comm.AndroidCertVerifyResult;
import com.tencent.mars.comm.X509Util;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import u51.o;

/* loaded from: classes8.dex */
public class d implements com.tencent.websocket.a {

    /* renamed from: a */
    public final /* synthetic */ f f1554a;

    public d(f fVar) {
        this.f1554a = fVar;
    }

    @Override // com.tencent.websocket.a
    public void a(String str, int i16, byte[] bArr, boolean z16) {
        f fVar = this.f1554a;
        if (z16) {
            try {
                ((o) ((a) fVar.f1571r).f1544c).d(new String(bArr, ProtocolPackage.ServerEncoding));
                return;
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.AppBrandWcWssSocket", e16, "onmessage unsupport encoding UnsupportedEncodingException", new Object[0]);
                return;
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        a aVar = (a) fVar.f1571r;
        if (byteBufferWrap != null) {
            aVar.getClass();
            byteBufferWrap.capacity();
        }
        ((o) aVar.f1544c).e(byteBufferWrap);
    }

    @Override // com.tencent.websocket.a
    public void b(String str, int i16, String[] strArr, String[] strArr2) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "onHandShake group:%s, wssId:%s", str, Integer.valueOf(i16));
        f fVar = this.f1554a;
        od1.e eVarF = f.f(fVar, 1, strArr, strArr2);
        a aVar = (a) fVar.f1571r;
        aVar.getClass();
        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "onWebsocketHandshakeSentAsClient", null);
        ((o) aVar.f1544c).g((od1.a) eVarF);
    }

    @Override // com.tencent.websocket.a
    public void c(String str, int i16, boolean z16, String[] strArr, String[] strArr2, int i17, String str2, String[] strArr3, String[] strArr4) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "onOpen group:%s,isSuc:%s, msg:%s, code:%s, wssId:%s", str, Boolean.valueOf(z16), str2, Integer.valueOf(i17), Integer.valueOf(i16));
        f fVar = this.f1554a;
        if (!z16) {
            ((a) fVar.f1571r).a("onOpen fail code:" + i17 + ", msg:" + str2);
            return;
        }
        fVar.f1573t = e.OPEN;
        od1.e eVarF = f.f(fVar, 2, strArr, strArr2);
        fVar.getClass();
        HashMap map = new HashMap();
        if (strArr3 == null || strArr4 == null) {
            m2.s("MicroMsg.AppBrandWcWssSocket", "buildProfileMap profileKey args is null", null);
        } else if (strArr3.length == strArr4.length) {
            for (int i18 = 0; i18 < strArr3.length; i18++) {
                map.put(strArr3[i18], strArr4[i18]);
            }
        } else {
            m2.s("MicroMsg.AppBrandWcWssSocket", "buildProfileMap profileKey != profileValue profileKey.length:%d,profileValue.length:%d", Integer.valueOf(strArr3.length), Integer.valueOf(strArr4.length));
        }
        a aVar = (a) fVar.f1571r;
        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "onSocketOpen taskId=%s", aVar.f1542a);
        aVar.f1546e.i(aVar.f1543b);
        ((o) aVar.f1544c).f((od1.g) eVarF, map);
    }

    @Override // com.tencent.websocket.a
    public void d(String str, int i16, int i17, String str2) {
        m2.j("MicroMsg.AppBrandWcWssSocket", "onClose group:%s,id:%s, reason:%s, code:%s", str, Integer.valueOf(i16), str2, Integer.valueOf(i17));
        e eVar = e.CLOSED;
        f fVar = this.f1554a;
        fVar.f1573t = eVar;
        a aVar = (a) fVar.f1571r;
        m2.j("MicroMsg.AppBrandNetworkWcWssSocket", "onSocketClose url is %s ,state: closed ,reason: %s, errCode = %d,taskId=%s", aVar.f1545d, str2, Integer.valueOf(i17), aVar.f1542a);
        c cVar = aVar.f1546e;
        k kVar = aVar.f1543b;
        cVar.i(kVar);
        cVar.h(kVar);
        h hVar = aVar.f1544c;
        if (i17 != -1) {
            ((o) hVar).a(i17, str2);
            return;
        }
        if (w4.s(a3.f181960a)) {
            ((o) hVar).c(x8.K0(str2) ? "abnormal closure" : str2);
        } else {
            ((o) hVar).c("network is down");
        }
        ((o) hVar).a(1006, str2);
    }

    @Override // com.tencent.websocket.a
    public int doCertificateVerify(String str, byte[][] bArr) {
        f fVar = this.f1554a;
        m2.j("MicroMsg.AppBrandWcWssSocket", "certifivate verify for " + str, null);
        try {
            AndroidCertVerifyResult androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "RSA", str, 1, fVar.f1574u);
            m2.j("MicroMsg.AppBrandWcWssSocket", "host %s rsa verify result %d, isknownroots %b, ishostmatched %b", str, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByHostMatched()));
            if (androidCertVerifyResultVerifyServerCertificates.getStatus() != 0) {
                androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "ECDSA", str, 1, fVar.f1574u);
                m2.j("MicroMsg.AppBrandWcWssSocket", "host %s ecdsa verify result %d, isknownroots %b, ishostmatched %b", str, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByHostMatched()));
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
            m2.n("MicroMsg.AppBrandWcWssSocket", e16, "doCertificateVerify Exception", new Object[0]);
            return -1;
        }
    }
}
