package df4;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.iy6;

/* loaded from: classes10.dex */
public final class n extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final int f211010d;

    /* renamed from: e, reason: collision with root package name */
    public int f211011e;

    /* renamed from: f, reason: collision with root package name */
    public int f211012f;

    /* renamed from: g, reason: collision with root package name */
    public String f211013g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f211014h = "";

    /* renamed from: i, reason: collision with root package name */
    public WeCoinEncashView f211015i;

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211016m;

    /* renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211017n;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211018o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211019p;

    /* renamed from: q, reason: collision with root package name */
    public long f211020q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f211021r;

    /* renamed from: s, reason: collision with root package name */
    public String f211022s;

    /* renamed from: t, reason: collision with root package name */
    public WecoinEncashKVData f211023t;

    /* renamed from: u, reason: collision with root package name */
    public final androidx.lifecycle.j0 f211024u;

    public n(byte[] bArr, int i16) {
        this.f211010d = i16;
        new androidx.lifecycle.j0();
        this.f211016m = new androidx.lifecycle.j0();
        this.f211017n = new androidx.lifecycle.j0();
        this.f211018o = new androidx.lifecycle.j0();
        this.f211019p = new androidx.lifecycle.j0();
        this.f211024u = new androidx.lifecycle.j0();
        iy6 iy6Var = new iy6();
        if (bArr == null) {
            iy6Var = null;
        } else {
            try {
                iy6Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f211024u.postValue(iy6Var);
    }

    public final void A3(String token, String str, int i16, c65.b keeper) {
        kotlin.jvm.internal.o.g(token, "token");
        kotlin.jvm.internal.o.g(keeper, "keeper");
        androidx.lifecycle.j0 j0Var = this.f211019p;
        ff4.a.a(j0Var, Boolean.TRUE);
        B3(7, 1, 0, "");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1581, 96);
        com.tencent.mm.protobuf.g gVar = this.f211021r;
        androidx.lifecycle.j0 j0Var2 = this.f211016m;
        if (gVar == null) {
            m2.j("MicroMsg.WeCoinEncashViewModel", "mCtxBuff is null!", null);
            ff4.a.a(j0Var, Boolean.FALSE);
            j0Var2.postValue(new a(3, -1, "", null, 8, null));
            g0Var.y(1581, 98);
            B3(7, 3, -1, "mCtxBuff is null");
            return;
        }
        byte[] bArrD = com.tencent.mm.network.j.f67910e.d(gVar != null ? gVar.f181696a : null);
        if (bArrD != null) {
            com.tencent.mm.protobuf.g gVar2 = this.f211021r;
            kotlin.jvm.internal.o.d(gVar2);
            new bf4.c(token, gVar2, new com.tencent.mm.protobuf.g(bArrD, 0, bArrD.length), str, i16).j().s(new l(this, token, str, i16, keeper)).m(keeper);
        } else {
            m2.j("MicroMsg.WeCoinEncashViewModel", "signedByte is null!", null);
            ff4.a.a(j0Var, Boolean.FALSE);
            j0Var2.postValue(new a(3, 4, "", null, 8, null));
            B3(7, 3, 4, "sign data failed");
            g0Var.y(1581, 98);
            g0Var.y(1581, 100);
        }
    }

    public final void B3(int i16, int i17, int i18, String str) {
        String str2;
        WecoinEncashKVData wecoinEncashKVData = this.f211023t;
        if (wecoinEncashKVData == null || (str2 = wecoinEncashKVData.f169121e) == null) {
            str2 = "";
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[7];
        objArr[0] = Integer.valueOf(wecoinEncashKVData != null ? wecoinEncashKVData.f169120d : 1);
        objArr[1] = str2;
        objArr[2] = this.f211022s;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = Integer.valueOf(i17);
        objArr[5] = Integer.valueOf(i18);
        objArr[6] = str;
        g0Var.c(22129, objArr);
    }

    public final void C3(int i16) {
        WecoinEncashKVData wecoinEncashKVData = this.f211023t;
        if (wecoinEncashKVData != null) {
            String str = wecoinEncashKVData.f169121e;
            if (str == null) {
                str = "";
            }
            String str2 = wecoinEncashKVData.f169122f;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21655, Integer.valueOf(wecoinEncashKVData.f169120d), str, Integer.valueOf(i16), str2 != null ? str2 : "");
        }
    }
}
