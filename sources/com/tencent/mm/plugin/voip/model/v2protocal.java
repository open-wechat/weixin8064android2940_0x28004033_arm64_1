package com.tencent.mm.plugin.voip.model;

import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.RouteInfo;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import nt0.c8;
import nt0.x7;
import wq4.oq6;
import wq4.vp6;
import wq4.yh4;
import wq4.yp6;
import wq4.zz5;

/* loaded from: classes13.dex */
public class v2protocal {

    /* renamed from: b2 */
    public static int f166765b2;

    /* renamed from: c2 */
    public static final int f166766c2;

    /* renamed from: d2 */
    public static boolean f166767d2;

    /* renamed from: e2 */
    public static boolean f166768e2;

    /* renamed from: f2 */
    public static boolean f166769f2;

    /* renamed from: g2 */
    public static boolean f166770g2;

    /* renamed from: h2 */
    public static int f166771h2;

    /* renamed from: i2 */
    public static boolean f166772i2;

    /* renamed from: j2 */
    public static int f166773j2;

    /* renamed from: k2 */
    public static int f166774k2;

    /* renamed from: l2 */
    public static int f166775l2;

    /* renamed from: m2 */
    public static final int f166776m2;

    /* renamed from: n2 */
    public static g f166777n2;

    /* renamed from: o2 */
    public static f f166778o2;

    /* renamed from: p2 */
    public static Surface f166779p2;

    /* renamed from: q2 */
    public static lm0.c f166780q2;

    /* renamed from: r2 */
    public static SurfaceTexture f166781r2;
    public long C1;
    public final byte[] D1;
    public int E1;
    public int F1;
    public final byte[] G1;
    public final byte[] H1;
    public final byte[] I1;
    public final byte[] J1;
    public final byte[] K1;
    public final byte[] L1;
    public final byte[] M1;
    public final byte[] N1;
    public final byte[] O1;
    public final int[] P1;
    public final l1 Q1;
    public int R1;
    public int S1;
    public final q3 T1;
    public boolean U1;
    public volatile i V1;
    public final int W1;
    public final int X1;
    public final int Y1;
    public final int Z1;

    /* renamed from: a2 */
    public boolean f166786a2;
    public int field_HWEncH;
    public int field_HWEncW;
    int field_audioDuration;
    int field_channelReportLength;
    int field_channelStatLength;
    public int field_connectingStatusKey;
    int field_engine2ndReportLength;
    int field_engine2ndStatLength;
    int field_engineQosStatLength;
    int field_engineVersionStatLength;
    public int[] field_jbmBitratRsSvrParamArray;
    public double[] field_jbmBitratRsSvrParamDoubleArray;
    public int field_jbmParamArraySize;
    public int field_jbmParamDoubleArraySize;
    public int field_localImgHeight;
    public int field_localImgWidth;
    int field_netFlowRecv;
    int field_netFlowSent;
    int field_newEngineExtStatLength;
    int field_newEngineReportLength;
    int field_newEngineStatLength;
    int field_pstnChannelInfoLength;
    int field_pstnEngineInfoLength;
    public int field_realLinkQualityInfoBuffLen;
    public int field_recvVideoLen;
    public int field_relayDataSyncKey;
    public int field_remoteImgHeight;
    public int field_remoteImgLength;
    public int field_remoteImgOrien;
    public int field_remoteImgWidth;
    public int field_sendVideoLen;
    int field_speedTestInfoLength;
    int field_statInfoLength;
    public int field_statusSyncKey;
    int field_videoDuration;

    /* renamed from: a */
    public int f166783a = 0;

    /* renamed from: b */
    public int f166787b = 0;

    /* renamed from: c */
    public boolean f166790c = false;

    /* renamed from: d */
    public String f166793d = null;

    /* renamed from: e */
    public int f166796e = 640;

    /* renamed from: f */
    public int f166799f = 480;

    /* renamed from: g */
    public int f166802g = 0;

    /* renamed from: h */
    public int f166805h = 0;

    /* renamed from: i */
    public String f166808i = "";

    /* renamed from: j */
    public int f166811j = 0;

    /* renamed from: k */
    public String f166814k = "";

    /* renamed from: l */
    public String f166817l = "";

    /* renamed from: m */
    public nd4.a f166820m = null;

    /* renamed from: n */
    public long f166823n = 0;

    /* renamed from: o */
    public long f166826o = 0;

    /* renamed from: p */
    public int f166829p = 0;

    /* renamed from: q */
    public int f166832q = 0;

    /* renamed from: r */
    public long f166835r = 0;

    /* renamed from: s */
    public int f166838s = 0;

    /* renamed from: t */
    public long f166841t = 0;

    /* renamed from: u */
    public int f166844u = 0;

    /* renamed from: v */
    public byte[] f166847v = null;

    /* renamed from: w */
    public volatile byte[] f166850w = null;

    /* renamed from: x */
    public byte[] f166853x = null;

    /* renamed from: y */
    public int f166856y = 0;

    /* renamed from: z */
    public byte[] f166859z = null;
    public int A = 0;
    public int B = 500;
    public int C = 30;
    public int D = 999;
    public int E = 0;
    public long F = 0;
    public byte[] G = null;
    public byte[] H = null;
    public final byte[] I = new byte[10];

    /* renamed from: J */
    public int f166782J = 20;
    public int K = 0;
    public int L = 0;
    public int M = 0;
    public int N = 0;
    public int O = 0;
    public int P = 65536;
    public int Q = 0;
    public int R = 0;
    public int S = 0;
    public int T = 7;
    public int U = 3;
    public int V = 3;
    public int W = 0;
    public int X = 0;
    public int Y = 0;
    public int Z = 0;

    /* renamed from: a0 */
    public int f166784a0 = 0;

    /* renamed from: b0 */
    public int f166788b0 = -1;

    /* renamed from: c0 */
    public int f166791c0 = -1;

    /* renamed from: d0 */
    public int f166794d0 = -1;

    /* renamed from: e0 */
    public int f166797e0 = -1;

    /* renamed from: f0 */
    public int f166800f0 = -1;

    /* renamed from: g0 */
    public int f166803g0 = -1;

    /* renamed from: h0 */
    public int f166806h0 = -1;

    /* renamed from: i0 */
    public int f166809i0 = 0;

    /* renamed from: j0 */
    public int f166812j0 = -1;

    /* renamed from: k0 */
    public int f166815k0 = -1;

    /* renamed from: l0 */
    public int f166818l0 = -1;

    /* renamed from: m0 */
    public int f166821m0 = 0;

    /* renamed from: n0 */
    public int f166824n0 = 0;

