package pb0;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.text.style.TextAppearanceSpan;
import com.tencent.mm.plugin.wallet_core.utils.WcPayTextApppearanceSpan;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;

@cv4.b(dependencies = {j2.class})
/* loaded from: classes10.dex */
public class a3 extends bv4.w implements qb0.b0 {

    /* renamed from: d */
    public volatile rf4.b1 f326223d = new rf4.b1();

    /* renamed from: e */
    public final ma5.i f326224e = new ma5.i(new r2(this));

    /* renamed from: f */
    public final ma5.i f326225f = new ma5.i(new s2(this));

    /* renamed from: g */
    public final ma5.i f326226g = new ma5.i(new t2(this));

    /* renamed from: h */
    public final ma5.i f326227h = new ma5.i(new u2(this));

    /* renamed from: i */
    public final ma5.i f326228i = new ma5.i(new v2(this));

    /* renamed from: m */
    public final ma5.i f326229m = new ma5.i(new w2(this));

    /* renamed from: n */
    public final ma5.i f326230n = new ma5.i(new x2(this));

    /* renamed from: o */
    public final ma5.i f326231o = new ma5.i(new y2(this));

    /* renamed from: p */
    public final ma5.i f326232p = new ma5.i(new z2(this));

    /* renamed from: q */
    public final ma5.i f326233q = new ma5.i(new n2(this));

    /* renamed from: r */
    public final ma5.i f326234r = new ma5.i(new o2(this));

    /* renamed from: s */
    public final ma5.i f326235s = new ma5.i(new p2(this));

    /* renamed from: t */
    public final qf4.q f326236t = new qf4.q();

    /* renamed from: u */
    public String f326237u = "";

    public uf4.w Ba() {
        if (rg0.j1.a()) {
            return (uf4.w) this.f326235s.a();
        }
        throw new nt0.c();
    }

    public uf4.x Ca() {
        if (rg0.j1.a()) {
            return (uf4.x) this.f326234r.a();
        }
        throw new nt0.c();
    }

    public rf4.p1 Fa() {
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        j2 j2Var = (j2) bv4.n0.c(j2.class);
        j2Var.requireAccountInitialized();
        return j2Var.f326280d;
    }

    public rf4.t1 Ia() {
        if (rg0.j1.a()) {
            return (rf4.t1) this.f326225f.a();
        }
        throw new nt0.c();
    }

    public uf4.z Ka() {
        if (rg0.j1.a()) {
            return (uf4.z) this.f326226g.a();
        }
        throw new nt0.c();
    }

    public rf4.x1 Ma() {
        requireAccountInitialized();
        return (rf4.x1) this.f326224e.a();
    }

    public uf4.e Na() {
        if (rg0.j1.a()) {
            return (uf4.e) this.f326231o.a();
        }
        throw new nt0.c();
    }

    public uf4.g Pa() {
        if (rg0.j1.a()) {
            return (uf4.g) this.f326230n.a();
        }
        throw new nt0.c();
    }

    public uf4.y Ra() {
        if (rg0.j1.a()) {
            return (uf4.y) this.f326233q.a();
        }
        throw new nt0.c();
    }

    public boolean Sa() {
        boolean zX = nt0.w1.x();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", "isSupportMobileRemit() isCN:%s mobileRemitSwitch:%s", Boolean.valueOf(zX), 1);
        return zX;
    }

