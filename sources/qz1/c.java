package qz1;

import android.hardware.SensorManager;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import d73.g;
import iw1.c0;
import iw1.e0;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.Base64;
import mq4.r;
import pb0.l3;
import ph5.z;
import rf4.g0;
import rz1.v;
import rz1.w;
import rz1.x;
import vn.w0;
import wq4.cd;
import wq4.gu4;
import wq4.hs6;
import wq4.i63;
import wq4.j63;
import wq4.nh5;
import wq4.p76;

/* loaded from: classes8.dex */
public class c extends n1 implements l0 {

    /* renamed from: d */
    public u0 f341181d;

    /* renamed from: e */
    public final o f341182e;

    /* renamed from: f */
    public final i63 f341183f;

    /* renamed from: g */
    public j63 f341184g;

    public c(String str, String str2, float f16, String str3, String str4, int i16, String str5, String str6, byte[] bArr, boolean z16, int i17, long j16, double d16, double d17, v vVar) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String strEncodeToString;
        Certificate[] certificateArr;
        l lVar = new l();
        lVar.f66574a = new i63();
        lVar.f66575b = new j63();
        lVar.f66577d = 2726;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getfacecheckresult";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f341182e = oVarA;
        i63 i63Var = (i63) oVarA.f66620a.f66594a;
        this.f341183f = i63Var;
        cd cdVar = new cd();
        i63Var.f401367t = cdVar;
        cdVar.f396333n = w0.n();
        i63Var.f401367t.f396334o = w0.a() ? 1 : 0;
        i63Var.f401367t.f396335p = w0.b() ? 1 : 0;
        i63Var.f401354d = str;
        i63Var.f401355e = str2;
        i63Var.f401356f = f16;
        i63Var.f401357g = str3;
        i63Var.f401358h = str4;
        i63Var.f401359i = i16;
        i63Var.f401360m = str5;
        i63Var.f401361n = str6;
        ((g) ((r) n0.c(r.class))).getClass();
        gu4 gu4VarC = g0.c();
        if (gu4VarC == null) {
            m2.j("MicroMsg.NetSceneGetFaceCheckResult", "payGenActionLocation == nul", null);
            gu4VarC = new gu4();
        }
        if (gu4VarC.f400304g == 0.0d) {
            gu4VarC.f400304g = d16;
        }
        if (gu4VarC.f400303f == 0.0d) {
            gu4VarC.f400303f = d17;
        }
        i63Var.f401362o = gu4VarC;
        i63Var.f401363p = com.tencent.mm.protobuf.g.b(bArr);
        i63Var.f401364q = z16;
        i63Var.f401365r = i17;
        i63Var.f401366s = j16;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_paysec_spam_report, false) && vVar != null) {
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(xc3.r.INSTANCE.l());
            hs6Var.f401007f = nh5Var;
            i63Var.f401368u = com.tencent.mm.protobuf.g.b(hs6Var.toByteArray());
            i63Var.f401369v = vVar.f351132e;
            SensorManager sensorManager = vVar.f351131d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(vVar);
            }
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_paysec_vpn_report, false)) {
            i63Var.f401370w = ((l3) ((qb0.e0) n0.c(qb0.e0.class))).da();
        }
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_paysec_tee_secreport, false) && Build.VERSION.SDK_INT >= 26) {
            x xVar = x.f351135a;
            if (x.f351137c == -1) {
                try {
                    x.f351136b = xVar.a(16);
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                    KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("WX_ALIAS_STORE_K0", 12);
                    builder.setDigests("SHA-256");
                    builder.setSignaturePaddings("PKCS1");
                    byte[] bytes = x.f351136b.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    builder.setAttestationChallenge(bytes);
                    keyPairGenerator.initialize(builder.build());
                    keyPairGenerator.generateKeyPair();
                    x.f351137c = 0;
                } catch (Exception e16) {
                    m2.n("MicroMsg.WalletTEEDetectService", e16, "generateTEETrustInfo failed!", new Object[0]);
                    x.f351137c = -2;
                }
            }
            this.f341183f.f401371x = new p76();
            p76 p76Var = this.f341183f.f401371x;
            int i18 = x.f351137c;
            p76Var.f407169d = i18;
            p76Var.f407170e = x.f351136b;
            if (i18 == 0) {
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    if (keyStore != null) {
                        certificateArr = null;
                        keyStore.load(null);
                    } else {
                        certificateArr = null;
                        keyStore = null;
                    }
                    Certificate[] certificateChain = keyStore != null ? keyStore.getCertificateChain("WX_ALIAS_STORE_K0") : certificateArr;
                    if (certificateChain == null) {
                        strEncodeToString = "error-keystore";
                    } else {
                        if (certificateChain.length == 0) {
                            strEncodeToString = "error-empty";
                        } else {
                            String strY = z.Y(certificateChain, "|", null, null, 0, null, w.f351134d, 30, null);
                            if (strY.length() < 8192) {
                                strEncodeToString = strY;
                            } else {
                                strEncodeToString = Base64.getEncoder().encodeToString(certificateChain[0].getEncoded());
                                if (strEncodeToString.length() >= 8192) {
                                    strEncodeToString = "error-length";
                                }
                            }
                        }
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.WalletTEEDetectService", e17, "getTEETrustInfo failed!", new Object[0]);
                    strEncodeToString = "error-exception";
                }
            } else {
                strEncodeToString = "error-failed";
            }
            p76Var.f407171f = strEncodeToString;
        }
        this.f341183f.f401372y = rz1.b.f351066a.b();
        m2.j("MicroMsg.NetSceneGetFaceCheckResult", "create GetFaceCheckResult, personId: %s, actionData: %s, reductionRatio: %s, videoFileid: %s, scene: %s, takeMessage: %s, packageName: %s\uff0chash: %s,checkAliveType:%s bioId:%s payGenActionLocation.longitude\uff1a%s payGenActionLocation.latitude:%s ,signContract:%s", str, str2, Float.valueOf(f16), str3, Integer.valueOf(i16), str5, str6, Arrays.toString(bArr), Integer.valueOf(i17), Long.valueOf(j16), Double.valueOf(gu4VarC.f400304g), Double.valueOf(gu4VarC.f400303f), Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f341181d = u0Var;
        return dispatch(sVar, this.f341182e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2726;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetFaceCheckResult", "onGYNetEnd, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(917L, i18 == 0 ? 54L : 55L, 1L, false);
        this.f341184g = (j63) ((o) v0Var).f66621b.f66604a;
        this.f341181d.onSceneEnd(i17, i18, str, this);
    }
}
