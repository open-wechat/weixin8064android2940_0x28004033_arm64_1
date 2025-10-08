package sl5;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import pl5.o0;
import pl5.q;
import pl5.r;
import pl5.u;
import pl5.v;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f357270a;

    /* renamed from: b, reason: collision with root package name */
    public int f357271b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f357272c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f357273d;

    public b(List list) {
        this.f357270a = list;
    }

    public v a(SSLSocket sSLSocket) throws UnknownServiceException {
        v vVar;
        boolean z16;
        int i16 = this.f357271b;
        List list = this.f357270a;
        int size = list.size();
        while (true) {
            if (i16 >= size) {
                vVar = null;
                break;
            }
            vVar = (v) list.get(i16);
            if (vVar.a(sSLSocket)) {
                this.f357271b = i16 + 1;
                break;
            }
            i16++;
        }
        if (vVar == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f357273d + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i17 = this.f357271b;
        while (true) {
            if (i17 >= list.size()) {
                z16 = false;
                break;
            }
            if (((v) list.get(i17)).a(sSLSocket)) {
                z16 = true;
                break;
            }
            i17++;
        }
        this.f357272c = z16;
        ql5.a aVar = ql5.a.f338032a;
        boolean z17 = this.f357273d;
        ((o0) aVar).getClass();
        String[] strArr = vVar.f328637c;
        String[] strArrN = strArr != null ? ql5.e.n(r.f328582b, sSLSocket.getEnabledCipherSuites(), strArr) : sSLSocket.getEnabledCipherSuites();
        String[] strArr2 = vVar.f328638d;
        String[] strArrN2 = strArr2 != null ? ql5.e.n(ql5.e.f338041f, sSLSocket.getEnabledProtocols(), strArr2) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Comparator comparator = r.f328582b;
        byte[] bArr = ql5.e.f338036a;
        int length = supportedCipherSuites.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length) {
                i18 = -1;
                break;
            }
            if (((q) comparator).compare(supportedCipherSuites[i18], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i18++;
        }
        if (z17 && i18 != -1) {
            String str = supportedCipherSuites[i18];
            int length2 = strArrN.length + 1;
            String[] strArr3 = new String[length2];
            System.arraycopy(strArrN, 0, strArr3, 0, strArrN.length);
            strArr3[length2 - 1] = str;
            strArrN = strArr3;
        }
        u uVar = new u(vVar);
        uVar.a(strArrN);
        uVar.c(strArrN2);
        v vVar2 = new v(uVar);
        String[] strArr4 = vVar2.f328638d;
        if (strArr4 != null) {
            sSLSocket.setEnabledProtocols(strArr4);
        }
        String[] strArr5 = vVar2.f328637c;
        if (strArr5 != null) {
            sSLSocket.setEnabledCipherSuites(strArr5);
        }
        return vVar;
    }
}
