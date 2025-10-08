package a90;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.ReportCCDataByFinderEvent;
import com.tencent.mm.autogen.events.ReportCCDataByPayEvent;
import com.tencent.mm.autogen.events.ReportSensorDataEvent;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.j3;
import com.tencent.mm.network.AccInfo;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.u2;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.fr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.zip.Deflater;
import vn.w0;
import wq4.f10;
import wq4.hs6;
import wq4.id5;
import wq4.jd5;
import wq4.nh5;
import wq4.te5;
import wq4.ue5;
import wq4.vk4;
import wq4.wk4;

@cv4.b(dependencies = {xc3.j.class})
/* loaded from: classes11.dex */
public class p0 extends bv4.w implements yo3.k {

    /* renamed from: g */
    public static final q3 f1732g = new q3("SIRIWorker");

    /* renamed from: d */
    public final CameraStatus f1733d = new CameraStatus();

    /* renamed from: e */
    public final AudioModeStatus f1734e = new AudioModeStatus();

    /* renamed from: f */
    public long f1735f = 0;

    @Override // yo3.k
    public void Ac() {
        new ReportCCDataByPayEvent().e();
    }

    @Override // yo3.k
    public void K9(String str) {
        f1732g.post(new u(this, str));
    }

    @Override // yo3.k
    public void Oa(int i16, String str, boolean z16) {
        f1732g.post(new w(this, str, z16, i16));
    }

    @Override // yo3.k
    public void Oc(String str, byte[] bArr) {
        if (x8.K0(str) || x8.M0(bArr)) {
            return;
        }
        ReportSensorDataEvent reportSensorDataEvent = new ReportSensorDataEvent();
        fr frVar = reportSensorDataEvent.f52036g;
        frVar.f212859a = bArr;
        frVar.f212860b = str;
        reportSensorDataEvent.e();
    }

    @Override // yo3.k
    public void S9(int i16, int i17, boolean z16) {
        byte[] bArrE = com.tencent.mm.normsg.j.e(i17);
        byte[] bArrN8 = xc3.r.INSTANCE.N8();
        if (bArrE == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[-] data is null.", null);
            return;
        }
        try {
            hs6 hs6Var = new hs6();
            if (bArrN8 != null) {
                f10 f10Var = new f10();
                f10Var.f398690d = new com.tencent.mm.protobuf.g("".getBytes());
                f10Var.f398691e = 1;
                f10Var.f398692f = new com.tencent.mm.protobuf.g(bArrN8);
                f10Var.f398694h = 2;
                f10Var.f398693g = System.currentTimeMillis() / 1000;
                f10Var.f398695i = 0;
                byte[] byteArray = f10Var.toByteArray();
                String.format("[debug] tur ccd data len = %d", Integer.valueOf(byteArray.length));
                nh5 nh5Var = new nh5();
                nh5Var.d(byteArray);
                hs6Var.f401010i = nh5Var;
            } else {
                String.format("[debug] tur ccd data is null ", new Object[0]);
            }
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(bArrE);
            hs6Var.f401007f = nh5Var2;
            String.format("[debug] ccd data len = %d", Integer.valueOf(bArrE.length));
            da(i16, hs6Var.toByteArray(), z16);
        } catch (Throwable unused) {
        }
        m2.j("MicroMsg.SecInfoReporterImpl", "[+] report through cgi, type: sec, ctx: %s", Integer.valueOf(i16));
    }

    @Override // yo3.k
    public void T2(int i16, ArrayList arrayList, int i17) {
        f1732g.post(new j0(this, arrayList, i16, i17));
    }

