package kx0;

import com.tencent.mars.comm.PlatformComm;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.v0;
import e81.j;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import tq4.lf;
import v51.b;
import vn.q;
import wq4.uz5;
import wq4.xz5;
import wq4.yz5;

/* loaded from: classes11.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f294444d;

    /* renamed from: e, reason: collision with root package name */
    public final g f294445e;

    /* renamed from: f, reason: collision with root package name */
    public final int f294446f;

    /* renamed from: g, reason: collision with root package name */
    public final int f294447g;

    /* renamed from: h, reason: collision with root package name */
    public final int f294448h;

    /* renamed from: i, reason: collision with root package name */
    public final int f294449i;

    /* renamed from: m, reason: collision with root package name */
    public final uz5 f294450m;

    /* renamed from: n, reason: collision with root package name */
    public final uz5 f294451n;

    /* renamed from: o, reason: collision with root package name */
    public u0 f294452o;

    /* renamed from: p, reason: collision with root package name */
    public final String f294453p;

    public a(g gVar, int i16, int i17, int i18, int i19, uz5 uz5Var, uz5 uz5Var2, String str) {
        this.f294444d = null;
        this.f294445e = gVar;
        this.f294446f = i16;
        this.f294447g = i17;
        this.f294448h = i18;
        this.f294449i = i19;
        this.f294450m = uz5Var;
        this.f294451n = uz5Var2;
        this.f294453p = str;
        l lVar = new l();
        lVar.f66574a = new xz5();
        lVar.f66575b = new yz5();
        lVar.f66577d = b.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/speedtestreport";
        lVar.f66578e = 996;
        lVar.f66579f = 1000000996;
        lVar.f66585l = 0;
        lVar.f66587n = null;
        this.f294444d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) throws SocketException {
        this.f294452o = u0Var;
        o oVar = this.f294444d;
        xz5 xz5Var = (xz5) oVar.f66620a.f66594a;
        xz5Var.f414767d = this.f294445e;
        xz5Var.f414771h = this.f294446f;
        xz5Var.f414772i = this.f294447g;
        xz5Var.f414773m = this.f294448h;
        xz5Var.f414774n = this.f294449i;
        xz5Var.f414776p = this.f294450m;
        xz5Var.f414775o = this.f294451n;
        if ("dual".equals(this.f294453p)) {
            String str = xz5Var.f414775o.f412118d;
            if ((str == null || str.length() <= 0 || str.contains(".")) ? false : true) {
                uz5 uz5Var = xz5Var.f414776p;
                String string = "";
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (true) {
                            if (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (inetAddressNextElement instanceof Inet6Address) {
                                    string = inetAddressNextElement.getHostAddress().toString();
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                uz5Var.f412118d = string;
                String str2 = xz5Var.f414776p.f412118d;
            }
        }
        int netInfo = PlatformComm.C2Java.getNetInfo();
        if (netInfo == -1) {
            xz5Var.f414768e = "NONET";
        } else if (netInfo == 1) {
            xz5Var.f414768e = "WIFI";
            xz5Var.f414769f = v0.f182545a.e(false);
        } else if (netInfo != 2) {
            xz5Var.f414768e = "NONET";
        } else {
            int statisticsNetType = PlatformComm.C2Java.getStatisticsNetType();
            if (statisticsNetType == 2) {
                xz5Var.f414768e = "EDGE";
            } else if (statisticsNetType == 3) {
                xz5Var.f414768e = "2G";
            } else if (statisticsNetType == 4) {
                xz5Var.f414768e = "3G";
            } else if (statisticsNetType != 5) {
                xz5Var.f414768e = "EDGE";
            } else {
                xz5Var.f414768e = "4G";
            }
            PlatformComm.SIMInfo curSIMInfo = PlatformComm.C2Java.getCurSIMInfo();
            if (curSIMInfo != null) {
                xz5Var.f414769f = curSIMInfo.ispCode;
            } else {
                xz5Var.f414769f = "unknown_netinfo";
            }
        }
        xz5Var.f414770g = "device info:" + lf.f366621b + " " + lf.f366622c + " " + lf.f366624e + " " + q.f384897f;
        xz5Var.f414767d.toString();
        int length = xz5Var.f414767d.f181696a.length;
        xz5Var.computeSize();
        uz5 uz5Var2 = xz5Var.f414776p;
        String str3 = uz5Var2.f412118d;
        int i16 = uz5Var2.f412119e;
        uz5 uz5Var3 = xz5Var.f414775o;
        String str4 = uz5Var3.f412118d;
        int i17 = uz5Var3.f412119e;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return b.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i18 == 0 && i17 == 0) {
            g0.INSTANCE.y(j.CTRL_INDEX, 26);
        } else {
            g0.INSTANCE.y(j.CTRL_INDEX, 27);
        }
        this.f294452o.onSceneEnd(i17, i18, str, this);
    }
}