    /* renamed from: o0 */
    public int f166827o0 = 0;

    /* renamed from: p0 */
    public int f166830p0 = 0;

    /* renamed from: q0 */
    public int f166833q0 = 0;

    /* renamed from: r0 */
    public int f166836r0 = 0;

    /* renamed from: s0 */
    public int f166839s0 = 0;

    /* renamed from: t0 */
    public String f166842t0 = "";

    /* renamed from: u0 */
    public int f166845u0 = 0;

    /* renamed from: v0 */
    public int f166848v0 = -1;

    /* renamed from: w0 */
    public int f166851w0 = 0;

    /* renamed from: x0 */
    public int f166854x0 = 0;

    /* renamed from: y0 */
    public int f166857y0 = 0;

    /* renamed from: z0 */
    public int f166860z0 = 0;
    public int A0 = 0;
    public int B0 = 0;
    public int C0 = 0;
    public int D0 = 0;
    public int E0 = 0;
    public int F0 = 0;
    public int G0 = -1;
    public int H0 = 0;
    public int I0 = -1;
    public int J0 = 0;
    public int K0 = 0;
    public int L0 = 0;
    public int M0 = 0;
    public int N0 = 100;
    public int O0 = 300;
    public int P0 = 1;
    public int Q0 = 1;
    public int R0 = 0;
    public int S0 = 1;
    public int T0 = 0;
    public int U0 = 0;
    public int V0 = 0;
    public int W0 = 0;
    public int X0 = 0;
    public int Y0 = 0;
    public int Z0 = 0;

    /* renamed from: a1 */
    public int f166785a1 = 0;

    /* renamed from: b1 */
    public int f166789b1 = 0;

    /* renamed from: c1 */
    public int f166792c1 = 0;

    /* renamed from: d1 */
    public int[] f166795d1 = null;
    public int[] field_natSvrArray = null;
    public byte[] field_peerId = null;
    public byte[] field_capInfo = null;
    public int[] field_ChannelReportDial = null;
    public int[] field_EngineReportStatFromApp = null;
    public int field_mGetValidSample = 0;

    /* renamed from: e1 */
    public int f166798e1 = 0;

    /* renamed from: f1 */
    public int f166801f1 = 0;

    /* renamed from: g1 */
    public int f166804g1 = 0;

    /* renamed from: h1 */
    public int f166807h1 = 0;

    /* renamed from: i1 */
    public byte[] f166810i1 = null;

    /* renamed from: j1 */
    public int f166813j1 = 0;

    /* renamed from: k1 */
    public int f166816k1 = 0;

    /* renamed from: l1 */
    public int f166819l1 = 0;

    /* renamed from: m1 */
    public int f166822m1 = 0;

    /* renamed from: n1 */
    public final byte[] f166825n1 = new byte[1500];

    /* renamed from: o1 */
    public int f166828o1 = 0;

    /* renamed from: p1 */
    public byte[] f166831p1 = null;

    /* renamed from: q1 */
    public byte[] f166834q1 = null;

    /* renamed from: r1 */
    public int f166837r1 = 0;

    /* renamed from: s1 */
    public int f166840s1 = 0;

    /* renamed from: t1 */
    public int f166843t1 = 0;

    /* renamed from: u1 */
    public boolean f166846u1 = false;

    /* renamed from: v1 */
    public int f166849v1 = 0;

    /* renamed from: w1 */
    public boolean f166852w1 = false;

    /* renamed from: x1 */
    public int f166855x1 = 0;

    /* renamed from: y1 */
    public int f166858y1 = 0;

    /* renamed from: z1 */
    public byte[] f166861z1 = null;
    public byte[] A1 = null;
    public byte[] B1 = null;

    static {
        lb0.p.a();
        eo.d0.o("voipChannel");
        eo.d0.o("voipMain");
        int iA = vn.r.a();
        f166765b2 = iA;
        int i16 = (iA & 1024) != 0 ? 16000 : 8000;
        f166766c2 = i16;
        int i17 = i16 / 1000;
        f166767d2 = false;
        f166768e2 = false;
        f166769f2 = false;
        f166770g2 = false;
        f166771h2 = 0;
        f166772i2 = false;
        f166773j2 = 0;
        f166774k2 = 0;
        f166775l2 = 0;
        f166776m2 = 10;
        f166778o2 = null;
        f166779p2 = null;
        f166780q2 = null;
    }

    public v2protocal(q3 q3Var) {
        new ArrayBlockingQueue(f166776m2);
        this.field_localImgWidth = 0;
        this.field_localImgHeight = 0;
        this.field_statusSyncKey = 0;
        this.field_relayDataSyncKey = 0;
        this.field_connectingStatusKey = 0;
        this.field_HWEncW = 0;
        this.field_HWEncH = 0;
        this.field_sendVideoLen = 100;
        this.field_realLinkQualityInfoBuffLen = 0;
        this.field_remoteImgLength = 0;
        this.field_remoteImgHeight = 0;
        this.field_remoteImgWidth = 0;
        this.field_remoteImgOrien = 0;
        this.field_recvVideoLen = 120;
        this.C1 = 0L;
        this.D1 = new byte[8];
        this.E1 = 0;
        this.F1 = 0;
        this.G1 = new byte[4096];
        this.H1 = new byte[2048];
        this.I1 = new byte[2048];
        this.J1 = new byte[4096];
        this.K1 = new byte[4096];
        this.L1 = new byte[2048];
        this.M1 = new byte[4096];
        this.N1 = new byte[2048];
        this.O1 = new byte[2048];
        this.P1 = new int[30];
        this.field_statInfoLength = 0;
        this.field_speedTestInfoLength = 0;
        this.field_engineVersionStatLength = 0;
        this.field_engineQosStatLength = 0;
        this.field_channelStatLength = 0;
        this.field_channelReportLength = 0;
        this.field_newEngineStatLength = 0;
        this.field_newEngineReportLength = 0;
        this.field_netFlowSent = 0;
        this.field_netFlowRecv = 0;
        this.field_videoDuration = 0;
        this.field_audioDuration = 0;
        this.field_newEngineExtStatLength = 0;
        this.field_engine2ndStatLength = 0;
        this.field_engine2ndReportLength = 0;
        this.field_pstnChannelInfoLength = 0;
        this.field_pstnEngineInfoLength = 0;
        this.field_jbmBitratRsSvrParamArray = null;
        this.field_jbmParamArraySize = 0;
        this.field_jbmBitratRsSvrParamDoubleArray = null;
        this.field_jbmParamDoubleArraySize = 0;
        this.Q1 = new l1();
        this.R1 = 0;
        this.S1 = 0;
        this.T1 = null;
        this.U1 = false;
        this.V1 = null;
        this.W1 = 640;
        this.X1 = 480;
        this.Y1 = 8;
        this.Z1 = 300;
        this.f166786a2 = true;
        this.T1 = q3Var;
    }