    @Override // yo3.k
    public void Tb(String str, byte[] bArr) {
        if (x8.K0(str) || x8.M0(bArr)) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[-] behaviorID or data is null.", null);
            return;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(str.getBytes());
            hs6Var.f401012n = nh5Var;
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(bArr);
            hs6Var.f401013o = nh5Var2;
            da(540999687, hs6Var.toByteArray(), false);
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report sensor scene info through cgi, len: %d, type: sec", Integer.valueOf(bArr.length));
        } catch (Throwable unused) {
        }
    }

    @Override // yo3.k
    public void Tc(byte[] bArr) {
        if (bArr == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "data is null.", null);
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = xc3.r.INSTANCE.r6("P\u001f\u001a\u0013V\u001a\u0010\u0018X\u0019\u001c\u0011\u0001\u001f\u001c\u001d\bA\u000f\u0003\u0005G\u001b\u0003\u0017\u000b\u0017\u0016\u0014\u0005\u000371:29<1");
        lVar.f66577d = 8108;
        lVar.f66574a = new te5();
        lVar.f66575b = new ue5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        te5 te5Var = (te5) oVarA.f66620a.f66594a;
        te5Var.f410721d = 2;
        te5Var.f410722e = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        ql3.f.INSTANCE.idkeyStat(416L, 3L, 1L, false);
        c3.f(oVarA, new j3(new b0(this)), c3.f66499c, true);
    }

    @Override // yo3.k
    public void U6(byte[] bArr) {
        f1732g.post(new i0(this, bArr));
    }

    @Override // yo3.k
    public void We(int i16) {
        byte[] bArrE = com.tencent.mm.normsg.j.e(560);
        if (bArrE == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[-] data is null.", null);
            return;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrE);
            hs6Var.f401007f = nh5Var;
            String.format("[debug] ccd data len = %d ctx=%d in finder", Integer.valueOf(bArrE.length), Integer.valueOf(i16));
            da(i16, hs6Var.toByteArray(), false);
        } catch (Throwable unused) {
        }
        m2.j("MicroMsg.SecInfoReporterImpl", "[+] report finder through cgi, type: sec", null);
    }

    @Override // yo3.k
    public void Xa(Intent intent) {
        f1732g.post(new z(this, intent));
    }

    @Override // yo3.k
    public void Xc(String str) {
        f1732g.post(new e0(this, str));
    }

    @Override // yo3.k
    public void Z6(int i16, AudioModeStatus audioModeStatus) {
        f1732g.post(new g0(this, audioModeStatus, i16));
    }

    @Override // yo3.k
    public void Za(String str, long j16, String str2, int i16) {
        try {
            f1732g.post(new c0(this, str, j16, str2, i16));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "post report cssi task error: %s", th6.toString());
        }
    }

    @Override // yo3.k
    public void Zf(int i16, int i17) {
        if (i17 != 0) {
            boolean zC = m0.c(i17, 86400000L, 1);
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] isTimeToReport called, res: %s", Boolean.valueOf(zC));
            if (!zC) {
                return;
            }
        }
        ReportCCDataByFinderEvent reportCCDataByFinderEvent = new ReportCCDataByFinderEvent();
        reportCCDataByFinderEvent.f52029g.f214673a = i16;
        reportCCDataByFinderEvent.e();
    }

    @Override // yo3.k
    public void a(int i16, String str, long j16, int i17, String str2) {
        AccInfo accInfo;
        try {
            g1 g1VarC = u2.c();
            if (g1VarC != null && (accInfo = g1VarC.f67861n) != null && accInfo.isLogin()) {
                if (str == null) {
                    str = "";
                }
                byte[] bArrB = xc3.r.INSTANCE.b(i16, str, j16, i17, str2);
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrB);
                hs6Var.f401019u = nh5Var;
                da(540999709, hs6Var.toByteArray(), false);
                m2.j("MicroMsg.SecInfoReporterImpl", "[+] report sre suc", null);
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report sre error, msg:" + th6, null);
        }
    }

    public final byte[] aa(byte[] bArr, int i16, int i17) throws IOException {
        if (bArr == null) {
            throw new IllegalArgumentException("dataIn is null.");
        }
        Deflater deflater = new Deflater();
        deflater.setLevel(9);
        deflater.setInput(bArr, i16, i17);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i17);
        deflater.finish();
        byte[] bArr2 = new byte[4096];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e16) {
            m2.n("MicroMsg.SecInfoReporterImpl", e16, "exception when compressing dump maps", new Object[0]);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // yo3.k
    public boolean b5(int i16, long j16) {
        boolean z16;
        synchronized (this) {
            StringBuilder sbReverse = new StringBuilder("gsmron").reverse();
            sbReverse.append(new StringBuilder("atadtsurt_").reverse().toString());
            r4 r4VarH = r4.H(sbReverse.toString());
            long j17 = r4VarH.getLong(String.format("%s", Integer.valueOf(i16)), 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (j17 == 0 || jCurrentTimeMillis < j17) {
                r4VarH.putLong(String.format("%s", Integer.valueOf(i16)), jCurrentTimeMillis);
                if (j17 == 0) {
                    z16 = true;
                }
                z16 = false;
            } else {
                if (jCurrentTimeMillis - j17 > j16) {
                    r4VarH.putLong(String.format("%s", Integer.valueOf(i16)), jCurrentTimeMillis);
                    z16 = true;
                }
                z16 = false;
            }
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] isTimeToReport2 called, res: %s", Boolean.valueOf(z16));
        }
        return z16;
    }

    @Override // yo3.k
    public void b9(int i16) {
        f1732g.post(new k0(this, i16));
    }

    @Override // yo3.k
    public void bh() {
        f1732g.post(new h0(this));
    }

    public void da(int i16, byte[] bArr, boolean z16) {
        if (bArr == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "data is null.", null);
            return;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = xc3.r.INSTANCE.r6("Q\u001e\u001b\u0012W\u001b\u0011\u0019Y\u0018\u001d\u0010\u0000\u001e\u001d\u001c\t@\u000e\u0002\u0004F\u001a\u0002\u0016\n\u0016\u0017\u0001\r\t:0)?3?:3");
        lVar.f66577d = 771;
        lVar.f66574a = new id5();
        lVar.f66575b = new jd5();
        lVar.f66589p = z16;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        id5 id5Var = (id5) oVarA.f66620a.f66594a;
        id5Var.f401496e = i16;
        id5Var.f401495d = new com.tencent.mm.protobuf.g("".getBytes());
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        id5Var.f401497f = nh5Var;
        ql3.f.INSTANCE.idkeyStat(416L, 0L, 1L, false);
        c3.f(oVarA, new j3(new a0(this, i16)), c3.f66499c, true);
    }

    @Override // yo3.k
    public void id(Intent intent, String str) {
        f1732g.post(new f0(this, intent, str));
    }

    @Override // yo3.k
    public void l2(byte[] bArr) {
        if (x8.M0(bArr)) {
            m2.s("MicroMsg.SecInfoReporterImpl", "[-] turingOwnerData is null.", null);
            return;
        }
        try {
            f10 f10Var = new f10();
            f10Var.f398690d = new com.tencent.mm.protobuf.g("".getBytes());
            f10Var.f398691e = 1;
            f10Var.f398692f = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
            f10Var.f398694h = 2;
            f10Var.f398693g = System.currentTimeMillis() / 1000;
            f10Var.f398695i = 0;
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(f10Var.toByteArray());
            hs6Var.f401014p = nh5Var;
            da(0, hs6Var.toByteArray(), false);
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report turing owner through cgi, len: %d, type: sec", Integer.valueOf(bArr.length));
        } catch (Throwable unused) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[-] report turing owner error", null);
        }
    }

    @Override // yo3.k
    public void l3() {
        byte[] bArrE = com.tencent.mm.normsg.j.e(32);
        if (bArrE == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[-] data is null.", null);
            return;
        }
        try {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrE);
            hs6Var.f401007f = nh5Var;
            String.format("[debug] ccd data len = %d in yap", Integer.valueOf(bArrE.length));
            da(540999683, hs6Var.toByteArray(), false);
        } catch (Throwable unused) {
        }
        m2.j("MicroMsg.SecInfoReporterImpl", "[+] report yap through cgi, type: sec", null);
    }

    @Override // yo3.k
    public void m6(int i16, String str, xc3.q qVar) {
        f1732g.post(new x(this, qVar, str, i16));
    }

    @Override // yo3.k
    public void me(int i16) {
        String[] strArrSplit;
        wq4.i0 i0Var = new wq4.i0();
        i0Var.f401207d = Build.MANUFACTURER;
        i0Var.f401208e = w0.m();
        i0Var.f401209f = Build.VERSION.RELEASE;
        i0Var.f401210g = Build.VERSION.INCREMENTAL;
        i0Var.f401211h = Build.DISPLAY;
        if (i16 == -2147483646) {
            i0Var.f401212i = Build.FINGERPRINT;
            String strWa = xc3.r.INSTANCE.wa(false);
            if (!TextUtils.isEmpty(strWa) && (strArrSplit = strWa.split(",")) != null) {
                for (String str : strArrSplit) {
                    i0Var.f401213m.add(str);
                }
            }
        }
        try {
            byte[] byteArray = i0Var.toByteArray();
            f10 f10Var = new f10();
            f10Var.f398690d = new com.tencent.mm.protobuf.g("".getBytes());
            f10Var.f398691e = 1;
            byte[] bArrAa = aa(byteArray, 0, byteArray.length);
            if (bArrAa == null) {
                f10Var.f398692f = new com.tencent.mm.protobuf.g("compress data failed".getBytes());
                f10Var.f398694h = 1;
                f10Var.f398693g = System.currentTimeMillis() / 1000;
                f10Var.f398695i = 1;
            } else {
                if (bArrAa.length > 5120) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(633L, 4L, 1L, false);
                }
                f10Var.f398692f = new com.tencent.mm.protobuf.g(bArrAa, 0, bArrAa.length);
                f10Var.f398694h = 4;
                f10Var.f398693g = System.currentTimeMillis() / 1000;
                f10Var.f398695i = 0;
            }
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(f10Var.toByteArray());
            hs6Var.f401009h = nh5Var;
            byte[] byteArray2 = hs6Var.toByteArray();
            String.format("[debug] report di info msg: len = %d \n", Integer.valueOf(byteArray2.length));
            da(i16, byteArray2, false);
        } catch (Throwable unused) {
        }
    }

    @Override // yo3.k
    public boolean ne(int i16, long j16) {
        boolean z16;
        vk4 vk4Var = m0.f1729a;
        synchronized (m0.class) {
            z16 = false;
            if (j16 <= 0) {
                m2.s("MicroMsg.SecInfoReporterImpl", "bad interval: %s", Long.valueOf(j16));
            } else {
                if (m0.f1729a == null) {
                    m0.d();
                }
                wk4 wk4VarA = m0.a(i16);
                if (wk4VarA == null) {
                    wk4VarA = new wk4();
                    wk4VarA.f413513d = i16;
                    wk4VarA.f413514e = 0L;
                    m0.f1729a.f412595d.add(wk4VarA);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j17 = wk4VarA.f413514e;
                if (jCurrentTimeMillis < j17 || jCurrentTimeMillis - j17 > j16) {
                    wk4VarA.f413514e = jCurrentTimeMillis;
                    wk4VarA.f413515f = 1;
                    m0.g();
                    z16 = true;
                }
            }
        }
        m2.j("MicroMsg.SecInfoReporterImpl", "[+] isTimeToReportForRoutine called, res: %s, cycleTag:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
        return z16;
    }

    @Override // yo3.k
    public void s3(int i16) {
        f1732g.post(new y(this, i16));
    }

    @Override // yo3.k
    public void ub() {
        f1732g.post(new v(this));
    }

    @Override // yo3.k
    public void y6(int i16, int i17) {
        S9(i16, i17, false);
    }
}
