package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyExclusiveSelectContactUI;
import com.tencent.mm.plugin.remittance.model.BusiRemittanceResp;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ha4;

@tw4.a(7)
/* loaded from: classes10.dex */
public class RemittanceAdapterUI extends WalletBaseUI {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f147797v = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f147798e;

    /* renamed from: g, reason: collision with root package name */
    public int f147800g;

    /* renamed from: p, reason: collision with root package name */
    public String f147806p;

    /* renamed from: q, reason: collision with root package name */
    public String f147807q;

    /* renamed from: r, reason: collision with root package name */
    public int f147808r;

    /* renamed from: f, reason: collision with root package name */
    public String f147799f = null;

    /* renamed from: h, reason: collision with root package name */
    public String f147801h = null;

    /* renamed from: i, reason: collision with root package name */
    public boolean f147802i = false;

    /* renamed from: m, reason: collision with root package name */
    public ee4.a f147803m = null;

    /* renamed from: n, reason: collision with root package name */
    public String f147804n = null;

    /* renamed from: o, reason: collision with root package name */
    public String f147805o = null;

    /* renamed from: s, reason: collision with root package name */
    public int f147809s = 0;

    /* renamed from: t, reason: collision with root package name */
    public String f147810t = "";

    /* renamed from: u, reason: collision with root package name */
    public long f147811u = 0;

