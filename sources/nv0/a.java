package nv0;

import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.List;
import nt0.w1;
import oy1.e;
import v55.c1;
import v55.y;
import w80.a2;
import wq4.lc3;
import wq4.mc3;
import wq4.oh5;
import x61.r0;
import yy0.j1;

/* loaded from: classes8.dex */
public class a extends n1 implements l0, a2 {

    /* renamed from: d, reason: collision with root package name */
    public final o f314787d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f314788e;

    /* renamed from: f, reason: collision with root package name */
    public String f314789f;

    /* renamed from: g, reason: collision with root package name */
    public String f314790g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f314791h;

    /* renamed from: i, reason: collision with root package name */
    public int f314792i;

    /* renamed from: m, reason: collision with root package name */
    public int f314793m;

    /* renamed from: n, reason: collision with root package name */
    public List f314794n;

    /* renamed from: o, reason: collision with root package name */
    public String f314795o;

    public a(String str, int i16, int i17) {
        this(str, i16, i17, "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f314788e = u0Var;
        return dispatch(sVar, this.f314787d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            o oVar = this.f314787d;
            lc3 lc3Var = (lc3) oVar.f66620a.f66594a;
            mc3 mc3Var = (mc3) oVar.f66621b.f66604a;
            String strG = j1.g(lc3Var.f403948d);
            this.f314791h = j1.e(mc3Var.f404833d, new byte[0]);
            String str2 = mc3Var.f404835f;
            this.f314789f = str2;
            this.f314793m = mc3Var.f404839m;
            this.f314794n = mc3Var.f404840n;
            int i19 = mc3Var.f404834e;
            this.f314792i = i19;
            String str3 = mc3Var.f404838i;
            if (str3 == null) {
                str3 = "";
            }
            this.f314795o = str3;
            m2.j("MicroMsg.NetSceneGetQRCode", "expiredWording:%s, revokeId:%s, revokeWording:%s respStyle:%s respQrUrl:%s ", str2, mc3Var.f404836g, mc3Var.f404837h, Integer.valueOf(i19), this.f314795o);
            if (w1.s().equals(strG)) {
                String str4 = mc3Var.f404836g;
                String str5 = (String) rg0.j1.u().d().l(66563, "");
                if (str4 != null && !str5.equals(str4)) {
                    rg0.j1.u().d().w(66563, str4);
                    this.f314790g = mc3Var.f404837h;
                }
                if (c1.f378898a.i(y.RepairerConfig_Global_ColorfulQRCode_Int, 0) != 1) {
                    if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_colorful_qrcode_new_enable, 0) != 1) {
                        rg0.j1.u().d().w(66561, Integer.valueOf(mc3Var.f404834e));
                    }
                }
            }
        }
        this.f314788e.onSceneEnd(i17, i18, str, this);
    }

    public a(String str, int i16, int i17, String str2) {
        this.f314788e = null;
        this.f314789f = null;
        this.f314790g = null;
        this.f314791h = null;
        this.f314792i = 0;
        this.f314793m = 0;
        this.f314794n = null;
        this.f314795o = "";
        l lVar = new l();
        lVar.f66574a = new lc3();
        lVar.f66575b = new mc3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getqrcode";
        lVar.f66577d = r0.CTRL_INDEX;
        lVar.f66578e = 67;
        lVar.f66579f = 1000000067;
        o oVarA = lVar.a();
        this.f314787d = oVarA;
        lc3 lc3Var = (lc3) oVarA.f66620a.f66594a;
        lc3Var.f403948d = j1.i(str);
        lc3Var.f403949e = i16;
        lc3Var.f403950f = i17;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str2 != null ? str2 : "";
        oh5Var.f406578e = true;
        lc3Var.f403951g = oh5Var;
        m2.j("MicroMsg.NetSceneGetQRCode", "username:%s, style:%d, opcode:%d, url:%s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2);
    }
}
