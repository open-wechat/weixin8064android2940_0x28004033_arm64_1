package com.tencent.mm.plugin.voip_cs.model;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;
import nd4.d0;
import vn.r;
import vn.w0;

/* loaded from: classes13.dex */
public class i {
    public int G;
    public int L;
    public int M;
    public String S;
    public String T;
    public String U;
    public String V;

    /* renamed from: n */
    public int f167185n;

    /* renamed from: s */
    public int f167190s;

    /* renamed from: a */
    public int f167168a = 0;

    /* renamed from: b */
    public int f167170b = 0;

    /* renamed from: c */
    public int f167172c = 0;

    /* renamed from: d */
    public int f167174d = 0;

    /* renamed from: e */
    public int f167176e = 0;

    /* renamed from: f */
    public int f167177f = 0;

    /* renamed from: g */
    public int f167178g = 0;

    /* renamed from: h */
    public int f167179h = 0;

    /* renamed from: i */
    public int f167180i = 0;

    /* renamed from: j */
    public int f167181j = 0;

    /* renamed from: k */
    public int f167182k = 0;

    /* renamed from: l */
    public int f167183l = 0;

    /* renamed from: m */
    public int f167184m = 0;

    /* renamed from: o */
    public int f167186o = 0;

    /* renamed from: p */
    public long f167187p = 0;

    /* renamed from: q */
    public long f167188q = 0;

    /* renamed from: r */
    public String f167189r = "";

    /* renamed from: t */
    public int f167191t = 0;

    /* renamed from: u */
    public int f167192u = 0;

    /* renamed from: v */
    public int f167193v = 0;

    /* renamed from: w */
    public int f167194w = 0;

    /* renamed from: x */
    public int f167195x = 0;

    /* renamed from: y */
    public int f167196y = 0;

    /* renamed from: z */
    public int f167197z = 0;
    public int A = 1;
    public int B = 0;
    public int C = 0;
    public int D = 0;
    public int E = 0;
    public long F = 0;
    public long H = 0;
    public long I = 0;

    /* renamed from: J */
    public long f167167J = 0;
    public long K = 0;
    public int N = 1;
    public int O = 0;
    public int P = 0;
    public int Q = -1;
    public int R = 0;
    public int W = 0;
    public int X = 0;
    public int Y = 0;
    public int Z = 0;

    /* renamed from: a0 */
    public int f167169a0 = 0;

    /* renamed from: b0 */
    public final int f167171b0 = r.a();

    /* renamed from: c0 */
    public String f167173c0 = "";

    /* renamed from: d0 */
    public String f167175d0 = "";

    public i() {
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        String str = "" + Build.MANUFACTURER;
        this.S = str;
        if (str.contains(",")) {
            this.S = this.S.replace(',', ' ');
        }
        String strM = w0.m();
        this.T = strM;
        if (strM.contains(",")) {
            this.T = this.T.replace(',', ' ');
        }
        String str2 = "" + Build.VERSION.SDK;
        this.U = str2;
        if (str2.contains(",")) {
            this.U = this.U.replace(',', ' ');
        }
        String str3 = "" + Build.VERSION.RELEASE;
        this.V = str3;
        if (str3.contains(",")) {
            this.V = this.V.replace(',', ' ');
        }
    }

    public void a() {
        if (x8.K0(this.f167173c0) && x8.K0(this.f167175d0)) {
            a aVar = g.da().f444390a;
            int i16 = this.B != 1 ? 0 : 1;
            byte[] bArr = aVar.f167156s2;
            aVar.getVoipcsChannelInfo(bArr, bArr.length, i16);
            this.f167173c0 = new String(bArr, 0, aVar.field_voipcsChannelInfoLength);
            a aVar2 = g.da().f444390a;
            byte[] bArr2 = aVar2.f167157t2;
            aVar2.getVoipcsEngineInfo(bArr2, bArr2.length);
            String str = "" + aVar2.f166838s + "," + aVar2.f166841t + "," + aVar2.f166835r + "," + g.aa().D + "," + aVar2.L + "," + aVar2.M + aVar2.h() + new String(bArr2, 0, aVar2.field_voipcsEngineInfoLength);
            d0.c("MicroMsg.CSV2protocal", "voipreport:NewEngineString:" + str);
            this.f167175d0 = str;
        }
    }
}