    public final void L6(com.tencent.mm.plugin.remittance.model.r0 r0Var) {
        String str = r0Var.f147692u;
        String str2 = r0Var.f147678d;
        this.f147799f = str2;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            finish();
            return;
        }
        if (this.f147798e == 1) {
            if (r0Var.f147682h == 33) {
                ee4.a aVarC = ee4.a.c(this.f147799f, 2);
                this.f147803m = aVarC;
                aVarC.a(20, getIntent().getStringExtra("receiver_name"));
            } else {
                ee4.a aVarC2 = ee4.a.c(this.f147799f, 3);
                this.f147803m = aVarC2;
                aVarC2.a(10, getIntent().getStringExtra("receiver_name"));
            }
        }
        Intent intent = new Intent();
        intent.putExtra("fee", r0Var.f147680f);
        intent.putExtra("desc", r0Var.f147681g);
        intent.putExtra("scan_remittance_id", r0Var.f147683i);
        intent.putExtra("receiver_true_name", com.tencent.mm.wallet_core.ui.r1.A(r0Var.f147679e));
        intent.putExtra("receiver_true_name_busi", r0Var.f147696y);
        intent.putExtra("receiver_tips", r0Var.f147684m);
        intent.putExtra("rcvr_new_desc", r0Var.f147685n);
        intent.putExtra("payer_desc", r0Var.f147686o);
        intent.putExtra("rcvr_open_id", r0Var.f147692u);
        intent.putExtra("mch_name", r0Var.f147689r);
        intent.putExtra("mch_info", r0Var.f147695x);
        intent.putExtra("mch_photo", r0Var.f147690s);
        intent.putExtra("mch_type", r0Var.f147693v);
        intent.putExtra("mch_time", r0Var.f147691t);
        intent.putExtra("amount_remind_bit", r0Var.f147697z);
        intent.putExtra("payer_desc_required", r0Var.G);
        intent.putExtra("payer_desc_placeholder", r0Var.H);
        int i16 = r0Var.f147688q;
        if (i16 == 1) {
            intent.putExtra("busi_type", i16);
            intent.putExtra("rcvr_ticket", r0Var.f147687p);
            intent.putExtra("rcvr_open_id", r0Var.f147692u);
            intent.putExtra("get_pay_wifi", r0Var.f147694w);
            BusiRemittanceResp busiRemittanceResp = r0Var.F;
            if (busiRemittanceResp != null) {
                intent.putExtra("BusiRemittanceResp", busiRemittanceResp);
            }
        }
        if (this.f147800g == 56) {
            intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, this.f147804n);
        }
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(this.f147799f);
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        String str3 = this.f147799f;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        com.tencent.mm.modelavatar.g.f(str3, 3);
        if (d3VarF0 != null || this.f147799f.equals("")) {
            N6(this.f147799f, r0Var.f147682h, intent);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((nt0.w6) nt0.x7.a()).a(this.f147799f, "", new i0(this, jCurrentTimeMillis, r0Var, intent));
    }

    public final void M6(String str) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = getContext().getString(R.string.l0g);
        }
        r1Var.g(str);
        r1Var.l(new h0(this));
        r1Var.n(getContext().getString(R.string.ke6));
        r1Var.o();
    }

    public void N6(String str, int i16, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "startRemittanceUI scene=" + this.f147798e + ", name=" + str + " payScene: " + i16, null);
        Intent intent2 = intent != null ? new Intent(intent) : new Intent();
        ee4.a.e(this.f147803m, intent2);
        int intExtra = intent2.getIntExtra("busi_type", 0);
        if (intExtra == 1) {
            intent2.setClass(this, RemittanceBusiUI.class);
            intent2.putExtra("chat_type", getIntent().getIntExtra("chat_type", 0));
            intent2.putExtra("send_type", getIntent().getIntExtra("send_type", 0));
        } else {
            intent2.setClass(this, RemittanceUI.class);
        }
        intent2.putExtra("receiver_name", str);
        intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f147798e);
        intent2.putExtra("pay_scene", i16);
        intent2.putExtra("pay_channel", this.f147800g);
        intent2.putExtra("qq_extend_info", this.f147801h);
        intent2.putExtra("qrcode_sender_username", getIntent().getStringExtra("qrcode_sender_username"));
        intent2.putExtra("msg_svr_id", String.valueOf(this.f147811u));
        if (intExtra != 1) {
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startRemittanceUI", "(Ljava/lang/String;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startRemittanceUI", "(Ljava/lang/String;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 16) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 != -1) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "select user: %s", stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("key_group_name", this.f147799f);
        N6(stringExtra, 31, intent2);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f147802i) {
            return;
        }
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        com.tencent.mm.wallet_core.h process;
        super.onCreate(bundle);
        setContentViewVisibility(8);
        this.f147798e = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f147799f = getIntent().getStringExtra("receiver_name");
        this.f147800g = getIntent().getIntExtra("pay_channel", -1);
        this.f147801h = getIntent().getStringExtra("qq_extend_info");
        this.f147803m = ee4.a.d(getIntent());
        this.f147805o = getIntent().getStringExtra("qrcodeUrl");
        this.f147808r = getIntent().getIntExtra("ScanScene", 0);
        this.f147806p = getIntent().getStringExtra("qrcode_sender_username");
        this.f147807q = getIntent().getStringExtra("stat_send_msg_user");
        this.f147809s = getIntent().getIntExtra("qrcodeSessionType", 0);
        this.f147810t = getIntent().getStringExtra("qrcodeSessionName");
        String stringExtra = getIntent().getStringExtra("msg_svr_id");
        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            try {
                this.f147811u = com.tencent.mm.sdk.platformtools.x8.E1(stringExtra.replaceAll("[^\\d]", ""));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceAdapterUI", e16, "", new Object[0]);
            }
        }
        int i16 = this.f147800g;
        if (i16 == 56) {
            this.f147804n = this.f147803m.f220763a;
        }
        if (i16 == -1 && (process = getProcess()) != null) {
            this.f147800g = process.f200444c.getInt("pay_channel", -1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "ScanScene:%s\uff0cmChannel: %s\uff0cmScene\uff1a%s\uff0cmQrcodeUrl\uff1a%s", Integer.valueOf(this.f147808r), Integer.valueOf(this.f147800g), Integer.valueOf(this.f147798e), this.f147805o);
        if (this.f147800g < 0) {
            this.f147800g = 0;
        }
        int i17 = this.f147798e;
        if (i17 == 1) {
            this.f147802i = true;
            com.tencent.mm.plugin.remittance.model.r0 r0Var = new com.tencent.mm.plugin.remittance.model.r0(this.f147799f, this.f147800g, this.f147801h, this.f147806p, this.f147811u, this.f147810t, this.f147809s, this.f147807q);
            r0Var.setProcessName("RemittanceProcess");
            doSceneProgress(r0Var, true);
            return;
        }
        if (i17 == 7) {
            this.f147802i = true;
            addSceneEndListener(4708);
            com.tencent.mm.plugin.remittance.model.c0 c0Var = new com.tencent.mm.plugin.remittance.model.c0(this.f147805o, this.f147808r, this.f147800g, this.f147806p, this.f147811u, this.f147810t, this.f147809s);
            c0Var.setProcessName("MerchantPay");
            doSceneProgress(c0Var, true);
            return;
        }
        if (i17 == 3) {
            addSceneEndListener(580);
            if (getIntent() == null) {
                setResult(0);
                finish();
                return;
            } else {
                jf4.d dVar = new jf4.d(getIntent().getStringExtra("appId"), getIntent().getStringExtra("timeStamp"), getIntent().getStringExtra("nonceStr"), getIntent().getStringExtra("packageExt"), getIntent().getStringExtra("signtype"), getIntent().getStringExtra("paySignature"), getIntent().getStringExtra("url"), 3, "getTransferMoneyRequest", getIntent().getIntExtra("pay_channel", 0));
                dVar.setProcessName("RemittanceProcess");
                doSceneForceProgress(dVar);
                return;
            }
        }
        if (i17 == 2) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147799f)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceAdapterUI", "Username empty & finish. scene=" + this.f147798e, null);
                finish();
                return;
            }
            if (!com.tencent.mm.storage.d3.E4(this.f147799f)) {
                N6(this.f147799f, 31, null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "do select a contact: %s", this.f147799f);
            Intent intent = new Intent(this, (Class<?>) LuckyMoneyExclusiveSelectContactUI.class);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 31);
            intent.putExtra("chatroomName", this.f147799f);
            intent.putExtra("key_title", getString(R.string.i1d));
            intent.putExtra("key_same_name_tips", getString(R.string.i1c));
            startActivityForResult(intent, 16);
            return;
        }
        if (i17 != 5 && i17 != 6) {
            N6(null, 31, null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147799f)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceAdapterUI", "Username empty & finish. scene=" + this.f147798e, null);
            finish();
            return;
        }
        String str = this.f147799f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "startRemittanceUI scene=" + this.f147798e + ", name=" + str, null);
        Intent intent2 = new Intent();
        ee4.a.e(this.f147803m, intent2);
        intent2.setClass(this, RemittanceOSRedirect.class);
        intent2.putExtra("receiver_name", str);
        intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f147798e);
        intent2.putExtra("pay_scene", 31);
        intent2.putExtra("pay_channel", this.f147800g);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startRemittanceOSUI", "(Ljava/lang/String;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startRemittanceOSUI", "(Ljava/lang/String;ILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        setResult(-1);
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f147798e == 3) {
            removeSceneEndListener(580);
        }
        if (this.f147798e == 7) {
            removeSceneEndListener(4708);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = n1Var instanceof com.tencent.mm.plugin.remittance.model.r0;
        if (z16) {
            this.f147802i = false;
        }
        if (i16 != 0 || i17 != 0) {
            setResult(0);
            M6(str);
            return true;
        }
        if (z16) {
            com.tencent.mm.plugin.remittance.model.r0 r0Var = (com.tencent.mm.plugin.remittance.model.r0) n1Var;
            if (this.f147798e == 1) {
                int i18 = r0Var.B;
                if (i18 == 0 && r0Var.A == 1) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", r0Var.C);
                    com.tencent.mm.wallet_core.ui.r1.W(this, intent);
                    finish();
                    return true;
                }
                if (i18 == 0 && r0Var.A == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "WPHK handle action_type 2", null);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(r0Var.D)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "handle action_type 2 jump_route_info is null", null);
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(r0Var.D, 0);
                            if (bArrDecode.length != 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "WPHK handle action_type 2, goto kinda common route", null);
                                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                                iTransmitKvDataCreate.putBinary("route_info", bArrDecode);
                                ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("commonRoute", iTransmitKvDataCreate, new d0(this));
                                return true;
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceAdapterUI", e16, "handle action_type 2 catch exception", new Object[0]);
                        }
                    }
                }
            }
            if (!com.tencent.mm.plugin.wallet_core.utils.k0.d(r0Var.E)) {
                L6(r0Var);
                return true;
            }
            com.tencent.mm.plugin.wallet_core.utils.k0 k0Var = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
            k0Var.b(r0Var.E, new e0(this, r0Var, k0Var));
            return true;
        }
        if (n1Var instanceof jf4.d) {
            mq4.x.f306284a = ((jf4.d) n1Var).K();
            N6(null, 31, null);
            return true;
        }
        if (!(n1Var instanceof com.tencent.mm.plugin.remittance.model.c0)) {
            return false;
        }
        com.tencent.mm.plugin.remittance.model.c0 c0Var = (com.tencent.mm.plugin.remittance.model.c0) n1Var;
        ha4 ha4Var = c0Var.f147489f;
        if (ha4Var.f400650d != 0) {
            M6(ha4Var.f400651e);
        } else {
            if (com.tencent.mm.plugin.wallet_core.utils.k0.e(ha4Var.f400658o)) {
                com.tencent.mm.plugin.wallet_core.utils.k0 k0Var2 = new com.tencent.mm.plugin.wallet_core.utils.k0(this);
                k0Var2.c(c0Var.f147489f.f400658o, new f0(this, k0Var2));
                return true;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(c0Var.f147489f.f400652f)) {
                Intent intent2 = new Intent();
                intent2.putExtra("rawUrl", c0Var.f147489f.f400652f);
                intent2.putExtra("pay_channel", this.f147800g);
                intent2.putExtra("pay_chat_type", getIntent().getIntExtra("chat_type", 0));
                intent2.putExtra("pay_send_type", getIntent().getIntExtra("send_type", 0));
                intent2.putExtra("pay_qrcode_session_type", getIntent().getIntExtra("qrcodeSessionType", 0));
                intent2.putExtra("pay_qrcode_session_name", getIntent().getStringExtra("qrcodeSessionName"));
                intent2.putExtra("pay_qrcode_timeline_objid", getIntent().getStringExtra("qrcodeTimelineObjId"));
                com.tencent.mm.wallet_core.ui.r1.W(this, intent2);
                finish();
                return true;
            }
            ha4 ha4Var2 = c0Var.f147489f;
            if (ha4Var2.f400664u) {
                String str2 = ha4Var2.f400665v;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    try {
                        byte[] bArrDecode2 = Base64.decode(str2, 0);
                        if (bArrDecode2.length != 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceAdapterUI", "WPHK handle NetSceneMerchantPayGetQRCodeInfo, goto kinda common route", null);
                            ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                            iTransmitKvDataCreate2.putBinary("route_info", bArrDecode2);
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("commonRoute", iTransmitKvDataCreate2, new g0(this));
                            return true;
                        }
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceAdapterUI", e17, "handle NetSceneMerchantPayGetQRCodeInfo catch exception", new Object[0]);
                    }
                }
            }
            ha4 ha4Var3 = c0Var.f147489f;
            Intent intent3 = new Intent();
            intent3.putExtra("payScene", 73);
            intent3.putExtra("payChannel", this.f147800g);
            intent3.putExtra("shopName", ha4Var3.f400653g);
            intent3.putExtra("shopHeadImgURL", ha4Var3.f400654h);
            intent3.putExtra("scanId", ha4Var3.f400655i);
            intent3.putExtra("shopAdName", ha4Var3.f400656m);
            intent3.putExtra("shopAddress", ha4Var3.f400657n);
            intent3.putExtra("amountBit", ha4Var3.f400659p);
            intent3.putExtra("key_shop_amount", ha4Var3.f400660q);
            intent3.putExtra("key_shop_desc", ha4Var3.f400661r);
            intent3.putExtra("qrcodeUrl", this.f147805o);
            intent3.putExtra("chat_type", getIntent().getIntExtra("chat_type", 0));
            intent3.putExtra("send_type", getIntent().getIntExtra("send_type", 0));
            intent3.putExtra("qrcodeSessionType", getIntent().getIntExtra("qrcodeSessionType", 0));
            intent3.putExtra("qrcodeSessionName", getIntent().getStringExtra("qrcodeSessionName"));
            intent3.putExtra("qrcodeTimelineObjId", getIntent().getStringExtra("qrcodeTimelineObjId"));
            intent3.putExtra("qrcode_sender_username", this.f147806p);
            intent3.putExtra("msg_svr_id", String.valueOf(this.f147811u));
            intent3.putExtra("merchantPayPayerDescRequired", ha4Var3.f400662s);
            intent3.putExtra("merchantPayPayerDescPlaceholder", ha4Var3.f400663t);
            Intent intent4 = new Intent(intent3);
            intent4.setClass(this, WalletMerchantPayUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent4);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startMerchantPayUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/remittance/ui/RemittanceAdapterUI", "startMerchantPayUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            setResult(-1);
            finish();
        }
        return true;
    }
}