    public void Ta(String str) {
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
        j13.m mVarMa = j13.m.ma();
        mVarMa.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new j13.i(mVarMa, str, false), "update_hb_red_flag_2");
    }

    public TextAppearanceSpan aa(Context context, String str, int i16, int i17, ColorStateList colorStateList, ColorStateList colorStateList2) {
        WcPayTextApppearanceSpan wcPayTextApppearanceSpan = new WcPayTextApppearanceSpan(str, i16, i17, colorStateList, colorStateList2);
        wcPayTextApppearanceSpan.f170811d = com.tencent.mm.wallet_core.ui.r1.H(context, 4);
        return wcPayTextApppearanceSpan;
    }

    public void da(Context context, HashMap map, qb0.a0 a0Var) {
        qm4.f fVar = (qm4.f) bv4.n0.c(qm4.f.class);
        q2 q2Var = new q2(this, a0Var);
        ((com.tencent.mm.plugin.wxpay.g) fVar).getClass();
        if (map == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginWxPay", "extraInfo is null ! Return", null);
            return;
        }
        String str = (String) map.get("key_red_packet_preview_url");
        String str2 = (String) map.get("key_red_packet_preview_material_id");
        int i16 = !x8.K0((String) map.get("key_red_packet_preview_scene")) ? Integer.parseInt((String) map.getOrDefault("key_red_packet_preview_scene", "0")) : -1;
        if (!x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginWxPay", "doRedPacketPreviewLoading, url is %s", str);
            com.tencent.mm.plugin.luckymoney.model.p3.c(context, str, q2Var);
            return;
        }
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginWxPay", "url and materialId is both null", null);
            com.tencent.mm.plugin.luckymoney.model.p3.c(context, "", q2Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginWxPay", "doRedPacketPreviewLoading, materialId is %s", str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopePreview", "do get red packet preview from pickUI,materialId: %s", str2);
        com.tencent.mm.plugin.luckymoney.model.p3.f136835a = null;
        com.tencent.mm.plugin.luckymoney.model.i iVar = com.tencent.mm.plugin.luckymoney.model.p3.f136836b;
        if (iVar != null) {
            iVar.e();
            com.tencent.mm.plugin.luckymoney.model.p3.f136836b = null;
        }
        com.tencent.mm.plugin.luckymoney.model.p3.f136835a = q2Var;
        com.tencent.mm.plugin.luckymoney.model.i iVar2 = new com.tencent.mm.plugin.luckymoney.model.i(i16, "", str2);
        com.tencent.mm.plugin.luckymoney.model.p3.f136836b = iVar2;
        com.tencent.mm.plugin.luckymoney.model.p3.a(context, iVar2);
    }

    public void fa() {
        rg0.j1.n().f345592b.g(new df4.c());
    }

    public void ga(Context context, Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        if (nt0.w1.A()) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_INT_SYNC, 0);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_TYPE_INT_SYNC, 0);
            intent.setFlags(536870912);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", "entryWalletIndexPage wallet type is h5,jump to ibg", null);
            oq4.l.j(context, "wallet_core", ".ui.ibg.WalletIbgAdapterUI", intent, null);
            return;
        }
        if (!nt0.w1.B()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", "entryWalletIndexPage wallet type is native", null);
            intent.setFlags(536870912);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", " walletMallV2 switch is \uff1a%s", Boolean.TRUE);
            oq4.l.j(context, "mall", ".ui.MallIndexUIv2", intent, null);
            rg0.j1.i();
            if (rg0.j1.u().l()) {
                ((cx.c) ((dx.n) bv4.n0.c(dx.n.class))).getClass();
                mv0.g0 g0Var = new mv0.g0(11);
                rg0.j1.i();
                rg0.j1.n().f345592b.g(g0Var);
                return;
            }
            return;
        }
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_INT_SYNC, 0);
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_ENTRY_REDDOT_WALLET_REGION_TYPE_INT_SYNC, 0);
        intent.setFlags(536870912);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_walletv2_oversea_open_config, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", "walletMall oversea switch is \uff1a%s", Boolean.valueOf(zNa));
        if (zNa) {
            oq4.l.j(context, "mall", ".ui.MallIndexOSUIv2", intent, null);
        } else {
            oq4.l.j(context, "mall", ".ui.MallIndexOSUI", intent, null);
        }
    }

    public uf4.c ma() {
        if (rg0.j1.a()) {
            return (uf4.c) this.f326228i.a();
        }
        throw new nt0.c();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCoreService", "onAccountPostReset subcore walletCore", null);
        Ma().z();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        Ma().B();
        rf4.t1 t1VarIa = Ia();
        t1VarIa.f345145b = null;
        t1VarIa.f345144a.clear();
        t1VarIa.f345144a = new ArrayList();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
    }

    public uf4.d sa() {
        if (rg0.j1.a()) {
            return (uf4.d) this.f326227h.a();
        }
        throw new nt0.c();
    }

    public uf4.a ya() {
        if (rg0.j1.a()) {
            return (uf4.a) this.f326229m.a();
        }
        throw new nt0.c();
    }
}