    public static boolean f() {
        int iA = vn.r.a();
        boolean z16 = (iA & 1024) != 0;
        int i16 = (iA >> 12) & 15;
        int i17 = iA & 255;
        int i18 = Build.VERSION.SDK_INT;
        int iF = um0.n.f374270d.f();
        long jG = (vi.d.g(com.tencent.mm.sdk.platformtools.a3.f181960a) / 1024) / 1024;
        boolean z17 = i16 >= 4;
        boolean z18 = i17 >= 71;
        boolean z19 = jG >= 4096;
        boolean z26 = iF >= 50;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "check720EncodeLocalConfig, cpuFlags:%s, isNeon:%s, nCores:%s,gpuScore %s nFreq:%s, sdkInt:%s, totalMemMB:%s, coreNumCheck:%s, freqCheck:%s, sdkIntCheck:%s, totalMemMBCheck:%s gpuCheck:%s", Integer.valueOf(iA), Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(iF), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(jG), Boolean.valueOf(z17), Boolean.valueOf(z18), Boolean.TRUE, Boolean.valueOf(z19), Boolean.valueOf(z26));
        return z16 && z17 && z18 && z19 && z26;
    }

    private native int forceredirect(int i16, int i17, byte[] bArr, int i18);

    private native int setsvraddr(int i16, int i17, int i18, String str, String str2, int i19, byte[] bArr, int i26);

    private native int uninit(int i16, long j16, int i17);

    public static String y() {
        int index;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
        LinkProperties linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork());
        if (linkProperties == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "linkProperties null", null);
            return "";
        }
        nd4.d0.a("MicroMsg.Voip", "Interface name:" + linkProperties.getInterfaceName());
        for (RouteInfo routeInfo : linkProperties.getRoutes()) {
            if (routeInfo.isDefaultRoute() && routeInfo.hasGateway()) {
                InetAddress gateway = routeInfo.getGateway();
                nd4.d0.a("MicroMsg.Voip", "get wifi route ip:" + gateway.getHostAddress());
                if (!(gateway instanceof Inet6Address)) {
                    String hostAddress = gateway.getHostAddress();
                    return hostAddress == null ? "" : hostAddress;
                }
                try {
                    index = NetworkInterface.getByName(linkProperties.getInterfaceName()).getIndex();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip", e16, "NetworkInterface error: %s", e16.getMessage());
                    index = 0;
                }
                return gateway.getHostAddress() + "%" + index;
            }
        }
        return "";
    }

    public final void A() {
        String strM = vn.w0.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "DeviceModel: " + strM + ", CpuHardware: " + this.f166793d + ", cpuFlag0: " + f166765b2, null);
        String str = this.f166793d;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip", "CpuHardware is null!!!", null);
            return;
        }
        if (str.contains("SM8450")) {
            f166765b2 = ((f166765b2 >> 8) << 8) + 90;
            return;
        }
        int i16 = f166765b2 & 255;
        boolean zMatches = this.f166793d.toLowerCase().matches("kirin9[\\w]{3,6}");
        boolean z16 = this.f166793d.toLowerCase().contains("kirin9000s") || strM.equals("ALN-AL00") || strM.equals("ALN-AL10") || strM.equals("ALN-AL80") || strM.equals("BRA-AL20") || strM.equals("BRA-AL00") || strM.equals("ALT-AL10") || strM.equals("ALN-L29");
        if ((!z16 && !zMatches) || i16 < 75 || i16 >= 90) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "do not match kirin9xxxx, , CpuHardware: " + this.f166793d + ", isMatch: " + zMatches, null);
            return;
        }
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_modifykirin9000scap, 0) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "do not modify cap, cpuFlag0: " + f166765b2 + ", CpuHardware: " + this.f166793d + ", isMatch: " + zMatches, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "iskirin9000s: " + z16 + ", cpuFlag0: " + f166765b2 + ", CpuHardware: " + this.f166793d + ", isMatch: " + zMatches + ", cap: " + i16, null);
        f166765b2 = ((f166765b2 >> 8) << 8) + 90;
    }

    public native int ActivateConn(int i16);

    public native int AddNewDirectConns(byte[] bArr, int i16, int i17);

    public native int AddNewRelayConns(byte[] bArr, int i16, int i17, boolean z16);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x04e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0834  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v66, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [nd4.a] */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v87, types: [int] */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r4v93, types: [nd4.a] */
    /* JADX WARN: Type inference failed for: r4v95 */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int B() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 2283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.v2protocal.B():int");
    }

    public String C(boolean z16) {
        String string = "";
        if (this.U1) {
            nd4.d0.c("MicroMsg.Voip", "call protocalUninit now...needStatInfo=" + z16);
            this.field_ChannelReportDial = new int[]{l1Var.f166673j, l1Var.f166680q, this.f166798e1, this.f166801f1, this.f166804g1, this.f166807h1};
            l1 l1Var = this.Q1;
            this.field_EngineReportStatFromApp = new int[37];
            g();
            int[] iArr = this.field_EngineReportStatFromApp;
            iArr[0] = this.N;
            iArr[1] = this.O;
            iArr[2] = this.U;
            iArr[3] = this.V;
            iArr[4] = this.T;
            iArr[5] = this.W;
            iArr[6] = this.X;
            iArr[7] = -1;
            if (this.V1 != null) {
                this.field_EngineReportStatFromApp[8] = this.V1.f166535v;
                this.field_EngineReportStatFromApp[9] = this.V1.f166537x;
                this.field_EngineReportStatFromApp[10] = this.V1.f166514a;
                this.field_EngineReportStatFromApp[30] = this.V1.f166515b;
            } else {
                int[] iArr2 = this.field_EngineReportStatFromApp;
                iArr2[8] = 0;
                iArr2[9] = 0;
                iArr2[10] = 0;
                iArr2[30] = 0;
            }
            f fVar = f166778o2;
            if (fVar != null) {
                int[] iArr3 = this.field_EngineReportStatFromApp;
                iArr3[11] = fVar.f166437u;
                iArr3[28] = fVar.f166438v;
            } else {
                int[] iArr4 = this.field_EngineReportStatFromApp;
                iArr4[11] = 0;
                iArr4[28] = 0;
            }
            int[] iArr5 = this.field_EngineReportStatFromApp;
            iArr5[12] = 0;
            iArr5[13] = 0;
            iArr5[14] = 0;
            if (f166770g2) {
                iArr5[15] = 1280;
                iArr5[16] = 720;
            } else {
                iArr5[15] = 640;
                iArr5[16] = 480;
            }
            iArr5[17] = f166769f2 ? 1 : 0;
            iArr5[18] = f166767d2 ? 1 : 0;
            iArr5[19] = this.f166788b0;
            iArr5[20] = this.f166791c0;
            iArr5[21] = this.f166794d0;
            iArr5[22] = this.f166797e0;
            iArr5[23] = this.f166800f0;
            iArr5[24] = this.f166803g0;
            iArr5[25] = this.f166806h0;
            iArr5[26] = this.f166812j0;
            iArr5[27] = this.f166855x1 + (this.f166858y1 * 100);
            iArr5[29] = this.f166790c ? 1 : 0;
            iArr5[31] = this.f166809i0;
            iArr5[32] = this.Y;
            iArr5[33] = this.f166783a;
            iArr5[34] = this.f166787b;
            iArr5[35] = this.Z;
            iArr5[36] = this.f166784a0;
            this.U1 = false;
            uninit(this.f166832q, this.f166841t, this.f166838s);
            if (yc4.v.fa().l("ENCODE") != null) {
                yc4.v.fa().l("ENCODE").c(new m3(this));
            } else {
                G();
            }
            nd4.d0.c("MicroMsg.Voip", "uninit over.");
            if (z16) {
                byte[] bArr = this.G1;
                getStatInfo(bArr, bArr.length, this.P1, 30);
                byte[] bArr2 = this.H1;
                getEngineVersionInfo(bArr2, bArr2.length);
                byte[] bArr3 = this.I1;
                getEngineQosInfo(bArr3, bArr3.length);
                StringBuilder sb6 = new StringBuilder("");
                int i16 = this.f166805h;
                long j16 = i16;
                if (i16 < 0) {
                    j16 += 4294967296L;
                }
                StringBuilder sb7 = new StringBuilder("");
                sb7.append(j16);
                sb7.append(",");
                sb7.append(this.f166841t);
                sb7.append(",");
                sb7.append(this.f166832q);
                sb7.append(",");
                sb7.append(this.f166838s);
                sb7.append(",");
                StringBuilder sb8 = new StringBuilder("");
                l1 l1Var2 = this.Q1;
                sb8.append(l1Var2.f166663a);
                sb8.append(",");
                sb8.append(l1Var2.f166665b);
                sb8.append(",");
                sb8.append(l1Var2.f166666c);
                sb8.append(",");
                sb8.append(l1Var2.f166667d);
                sb8.append(",");
                sb8.append((int) l1Var2.f166668e);
                sb8.append(",");
                sb8.append((int) l1Var2.f166669f);
                sb8.append(",");
                sb8.append((int) l1Var2.f166670g);
                sb8.append(",");
                sb8.append((int) l1Var2.f166671h);
                sb8.append(",0,");
                sb8.append((int) l1Var2.f166672i);
                sb8.append(",");
                sb8.append((int) l1Var2.f166673j);
                sb7.append(sb8.toString());
                String string2 = sb7.toString();
                nd4.d0.c("MicroMsg.Voip", "voipreport:DailStatString:" + string2);
                sb6.append(string2);
                sb6.append(new String(bArr, 0, this.field_statInfoLength));
                sb6.append(j());
                sb6.append(i());
                sb6.append("," + l1Var2.f166674k);
                sb6.append(new String(bArr2, 0, this.field_engineVersionStatLength));
                sb6.append(h());
                nd4.d0.a("MicroMsg.Voip", "cpuCapacity:" + f166765b2);
                sb6.append("," + f166765b2);
                sb6.append(x());
                sb6.append(u());
                sb6.append(new String(bArr3, 0, this.field_engineQosStatLength));
                string = sb6.toString();
                nd4.d0.c("MicroMsg.Voip", "statInfoBuffer = ".concat(new String(bArr, 0, this.field_statInfoLength)));
                nd4.d0.c("MicroMsg.Voip", "engineVersionInfoBuffer = ".concat(new String(bArr2, 0, this.field_engineVersionStatLength)));
                nd4.d0.c("MicroMsg.Voip", "engineQosInfoBuffer = ".concat(new String(bArr3, 0, this.field_engineQosStatLength)));
                nd4.d0.c("MicroMsg.Voip", "voipreport:StatString = " + string);
                c8 c8Var = x7.f314543a;
                if (c8Var != null) {
                    ((com.tencent.mm.modelstat.v0) c8Var).a(this.field_netFlowRecv, this.field_netFlowSent, 0);
                }
                nd4.d0.a("MicroMsg.Voip", "voip net flow = " + (this.field_netFlowSent + this.field_netFlowRecv));
            }
        }
        return string;
    }

    public void D() {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip", "v2protocal reset!", new Object[0]);
        int i17 = this.E1;
        if (i17 > 0 && (i16 = this.field_videoDuration) > 0) {
            int i18 = i17 / i16;
            this.S1 = i18;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "calcCpatureFps:%s", Integer.valueOf(i18));
        }
        this.field_natSvrArray = null;
        this.field_peerId = null;
        this.field_capInfo = null;
        this.f166832q = 0;
        this.f166835r = 0L;
        this.f166829p = 0;
        this.f166838s = 0;
        this.f166841t = 0L;
        this.A = 0;
        this.f166844u = 0;
        this.f166847v = null;
        this.f166850w = null;
        this.f166853x = null;
        this.f166856y = 0;
        this.f166859z = null;
        this.f166807h1 = 0;
        this.f166810i1 = null;
        this.f166813j1 = 0;
        this.f166816k1 = 0;
        this.G = null;
        this.H = null;
        this.f166831p1 = null;
        this.f166834q1 = null;
        this.f166861z1 = null;
        this.A1 = null;
        this.B1 = null;
        this.E1 = 0;
        this.F1 = 0;
        this.field_videoDuration = 0;
        this.field_audioDuration = 0;
        this.M0 = 0;
        this.L0 = 0;
        this.field_engineVersionStatLength = 0;
        this.field_engineQosStatLength = 0;
        this.field_statusSyncKey = 0;
        this.field_relayDataSyncKey = 0;
        this.field_connectingStatusKey = 0;
        this.N = 0;
        this.O = 0;
        this.P = 65536;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.f166818l0 = -1;
        this.K0 = 0;
        this.f166843t1 = 0;
        this.f166846u1 = false;
        this.f166849v1 = 0;
        this.f166852w1 = false;
        this.f166808i = "";
        this.K = 0;
        this.f166837r1 = 0;
        this.f166840s1 = 0;
        l1 l1Var = this.Q1;
        l1Var.f166675l = 0L;
        l1Var.f166663a = 0;
        l1Var.f166665b = 0;
        l1Var.f166666c = 0;
        l1Var.f166667d = 0;
        l1Var.f166668e = (byte) 0;
        l1Var.f166669f = (byte) 0;
        l1Var.f166670g = (byte) 0;
        l1Var.f166671h = (byte) 0;
        l1Var.f166672i = (byte) 0;
        l1Var.f166673j = (byte) 0;
        l1Var.f166674k = 0;
        l1Var.f();
        this.field_jbmBitratRsSvrParamArray = null;
        this.field_jbmParamArraySize = 0;
        this.field_jbmBitratRsSvrParamDoubleArray = null;
        this.field_jbmParamDoubleArraySize = 0;
        this.f166827o0 = 0;
        this.f166830p0 = 0;
        this.f166833q0 = 0;
        this.f166836r0 = 0;
        this.f166839s0 = 0;
        f166771h2 = 0;
        this.f166845u0 = 0;
        this.f166848v0 = -1;
        this.f166851w0 = 0;
        this.B0 = 0;
        this.C0 = 0;
        this.D0 = 0;
        this.F0 = 0;
        this.E0 = 0;
        this.H0 = 0;
        this.G0 = -1;
        this.J0 = 0;
        this.I0 = -1;
        f166772i2 = false;
        f166773j2 = 0;
        this.f166842t0 = "";
        f166774k2 = 0;
        f166775l2 = 0;
        this.f166823n = 0L;
        this.f166826o = 0L;
        this.R1 = 0;
        yc4.v.ga(true);
        nd4.d0.c("MicroMsg.Voip", "freeJNIReport : " + freeJNIReport() + ". [0: null, no need to free, 1: free success!]");
    }

    public int E(int i16) {
        int appCmd = setAppCmd(i16, new byte[]{0}, 1);
        if (appCmd < 0) {
            nd4.d0.c("MicroMsg.Voip", "setAppCmd: type:" + appCmd + ":ret:" + appCmd);
        }
        return appCmd;
    }

    public final void F() {
        byte[] bArr = this.I;
        if (bArr != null) {
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_enc_res_hw264, -1);
            int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_dec_res_hw264, -1);
            int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_enc_res_hw265, -1);
            int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_dec_res_hw265, -1);
            int iSa5 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_enc_res_vcodec2, -1);
            int iSa6 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_dec_res_vcodec2, -1);
            int iSa7 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_enc_res_vcodec1, -1);
            int iSa8 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_dec_res_vcodec1, -1);
            int iSa9 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_enc_res_vcodec1mix, -1);
            int iSa10 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_set_dec_res_vcodec1mix, -1);
            bArr[0] = (byte) iSa7;
            bArr[1] = (byte) iSa5;
            bArr[2] = (byte) iSa;
            bArr[3] = (byte) iSa3;
            bArr[4] = (byte) iSa9;
            bArr[5] = (byte) iSa8;
            bArr[6] = (byte) iSa6;
            bArr[7] = (byte) iSa2;
            bArr[8] = (byte) iSa4;
            bArr[9] = (byte) iSa10;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "EMethodSetVideoCodecRes, Enc: v1: " + ((int) bArr[0]) + ", v1mix: " + ((int) bArr[4]) + ", v2: " + ((int) bArr[1]) + ", hw264: " + ((int) bArr[2]) + ", hw265: " + ((int) bArr[3]) + ", Dec: v1: " + ((int) bArr[5]) + ", v1mix: " + ((int) bArr[9]) + ", v2: " + ((int) bArr[6]) + ", hw264: " + ((int) bArr[7]) + ", hw265: " + ((int) bArr[8]), null);
            setJNIAppCmd(17, bArr, bArr.length);
        }
    }

    public void G() {
        if (this.V1 != null) {
            this.V1.f();
            this.V1 = null;
            nd4.a0.f310382e = false;
        }
        f fVar = f166778o2;
        if (fVar != null) {
            fVar.interrupt();
            f fVar2 = f166778o2;
            fVar2.f166430n = false;
            fVar2.f166431o = false;
            fVar2.f166433q = 0;
            f166778o2 = null;
        }
        Surface surface = f166779p2;
        if (surface != null) {
            surface.release();
            f166779p2 = null;
        }
        f166780q2 = null;
        f166781r2 = null;
        f166777n2 = null;
    }

    public native int GetAudioFormat(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3);

    public native int GetChannelDataTimeoutCnt();

    public native int GetNetBottleneckSide();

    public native int GetNicInfo(int i16, byte[] bArr, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, byte[] bArr2, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6);

    public native int InactivateConn(int i16);

    public native int OpenSLDisableMute();

    public native int OpenSLEnableMute();

    public native int OpenslAudioDeviceCostInitTime();

    public native int OpenslPlayCallBackNum();

    public native int OpenslPlayerCostInitTime();

    public native int OpenslRecordCallBackNum();

    public native int OpenslRecorderCostInitTime();

    public native int QueryNicWanIp(byte[] bArr, int i16);

    public native int SendDTMF(int i16);

    public native int SendRUDP(byte[] bArr, int i16);

    public native int SetDTMFPayload(int i16);

    public native int StartSpeedTest(byte[] bArr, int i16);

    public native int StopSpeedTest();

    public native int UpdateSelfVoipType(boolean z16);

    public String a() {
        return this.f166793d;
    }

    public native int app2EngineDataEx(int i16, int i17, byte[] bArr, int i18, int i19);

    public native int app2EngineLinkQualityEx(int i16, byte[] bArr);

    public int b(a aVar) {
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicInteger atomicInteger3 = new AtomicInteger();
        int iGetAudioFormat = GetAudioFormat(atomicInteger, atomicInteger2, atomicInteger3);
        if (iGetAudioFormat == 0) {
            aVar.f166263a = atomicInteger3.get();
            aVar.f166265c = atomicInteger2.get();
            aVar.f166264b = atomicInteger.get();
        } else {
            aVar.f166264b = (vn.r.a() & 1024) != 0 ? 16000 : 8000;
            aVar.f166263a = 1;
            aVar.f166265c = 20;
        }
        nd4.d0.c("MicroMsg.Voip", "V2Protocal: GetAudioDeviceFmt ret :" + iGetAudioFormat + ",samplerate = " + aVar.f166264b + ", framelenms =" + aVar.f166265c + ", channels =" + aVar.f166263a);
        return iGetAudioFormat;
    }

    public int c(LinkedList linkedList) {
        AtomicInteger atomicInteger = new AtomicInteger();
        AtomicInteger atomicInteger2 = new AtomicInteger();
        AtomicInteger atomicInteger3 = new AtomicInteger();
        byte[] bArr = new byte[20];
        AtomicInteger atomicInteger4 = new AtomicInteger();
        AtomicInteger atomicInteger5 = new AtomicInteger();
        AtomicInteger atomicInteger6 = new AtomicInteger();
        byte[] bArr2 = new byte[20];
        int iGetNicInfo = GetNicInfo(20, bArr, atomicInteger, atomicInteger2, atomicInteger3, bArr2, atomicInteger4, atomicInteger5, atomicInteger6);
        if (iGetNicInfo == 0) {
            if (atomicInteger.get() > 0) {
                yh4 yh4Var = new yh4();
                yh4Var.f415196d = new String(bArr, 0, atomicInteger.get());
                yh4Var.f415197e = atomicInteger3.get();
                yh4Var.f415199g = atomicInteger2.get();
                linkedList.add(yh4Var);
            }
            if (atomicInteger4.get() > 0) {
                yh4 yh4Var2 = new yh4();
                yh4Var2.f415196d = new String(bArr2, 0, atomicInteger4.get());
                yh4Var2.f415197e = atomicInteger6.get();
                yh4Var2.f415199g = atomicInteger5.get();
                linkedList.add(yh4Var2);
            }
        }
        return iGetNicInfo;
    }

    public native int connectToPeer();

    public native int connectToPeerDirect();

    public native int connectToPeerRelay();

    public int d(oq6 oq6Var) {
        if (this.C1 != 0) {
            nd4.d0.c("MicroMsg.Voip", "v2protocal StartVoipSpeedTest fail: a speedtest is doing");
            return -1;
        }
        this.C1 = oq6Var.f406746e;
        vp6 vp6Var = new vp6();
        vp6Var.f412728d = oq6Var.f406746e;
        for (int i16 = 0; i16 < oq6Var.f406747f; i16++) {
            yp6 yp6Var = new yp6();
            LinkedList linkedList = oq6Var.f406748g;
            yp6Var.f415399d = ((zz5) linkedList.get(i16)).f416525d.f403321f;
            yp6Var.f415400e = ((zz5) linkedList.get(i16)).f416525d.f403320e;
            yp6Var.f415401f = ((zz5) linkedList.get(i16)).f416526e;
            yp6Var.f415402g = ((zz5) linkedList.get(i16)).f416527f;
            yp6Var.f415403h = ((zz5) linkedList.get(i16)).f416528g;
            yp6Var.f415404i = ((zz5) linkedList.get(i16)).f416529h;
            vp6Var.f412729e.add(yp6Var);
        }
        try {
            nd4.d0.c("MicroMsg.Voip", "v2protocal StartVoipSpeedTest ret :" + StartSpeedTest(vp6Var.toByteArray(), vp6Var.toByteArray().length));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip", e16, "StartVoipSpeedTest exception", new Object[0]);
        }
        return 0;
    }

    public native int doubleLinkSwitch(int i16);

    public final boolean e(String str) {
        boolean z16;
        Exception e16;
        boolean z17;
        if (r4.G().contains("SupportAvcCodec_" + str)) {
            boolean zH = r4.G().h("SupportAvcCodec_" + str);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "SupportAvcCodec use MMKV cache res: " + zH + "mime: " + str, null);
            return zH;
        }
        try {
            z16 = true;
            z17 = false;
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                try {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                    nd4.d0.c("MicroMsg.Voip", "steve codecInfo : " + codecInfoAt.getName());
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    String name = codecInfoAt.getName();
                    nd4.d0.c("MicroMsg.Voip", "name: " + name);
                    for (int i16 = 0; i16 < supportedTypes.length; i16++) {
                        nd4.d0.c("MicroMsg.Voip", "types[" + i16 + "]: " + supportedTypes[i16] + "mime: " + str);
                        if (supportedTypes[i16].equalsIgnoreCase(str)) {
                            for (String str2 : i.M) {
                                if (name.startsWith(str2)) {
                                    try {
                                        nd4.d0.c("MicroMsg.Voip", "steve : H.264 HW encoder found:" + name);
                                        z17 = true;
                                    } catch (Exception e17) {
                                        e16 = e17;
                                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip", e16, "SupportAvcCodec error: %s", e16.getMessage());
                                        z17 = z16;
                                        r4.G().C("SupportAvcCodec_" + str, z17);
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "SupportAvcCodec result saving to MMKV, key = %s, val = %b", str, Boolean.valueOf(z17));
                                        return z17;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e18) {
                    e16 = e18;
                    z16 = z17;
                }
            }
        } catch (Exception e19) {
            z16 = false;
            e16 = e19;
        }
        r4.G().C("SupportAvcCodec_" + str, z17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip", "SupportAvcCodec result saving to MMKV, key = %s, val = %b", str, Boolean.valueOf(z17));
        return z17;
    }

    public native int exchangeCabInfo(byte[] bArr, int i16);

    public native int freeJNIReport();

    public final String g() {
        this.U = nf1.f.aa().e();
        this.V = nf1.f.aa().e();
        vn.c cVar = vn.v1.f384935c;
        if (!cVar.f384701a) {
            this.U = 3;
            this.V = 3;
            int i16 = cVar.B;
            if (i16 > -1) {
                this.U = i16;
            }
            if (eo.e0.g() && 2 == vn.v1.f384945m.f384862h) {
                this.V = 2;
            }
            int i17 = cVar.C;
            if (i17 > -1) {
                this.V = i17;
            }
        } else if (cVar.b()) {
            int i18 = cVar.f384705c;
            if (i18 >= 0) {
                this.U = i18;
                this.V = i18;
            } else if (cVar.f384707d >= 0) {
                this.U = 0;
                this.V = 2;
            }
        } else if (cVar.a()) {
            if (cVar.e() >= 0) {
                this.U = cVar.e();
            }
            if (cVar.d() >= 0) {
                this.V = cVar.d();
            }
        }
        this.T = 7;
        if (cVar.f384701a) {
            this.T = 1;
        }
        int i19 = cVar.A;
        if (i19 > -1) {
            this.T = i19;
        }
        if (cVar.f384703b > 0) {
            this.W = 3;
            this.X = 0;
        } else {
            int i26 = cVar.D;
            if (i26 > -1) {
                this.W = i26;
                this.X = i26;
            }
        }
        int i27 = cVar.E;
        if (i27 > -1) {
            this.W = i27;
        }
        int i28 = cVar.F;
        if (i28 > -1) {
            this.X = i28;
        }
        return "," + this.U + "," + this.V + "," + this.T + "," + this.W + "," + this.X;
    }

    public native int getAVDuration(byte[] bArr, int i16);

    public native int getChannelInfo(byte[] bArr, int i16, int i17, int i18, int i19, int i26);

    public native int getChannelReport(byte[] bArr, int i16);

    public native int getCurrentConnType();

    public native int getEngine2ndInfo(byte[] bArr, int i16);

    public native int getEngine2ndInfoReport(byte[] bArr, int i16);

    public native int getEngineQosInfo(byte[] bArr, int i16);

    public native int getEngineVersionInfo(byte[] bArr, int i16);

    public native int getIpStack();

    public native String[] getMPDirectReport();

    public native String[] getMPEngineReport();

    public native String[] getMPRelayReport();

    public native String[] getNatReport();

    public native int getNewEngineExtInfo(byte[] bArr, int i16);

    public native int getNewEngineInfo(byte[] bArr, int i16);

    public native int getNewEngineInfoReport(byte[] bArr, int i16);

    public native int getOpenslErrorCode();

    public native int getPstnChannelInfo(byte[] bArr, int i16, int i17, int i18);

    public native int getPstnEngineInfo(byte[] bArr, int i16);

    public native int getStatInfo(byte[] bArr, int i16, int[] iArr, int i17);

    public native int getVideoHWDecode(int[] iArr, byte[] bArr, int i16);

    public native int getVoipcsChannelInfo(byte[] bArr, int i16, int i17);

    public native int getVoipcsEngineInfo(byte[] bArr, int i16);

    public native int getcurstrategy();

    public String h() {
        if (this.field_videoDuration == 0) {
            nd4.d0.a("MicroMsg.Voip", "captureFrames:" + this.E1 + ", videoduration: 0");
            return ",0";
        }
        nd4.d0.a("MicroMsg.Voip", "capturefps:" + (this.E1 / this.field_videoDuration) + " framecount:" + this.E1 + " videoDuration:" + this.field_videoDuration);
        return "," + (this.E1 / this.field_videoDuration);
    }

    public native int handleCommand(int i16, byte[] bArr, int i17);

    public final String i() {
        return "," + this.A;
    }

    public native int init(int i16, int i17, int i18, int i19, int i26, int i27, String str, int i28, long j16, int i29, int i36, int i37);

    public native int isDCReady();

    public native int isDCSameLan();

    public native int isRelayConnReady();

    public final String j() {
        String strReplace = "" + Build.MANUFACTURER;
        if (strReplace.contains(",")) {
            strReplace = strReplace.replace(',', ' ');
        }
        String strM = vn.w0.m();
        if (strM.contains(",")) {
            strM = strM.replace(',', ' ');
        }
        String strReplace2 = "" + Build.VERSION.SDK;
        if (strReplace2.contains(",")) {
            strReplace2 = strReplace2.replace(',', ' ');
        }
        String strReplace3 = "" + Build.VERSION.RELEASE;
        if (strReplace3.contains(",")) {
            strReplace3 = strReplace2.replace(',', ' ');
        }
        return "," + strReplace + "," + strM + "," + strReplace2 + "," + strReplace3;
    }

    public String k() {
        byte[] bArr = this.M1;
        getEngine2ndInfo(bArr, bArr.length);
        nd4.d0.c("MicroMsg.Voip", "voipreport:12805,oldEngine2ndString:" + ("" + this.f166841t + "," + this.f166832q + "," + this.f166838s + new String(bArr, 0, this.field_engine2ndStatLength)));
        getEngine2ndInfoReport(bArr, bArr.length);
        String str = "" + this.f166841t + "," + this.f166832q + "," + this.f166838s + new String(bArr, 0, this.field_engine2ndReportLength);
        nd4.d0.c("MicroMsg.Voip", "voipreport:12805,newEngine2ndString:" + str);
        return str;
    }

    public int keep_onNotifyFromJni(int i16, int i17, byte[] bArr) {
        nd4.d0.a("MicroMsg.VoipService", "callByJni : arg1:" + i16 + " arg2:" + i17);
        if (i16 == 100) {
            nd4.d0.h(bArr, "MicroMsg.Voip", i17);
            return 0;
        }
        if (i16 == 101) {
            nd4.d0.h(bArr, "MicroMsg.v2Core", i17);
            return 0;
        }
        Message message = new Message();
        message.what = 59998;
        message.arg1 = i16;
        message.arg2 = i17;
        message.obj = bArr;
        this.T1.sendMessage(message);
        return 0;
    }

    public int keep_onNotifyFromJniInt(int i16, int i17, int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        nd4.d0.a("MicroMsg.VoipService", "callByJniInt : arg1:" + i16 + " arg2:" + i17);
        Message message = new Message();
        message.what = 59998;
        message.arg1 = i16;
        message.arg2 = i17;
        message.obj = iArr;
        this.T1.sendMessage(message);
        return 0;
    }

    public int l() {
        return this.field_audioDuration;
    }

    public int m() {
        return this.field_videoDuration;
    }

    public String[] n() {
        String[] mPDirectReport = getMPDirectReport();
        nd4.d0.b("MicroMsg.Voip", "direct_report_string size:" + mPDirectReport.length);
        for (String str : mPDirectReport) {
            nd4.d0.b("MicroMsg.Voip", "direct_report_string:" + str);
        }
        return mPDirectReport;
    }

    public String[] o() {
        String[] mPEngineReport = getMPEngineReport();
        nd4.d0.b("MicroMsg.Voip", "engine_report_string size:" + mPEngineReport.length);
        for (int i16 = 0; i16 < mPEngineReport.length; i16++) {
            mPEngineReport[i16] = "" + this.f166841t + "," + this.f166838s + mPEngineReport[i16];
            StringBuilder sb6 = new StringBuilder("engine_report_string:");
            sb6.append(mPEngineReport[i16]);
            nd4.d0.b("MicroMsg.Voip", sb6.toString());
        }
        return mPEngineReport;
    }

    public String[] p() {
        String[] mPRelayReport = getMPRelayReport();
        nd4.d0.b("MicroMsg.Voip", "relay_report_string size:" + mPRelayReport.length);
        for (String str : mPRelayReport) {
            nd4.d0.b("MicroMsg.Voip", "relay_report_string:" + str);
        }
        return mPRelayReport;
    }

    public native int parseSyncKeyBuff(byte[] bArr, int i16);

    public native int playCallback(byte[] bArr, int i16);

    public String[] q() {
        String[] natReport = getNatReport();
        nd4.d0.b("MicroMsg.Voip", "nat_report size:" + natReport.length);
        for (String str : natReport) {
            nd4.d0.b("MicroMsg.Voip", "nat_report:" + str);
        }
        return natReport;
    }

    public String r() {
        byte[] bArr = this.J1;
        getChannelInfo(bArr, bArr.length, this.f166798e1, this.f166801f1, this.f166804g1, this.f166807h1);
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(this.f166841t);
        sb6.append(",");
        sb6.append(this.f166832q);
        sb6.append(",");
        sb6.append(this.f166838s);
        l1 l1Var = this.Q1;
        sb6.append(l1Var.d());
        sb6.append("," + l1Var.f166680q);
        sb6.append(new String(bArr, 0, this.field_channelStatLength));
        nd4.d0.c("MicroMsg.Voip", "voipreport:oldChannelString: " + sb6.toString());
        getChannelReport(bArr, bArr.length);
        String str = new String(bArr, 0, this.field_channelReportLength);
        nd4.d0.c("MicroMsg.Voip", "voipreport:newChannelString: ".concat(str));
        return str;
    }

    public native int recordCallback(byte[] bArr, int i16);

    public native int releaseAudioDevice();

    /* JADX WARN: Removed duplicated region for block: B:138:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x065a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String s() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1864
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.v2protocal.s():java.lang.String");
    }

    public native int setActive();

    public native int setAppCmd(int i16, byte[] bArr, int i17);

    public native int setConfigInfo(int i16, long j16, int i17, int i18, long j17, byte[] bArr, int i19, int i26, int i27, int i28, int i29, byte[] bArr2, int i36, int i37, int i38, int i39, byte[] bArr3, int i46, int i47, long j18, int i48, byte[] bArr4, int i49, byte[] bArr5, int i56, int i57, int i58, int i59, String str, String str2, String str3);

    public native int setInactive();

    public native int setJNIAppCmd(int i16, byte[] bArr, int i17);

    public native int setNetSignalValue(int i16, int i17);

    public native int setSvrConfig(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, byte[] bArr);

    public native int setjbmbitraterssvrparam();

    public native int startAudioDevice(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38);

    public native int startAudioPlayer();

    public native int startAudioRecorder();

    public native int startEngine();

    public native int stopAudioDevice();

    public native int stopAudioPlayer();

    public native int stopAudioRecorder();

    public String t() {
        byte[] bArr = this.K1;
        getNewEngineInfo(bArr, bArr.length);
        byte[] bArr2 = this.L1;
        getNewEngineExtInfo(bArr2, bArr2.length);
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(this.f166838s);
        sb6.append(",");
        sb6.append(this.f166841t);
        l1 l1Var = this.Q1;
        sb6.append(l1Var.d());
        sb6.append(",");
        sb6.append(this.L);
        sb6.append(",");
        sb6.append(this.M);
        sb6.append(h());
        sb6.append(new String(bArr, 0, this.field_newEngineStatLength));
        sb6.append(",");
        sb6.append(this.N);
        sb6.append(",");
        sb6.append(this.O);
        sb6.append(g());
        sb6.append(new String(bArr2, 0, this.field_newEngineExtStatLength));
        nd4.d0.c("MicroMsg.Voip", "voipreport:oldNewEngineString:" + sb6.toString());
        getNewEngineInfoReport(bArr, bArr.length);
        String str = "" + this.f166838s + "," + this.f166841t + l1Var.d() + "," + this.L + "," + this.M + h() + new String(bArr, 0, this.field_newEngineReportLength);
        nd4.d0.c("MicroMsg.Voip", "voipreport:yaoyaoguoNewEngineString:" + str);
        return str;
    }

    public final String u() {
        nd4.d0.a("MicroMsg.Voip", "preConnectSuccess:" + this.M0);
        return "," + this.M0;
    }

    public String v(boolean z16, int i16) {
        byte[] bArr = this.N1;
        getPstnChannelInfo(bArr, bArr.length, z16 ? 1 : 0, i16);
        return new String(bArr, 0, this.field_pstnChannelInfoLength);
    }

    public native int videoDecode(byte[] bArr);

    public native int videoDecode(int[] iArr);

    public native int videoDecodeBB(ByteBuffer byteBuffer);

    public native int videoEncodeToLocal(byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, int[] iArr);

    public native int videoEncodeToLocal2(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, int i26, int i27, int[] iArr);

    public native int videoEncodeToSend(byte[] bArr, int i16, int i17, int i18, int i19);

    public native int videoEncodeToSend2(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19);

    public native int videoGetEncWH(int i16, int i17);

    public native int videoHWDecode(byte[] bArr);

    public native int videoHWProcess(byte[] bArr, int i16, int i17, int i18, int i19, byte[] bArr2);

    public native int videoHWProcess2(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, ByteBuffer byteBuffer2);

    public native int videoHWProcess3(ByteBuffer byteBuffer, int i16, int i17, int i18, int i19, ByteBuffer byteBuffer2, int i26);

    public native int videoRorate90D(byte[] bArr, int i16, int i17, int i18, int i19, byte[] bArr2, int i26, int i27, int i28, int i29);

    public String w() {
        byte[] bArr = this.O1;
        getPstnEngineInfo(bArr, bArr.length);
        return new String(bArr, 0, this.field_pstnEngineInfoLength);
    }

    public final String x() {
        nd4.d0.a("MicroMsg.Voip", "usePreConnect:" + this.L0);
        return "," + this.L0;
    }

    public boolean z(int i16, int i17) {
        boolean z16 = true;
        boolean z17 = (i17 & 4) != 0;
        boolean z18 = (i17 & 8) != 0;
        if (z17 || z18) {
            String str = z17 ? "video/hevc" : "video/avc";
            nd4.d0.c("MicroMsg.Voip", "steve : create HW encoder successfully:".concat(str));
            this.V1 = new i(this.W1, this.X1, this.Y1, this.Z1, i16, str);
            this.V1.E = f166777n2;
            if (f166779p2 != null) {
                f166778o2 = new f(f166779p2);
                nd4.d0.c("MicroMsg.Voip", "steve : create HW decoder successfully!");
            }
        } else {
            z16 = false;
        }
        if (this.V1 != null && f166778o2 != null) {
            return z16;
        }
        this.f166786a2 = false;
        nd4.d0.b("MicroMsg.Voip", "create hw codec err!, avcCodec: " + this.V1 + ", avcDecoder: " + f166778o2);
        return false;
    }
}
