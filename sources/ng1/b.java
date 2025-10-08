package ng1;

import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.k3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f311050d;

    /* renamed from: e */
    public final /* synthetic */ List f311051e;

    /* renamed from: f */
    public final /* synthetic */ f f311052f;

    public b(f fVar, int i16, List list) {
        this.f311052f = fVar;
        this.f311050d = i16;
        this.f311051e = list;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        String ip5 = null;
        List<k3> list = this.f311051e;
        f fVar = this.f311052f;
        int i16 = this.f311050d;
        if (i16 == 0) {
            int iIntValue = ((Integer) ((k3) list.get(0)).f241511e.getFirst()).intValue();
            fVar.getClass();
            int i17 = ((iIntValue >> 8) & 255) | ((iIntValue & 255) << 8);
            m2.j("MicroMsg.BakOldJavaEngine", "doListen port:%d", Integer.valueOf(i17));
            fVar.f311082b = null;
            try {
                try {
                    m2.j("MicroMsg.BakOldJavaEngine", "ip:" + InetAddress.getLocalHost().getHostAddress(), null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.BakOldJavaEngine", e16, "getHostAddress", new Object[0]);
                }
                m2.j("MicroMsg.BakOldJavaEngine", "before init ", null);
                fVar.f311082b = new ServerSocket(i17);
                m2.j("MicroMsg.BakOldJavaEngine", "before accept server:  " + fVar.f311082b.toString(), null);
                Socket socketAccept = fVar.f311082b.accept();
                fVar.f311083c = socketAccept;
                socketAccept.setKeepAlive(true);
                m2.j("MicroMsg.BakOldJavaEngine", "after accept client:  " + fVar.f311083c.toString(), null);
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(fVar.f311083c.getInputStream()));
                fVar.f311086f = new DataOutputStream(new BufferedOutputStream(fVar.f311083c.getOutputStream()));
                fVar.f311081a = Boolean.FALSE;
                fVar.d(true, 0, 10001, null);
                while (!fVar.f311081a.booleanValue()) {
                    fVar.f(dataInputStream);
                }
                return;
            } catch (IOException e17) {
                m2.e("MicroMsg.BakOldJavaEngine", "doListen %s", e17);
                fVar.e();
                fVar.d(true, 0, 10005, ("doListenErr " + e17).getBytes());
                return;
            }
        }
        if (i16 != 1) {
            return;
        }
        WifiManager wifiManager = (WifiManager) a3.f181960a.getSystemService("wifi");
        int iG = v0.f182545a.g(false);
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        if (dhcpInfo == null) {
            return;
        }
        int i18 = dhcpInfo.netmask;
        String str = (iG & 255) + "." + ((iG >> 8) & 255) + "." + ((iG >> 16) & 255) + "." + ((iG >> 24) & 255);
        m2.e("MicroMsg.BakOldJavaEngine", "localip:%s, mask:%d", str, Integer.valueOf(i18));
        int iIntValue2 = 0;
        for (k3 k3Var : list) {
            m2.j("MicroMsg.BakOldJavaEngine", "try ip:%s", k3Var.getIp());
            if (k3Var.getIp() != null) {
                String[] strArrSplit = k3Var.getIp().split("\\.");
                if (strArrSplit.length < 4) {
                    continue;
                } else {
                    int iC = rj.u.c(new byte[]{(byte) (x8.O(strArrSplit[0], 0) & 255), (byte) (x8.O(strArrSplit[1], 0) & 255), (byte) (x8.O(strArrSplit[2], 0) & 255), (byte) (x8.O(strArrSplit[3], 0) & 255)});
                    int i19 = i18 & iC;
                    int i26 = i18 & iG;
                    LinkedList linkedList = k3Var.f241511e;
                    if (i19 == i26) {
                        f.c(fVar, k3Var.getIp(), ((Integer) linkedList.getFirst()).intValue());
                        return;
                    } else if ((iC & 65535) == (65535 & iG)) {
                        ip5 = k3Var.getIp();
                        iIntValue2 = ((Integer) linkedList.getFirst()).intValue();
                    }
                }
            }
        }
        if (ip5 != null) {
            m2.s("MicroMsg.BakOldJavaEngine", "try to connect to secondary:%s, port:%d", ip5, Integer.valueOf(iIntValue2));
            f.c(fVar, ip5, iIntValue2);
        } else {
            fVar.d(true, 0, 10009, String.format("not match ip mask:%d, localip:%s", Integer.valueOf(i18), str).getBytes());
            m2.e("MicroMsg.BakOldJavaEngine", "not match ip mask:%d, localip:%s", Integer.valueOf(i18), str);
        }
    }
}
