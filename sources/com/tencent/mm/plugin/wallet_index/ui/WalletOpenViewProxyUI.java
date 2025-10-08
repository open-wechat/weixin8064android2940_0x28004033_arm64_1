package com.tencent.mm.plugin.wallet_index.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.JsApiOpenC2CTransferMsgViewEvent;
import com.tencent.mm.autogen.events.WCPayStartBalanceFetchEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayHongBaoRefundClickReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.remittance.ui.RemittanceJsapiConfirmEvent;
import com.tencent.mm.plugin.wallet.balance.model.lqt.b3;
import com.tencent.mm.plugin.wallet.balance.model.lqt.e3;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtPlanAddUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.xh;
import gl.d4;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import r53.i3;
import rg0.j1;
import wq4.e34;
import wq4.up4;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletOpenViewProxyUI extends WalletBaseUI {

    /* renamed from: h */
    public static final /* synthetic */ int f171080h = 0;

    /* renamed from: e */
    public com.tencent.mm.plugin.wallet.balance.ui.lqt.d f171081e;

    /* renamed from: f */
    public xe4.f f171082f;

    /* renamed from: g */
    public Map f171083g = new HashMap();

    public static void P6(String str) {
        if (x8.K0(str)) {
            return;
        }
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_LQT_VERSION_INT_SYNC;
        m2.j("MicroMsg.WalletOpenViewProxyUI", "LQTVersion Old: %s New: %s", r2VarD.m(y2Var, 0), str);
        j1.u().d().x(y2Var, Integer.valueOf(x8.D1(str, 0)));
    }

    public final void L6(boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("closeWebView", (String) ((HashMap) this.f171083g).get("closeWebView"));
        if (z16) {
            setResult(-1, intent);
        } else {
            setResult(0, intent);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        f0 f0Var = new f0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(f0Var, 50L, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v75, types: [int] */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v82 */
    public final void M6(String str) {
        int iO;
        boolean z16 = true;
        if (x8.K0(str)) {
            m2.s("MicroMsg.WalletOpenViewProxyUI", "func[handleOpenView] packageExt null or nil", null);
        } else {
            String str2 = (String) ((HashMap) this.f171083g).get("openview");
            if ("open_wcpay_biz_view".equals(str2)) {
                mq4.z.d(getContext(), null);
            } else {
                if ("open_wcpay_hbrefund".equals(str2)) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("refund_open_from", 3);
                    iTransmitKvDataCreate.putString("refund_json", this.f171082f.b());
                    iTransmitKvDataCreate.putString("refund_lingqian_title", this.f171082f.f422882d);
                    iTransmitKvDataCreate.putString("refund_lingqian_desc", this.f171082f.f422883e);
                    iTransmitKvDataCreate.putString("refund_origin_title", this.f171082f.f422884f);
                    iTransmitKvDataCreate.putString("refund_origin_desc", this.f171082f.f422885g);
                    iTransmitKvDataCreate.putString("top_tip", this.f171082f.f422886h);
                    iTransmitKvDataCreate.putString("refund_time_title", this.f171082f.f422887i);
                    WCPayHongBaoRefundClickReportStruct wCPayHongBaoRefundClickReportStruct = new WCPayHongBaoRefundClickReportStruct();
                    j1.i();
                    int i16 = x8.B0(((Long) j1.u().d().m(y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, 0L)).longValue() & 3, 2L) ? 2 : 1;
                    iTransmitKvDataCreate.putBool("is_return_to_lq", i16 == 1);
                    ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("hongbaoRefundWay", iTransmitKvDataCreate, new h0(this));
                    wCPayHongBaoRefundClickReportStruct.f59169f = 3L;
                    wCPayHongBaoRefundClickReportStruct.f59167d = i16;
                    wCPayHongBaoRefundClickReportStruct.k();
                } else if ("open_wallet_delay_transfer_setting_ui".equals(str2)) {
                    com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
                    bVarA.getClass();
                    boolean zC = bVarA.c(iw1.c0.clicfg_pay_delay_transfer_kinda_switch, false);
                    com.tencent.mm.wallet_core.b bVarA2 = com.tencent.mm.wallet_core.b.a();
                    bVarA2.getClass();
                    ?? r06 = zC;
                    if (bVarA2.c(iw1.c0.clicfg_pay_delay_transfer_flutter_switch, false)) {
                        r06 = 2;
                    }
                    m2.j("MicroMsg.WalletOpenViewProxyUI", "func[handleOpenView] do open wallet_delay_transfer_setting_ui\uff0copenType \uff1a%s", Integer.valueOf((int) r06));
                    if (r06 == 1) {
                        ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                        iTransmitKvDataCreate2.putBool("isOpenFlutter", false);
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("delayTransferUseCase", iTransmitKvDataCreate2, new j0(this));
                        return;
                    } else if (r06 == 2) {
                        ITransmitKvData iTransmitKvDataCreate3 = ITransmitKvData.create();
                        iTransmitKvDataCreate3.putBool("isOpenFlutter", true);
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("delayTransferUseCase", iTransmitKvDataCreate3, new l0(this));
                        return;
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("key_scene", 1);
                        oq4.l.j(getContext(), "wallet", ".pwd.ui.WalletDelayTransferSettingUI", intent, null);
                    }
                } else if ("open_wcpay_balance_view".equals(str2)) {
                    mq4.z.a(getContext(), 0);
                } else if ("open_wcpay_order_detail_view".equals(str2)) {
                    Intent intent2 = new Intent();
                    intent2.putExtra("trans_id", (String) ((HashMap) this.f171083g).get("trans_id"));
                    intent2.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
                    if (((HashMap) this.f171083g).containsKey("bill_id")) {
                        intent2.putExtra("bill_id", (String) ((HashMap) this.f171083g).get("bill_id"));
                    }
                    oq4.l.j(getContext(), "order", ".ui.MallOrderTransactionInfoUI", intent2, null);
                } else if ("open_wcpay_f2f_receive_detail".equals(str2)) {
                    Intent intent3 = new Intent();
                    intent3.putExtra("key_timestamp", x8.U((String) ((HashMap) this.f171083g).get("fromtimestamp"), 0L));
                    intent3.putExtra("key_from_scene", 1);
                    oq4.l.j(getContext(), "collect", ".ui.CollectBillUI", intent3, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 2);
                } else if ("open_wcpay_grouppay_detail".equals(str2)) {
                    Intent intent4 = new Intent();
                    intent4.putExtra("bill_no", (String) ((HashMap) this.f171083g).get("billno"));
                    intent4.putExtra("chatroom", (String) ((HashMap) this.f171083g).get("groupid"));
                    intent4.putExtra("key_sign", (String) ((HashMap) this.f171083g).get("sign"));
                    intent4.putExtra("key_ver", (String) ((HashMap) this.f171083g).get("ver"));
                    intent4.putExtra("enter_scene", 5);
                    oq4.l.j(getContext(), "aa", ".ui.PaylistAAUI", intent4, null);
                } else if ("open_wcpay_t2bc_detail".equals(str2)) {
                    String str3 = (String) ((HashMap) this.f171083g).get("transfer_bill_id");
                    if (!((mq4.p) bv4.n0.c(mq4.p.class)).tryStartTransferToBankDetailUseCase(str3, null)) {
                        Intent intent5 = new Intent();
                        intent5.putExtra("key_transfer_bill_id", str3);
                        intent5.putExtra("key_enter_scene", 1);
                        oq4.l.j(getContext(), "remittance", ".bankcard.ui.BankRemitDetailUI", intent5, null);
                    }
                } else if ("open_honey_pay_home".equals(str2)) {
                    if (dy2.h.g()) {
                        ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("HoneyPayPayerUseCase", ITransmitKvData.create(), new m0(this));
                    } else {
                        oq4.l.j(getContext(), "honey_pay", ".ui.HoneyPayMainUI", new Intent(), null);
                    }
                } else {
                    if ("open_honey_pay_card_back".equals(str2)) {
                        if (dy2.h.g()) {
                            ITransmitKvData iTransmitKvDataCreate4 = ITransmitKvData.create();
                            iTransmitKvDataCreate4.putString("card_id", (String) ((HashMap) this.f171083g).get("card_id"));
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("honeyPayCardBackUseCase", iTransmitKvDataCreate4, new n0(this));
                        } else {
                            Intent intent6 = new Intent();
                            intent6.putExtra("key_card_no", (String) ((HashMap) this.f171083g).get("card_id"));
                            oq4.l.j(getContext(), "honey_pay", ".ui.HoneyPayCardBackUI", intent6, null);
                        }
                        rd5.u0 u0Var = rd5.t0.f344539d;
                        o0 o0Var = new o0(this, true);
                        rd5.t0 t0Var = (rd5.t0) u0Var;
                        t0Var.getClass();
                        t0Var.z(o0Var, 500L, false);
                        return;
                    }
                    if ("open_honey_pay_user_detail".equals(str2)) {
                        Intent intent7 = new Intent();
                        intent7.putExtra("key_is_payer", false);
                        intent7.putExtra("key_card_no", (String) ((HashMap) this.f171083g).get("card_id"));
                        oq4.l.j(getContext(), "honey_pay", ".ui.HoneyPayProxyUI", intent7, null);
                        rd5.u0 u0Var2 = rd5.t0.f344539d;
                        p0 p0Var = new p0(this, true);
                        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
                        t0Var2.getClass();
                        t0Var2.z(p0Var, 500L, false);
                        return;
                    }
                    if ("open_wcpay_t2bc_view".equals(str2)) {
                        if (!((mq4.p) bv4.n0.c(mq4.p.class)).tryStartTransferToBankUseCase(null, null)) {
                            oq4.l.j(getContext(), "remittance", ".bankcard.ui.BankRemitBankcardInputUI", new Intent(), null);
                        }
                    } else if ("open_wcpay_fetch_balance_view".equals(str2)) {
                        WCPayStartBalanceFetchEvent wCPayStartBalanceFetchEvent = new WCPayStartBalanceFetchEvent();
                        wCPayStartBalanceFetchEvent.f52290g.f212360a = getContext();
                        wCPayStartBalanceFetchEvent.e();
                    } else if ("open_wcpay_wallet_lock_view".equals(str2)) {
                        Intent intent8 = new Intent();
                        intent8.putExtra("wallet_lock_jsapi_scene", (String) ((HashMap) this.f171083g).get("entry_scene"));
                        if (((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).da()) {
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletLockSettingUseCase(this, intent8, new q0(this));
                        } else {
                            ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().l(this, intent8);
                        }
                    } else if ("open_wcpay_security_setting_view".equals(str2)) {
                        Intent intent9 = new Intent();
                        intent9.putExtra("wallet_lock_jsapi_scene", (String) ((HashMap) this.f171083g).get("entry_scene"));
                        if (com.tencent.mm.wallet_core.b.a().e()) {
                            ((mq4.p) bv4.n0.c(mq4.p.class)).startPaySecurityUseCase(x8.D1((String) ((HashMap) this.f171083g).get("entry_scene"), 0), new r0(this));
                        } else {
                            oq4.l.j(this, "wallet", ".pwd.ui.WalletSecuritySettingUI", intent9, null);
                        }
                    } else if ("open_wcpay_c2c_message_view".equals(str2)) {
                        Map map = this.f171083g;
                        if (map != null && ((iO = x8.O((String) ((HashMap) map).get("bizType"), -1)) == 1 || iO == 7)) {
                            String str4 = (String) ((HashMap) this.f171083g).get("bizId");
                            String str5 = (String) ((HashMap) this.f171083g).get(d4.COL_USERNAME);
                            long jU = x8.U((String) ((HashMap) this.f171083g).get("createTime"), -1L);
                            m2.j("MicroMsg.WalletOpenViewProxyUI", "view open c2c message view, bizType: %s, bizId: %s, username: %s, createTime: %s", Integer.valueOf(iO), str4, str5, Long.valueOf(jU));
                            JsApiOpenC2CTransferMsgViewEvent jsApiOpenC2CTransferMsgViewEvent = new JsApiOpenC2CTransferMsgViewEvent();
                            xh xhVar = jsApiOpenC2CTransferMsgViewEvent.f51794g;
                            xhVar.f214576b = str4;
                            xhVar.f214577c = str5;
                            xhVar.f214578d = Long.valueOf(jU);
                            jsApiOpenC2CTransferMsgViewEvent.e();
                        }
                    } else if ("open_lqt_auto_planindex_view".equals(str2)) {
                        oq4.l.j(getContext(), "wallet", ".balance.ui.lqt.WalletLqtPlanBeforeHomeUI", new Intent(), null);
                    } else if ("open_wcpay_hk_f2f".equals(str2)) {
                        Intent intent10 = new Intent();
                        intent10.putExtra("key_from_scene", 1);
                        oq4.l.j(getContext(), "collect", ".ui.CollectHKMainUI", intent10, null);
                    } else if ("open_lqt_auto_planadd_view".equals(str2)) {
                        Intent intent11 = new Intent(this, (Class<?>) WalletLqtPlanAddUI.class);
                        intent11.putExtra("key_mode", 1);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent11);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/wallet_index/ui/WalletOpenViewProxyUI", "handleOpenView", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/wallet_index/ui/WalletOpenViewProxyUI", "handleOpenView", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } else if ("open_wcpay_lqt_save".equals(str2)) {
                        b3.c((String) ((HashMap) this.f171083g).get("trace_info"));
                        String str6 = (String) ((HashMap) this.f171083g).get("operate_id");
                        Dialog dialogE = b2.e(getContext(), false, false, null);
                        P6((String) ((HashMap) this.f171083g).get("lqt_fund_agent_entity"));
                        new com.tencent.mm.plugin.wallet.balance.model.lqt.z().j().s(new e0(this, dialogE, str, str6));
                        z16 = false;
                    } else if ("open_wcpay_grouppay_introview".equals(str2)) {
                        String str7 = (String) ((HashMap) this.f171083g).get("amount");
                        String strDecode = (String) ((HashMap) this.f171083g).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        Intent intent12 = new Intent();
                        intent12.putExtra("amount", str7);
                        if (!x8.K0(strDecode)) {
                            strDecode = URLDecoder.decode(strDecode);
                            intent12.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strDecode);
                        }
                        intent12.putExtra("enter_scene", 5);
                        m2.j("MicroMsg.WalletOpenViewProxyUI", "view open grouppay, amount: %s, title: %s", str7, strDecode);
                        oq4.l.j(this, "aa", ".ui.AAEntranceUI", intent12, null);
                    } else if ("open_transfer_operation_result_view".equals(str2)) {
                        new RemittanceJsapiConfirmEvent().b(getContext().getMainLooper());
                    }
                }
            }
        }
        Intent intent13 = new Intent();
        intent13.putExtra("closeWebView", (String) ((HashMap) this.f171083g).get("closeWebView"));
        setResult(-1, intent13);
        if (z16) {
            finish();
        }
    }

    public final void N6() {
        r1 r1Var = new r1(this);
        r1Var.g(getString(R.string.i0_));
        r1Var.k(getResources().getColor(R.color.aaq));
        r1Var.m(R.string.fz1);
        r1Var.l(new g0(this));
        r1Var.o();
    }

    public final void O6(Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        m2.j("MicroMsg.WalletOpenViewProxyUI", "start LQTDetail", null);
        if (((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInMMProcess(getContext())) {
            return;
        }
        oq4.l.j(getContext(), "wallet", ".balance.ui.lqt.WalletLqtDetailUI", intent, null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 563) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                m2.j("MicroMsg.WalletOpenViewProxyUI", "select chatroom\uff1a%s", stringExtra);
                String str = (String) ((HashMap) this.f171083g).get("amount");
                String strDecode = (String) ((HashMap) this.f171083g).get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                Intent intent2 = new Intent();
                intent2.putExtra("amount", str);
                if (!x8.K0(strDecode)) {
                    strDecode = URLDecoder.decode(strDecode);
                    intent2.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strDecode);
                }
                if (!x8.K0(stringExtra)) {
                    intent2.putExtra("chatroom_name", stringExtra);
                }
                intent2.putExtra("enter_scene", 5);
                oq4.l.j(getContext(), "aa", ".ui.LaunchAAUI", intent2, null);
                m2.j("MicroMsg.WalletOpenViewProxyUI", "view open grouppay, amount: %s, title: %s", str, strDecode);
            }
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Map map;
        String str;
        String str2;
        String[] strArrSplit;
        super.onCreate(bundle);
        setContentViewVisibility(8);
        this.f171081e = new com.tencent.mm.plugin.wallet.balance.ui.lqt.d(this);
        String stringExtra = getIntent().getStringExtra("packageExt");
        m2.j("MicroMsg.WalletOpenViewProxyUI", "packageExt:%s", stringExtra);
        this.f171083g = new HashMap();
        boolean z16 = true;
        if (!x8.K0(stringExtra) && (strArrSplit = stringExtra.split("&")) != null && strArrSplit.length > 0) {
            for (int i16 = 0; i16 < strArrSplit.length; i16++) {
                if (!x8.K0(strArrSplit[i16])) {
                    String[] strArrSplit2 = strArrSplit[i16].split("=");
                    if (strArrSplit2.length == 2 && !x8.K0(strArrSplit2[0])) {
                        ((HashMap) this.f171083g).put(strArrSplit2[0], strArrSplit2[1]);
                    }
                }
            }
        }
        String str3 = (String) ((HashMap) this.f171083g).get("trace_info");
        if (!x8.K0(str3)) {
            b3.c(str3);
        }
        addSceneEndListener(2996);
        addSceneEndListener(580);
        addSceneEndListener(385);
        addSceneEndListener(1477);
        if ("jumpToWCPayMessage".equals(getIntent().getStringExtra("jsapiName"))) {
            if (!"open_wcpay_c2c_message_view".equals((String) ((HashMap) this.f171083g).get("openview")) || (map = this.f171083g) == null) {
                z16 = false;
            } else {
                int iO = x8.O((String) ((HashMap) map).get("bizType"), -1);
                if (iO == 6) {
                    try {
                        str = (String) ((HashMap) this.f171083g).get(d4.COL_USERNAME);
                        str2 = (String) ((HashMap) this.f171083g).get("msgsvrid");
                    } catch (Exception e16) {
                        m2.n("MicroMsg.WalletOpenViewProxyUI", e16, "jump to merchant code fail!", new Object[0]);
                    }
                    if (x8.K0(str2)) {
                        m2.e("MicroMsg.WalletOpenViewProxyUI", "jump to merchant code fail! msgSvrId is null", null);
                        z16 = false;
                    } else {
                        i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(str, Long.parseLong(str2));
                        if (i8VarH2.getMsgId() > 0) {
                            m2.j("MicroMsg.WalletOpenViewProxyUI", "jump to merchant code", null);
                            oq4.l.u(this, ".ui.chatting.ChattingUI", new Intent().putExtra("Chat_User", str).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", i8VarH2.getMsgId()).putExtra("need_hight_item", true), null);
                            L6(true);
                        } else {
                            m2.j("MicroMsg.WalletOpenViewProxyUI", "jump to merchant code fail!, cannot find local msg", null);
                            N6();
                        }
                    }
                } else if (iO == 1) {
                    String str4 = (String) ((HashMap) this.f171083g).get("bizId");
                    String str5 = (String) ((HashMap) this.f171083g).get(d4.COL_USERNAME);
                    long jU = x8.U((String) ((HashMap) this.f171083g).get("createTime"), -1L);
                    m2.j("MicroMsg.WalletOpenViewProxyUI", "handleAppBrandView view open c2c message view, bizId: %s, username: %s, createTime: %s", str4, str5, Long.valueOf(jU));
                    JsApiOpenC2CTransferMsgViewEvent jsApiOpenC2CTransferMsgViewEvent = new JsApiOpenC2CTransferMsgViewEvent();
                    xh xhVar = jsApiOpenC2CTransferMsgViewEvent.f51794g;
                    xhVar.f214576b = str4;
                    xhVar.f214577c = str5;
                    xhVar.f214578d = Long.valueOf(jU);
                    xhVar.f214575a = this;
                    if (rk3.p.da().aa(jsApiOpenC2CTransferMsgViewEvent, false)) {
                        L6(true);
                    } else {
                        N6();
                    }
                } else {
                    m2.e("MicroMsg.WalletOpenViewProxyUI", "undefine bizType:%s", Integer.valueOf(iO));
                    z16 = false;
                }
            }
            if (z16) {
                return;
            }
            L6(false);
            return;
        }
        if (getIntent() == null) {
            setResult(0);
            finish();
            return;
        }
        String str6 = (String) ((HashMap) this.f171083g).get("openview");
        String stringExtra2 = getIntent().getStringExtra("appId");
        String stringExtra3 = getIntent().getStringExtra("timeStamp");
        String stringExtra4 = getIntent().getStringExtra("nonceStr");
        String stringExtra5 = getIntent().getStringExtra("packageExt");
        String stringExtra6 = getIntent().getStringExtra("paySignature");
        if ("open_wcpay_f2f_receive_detail".equals(str6)) {
            doSceneForceProgress(new jf4.a0(stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6));
            return;
        }
        if ("open_wcpay_grouppay_detail".equals(str6) || "open_wcpay_hk_f2f".equals(str6) || "open_wallet_delay_transfer_setting_ui".equals(str6)) {
            M6(stringExtra5);
            return;
        }
        if (!"open_wcpay_lqt_detail".equals(str6)) {
            if ("redenvelopes_getshowresouces_and_move_to_root".equals(str6)) {
                m2.j("MicroMsg.WalletOpenViewProxyUI", "receive envelope", null);
                ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Hb(true, true);
                setResult(-1);
                finish();
                return;
            }
            if ("open_wcpay_hbrefund".equals(str6)) {
                doSceneForceProgress(new xe4.h());
                return;
            } else {
                doSceneForceProgress(new jf4.d(stringExtra2, stringExtra3, stringExtra4, stringExtra5, getIntent().getStringExtra("signtype"), stringExtra6, getIntent().getStringExtra("url"), 4, "openWCPaySpecificView", getIntent().getIntExtra("pay_channel", 0)));
                return;
            }
        }
        m2.j("MicroMsg.WalletOpenViewProxyUI", "open lqt detail ui", null);
        if (this.f171083g != null) {
            new Intent().putExtra("key_account_type", 1);
            String str7 = (String) ((HashMap) this.f171083g).get("ecardtype");
            String str8 = (String) ((HashMap) this.f171083g).get("extradata");
            String str9 = (String) ((HashMap) this.f171083g).get("need_open_lqb");
            P6((String) ((HashMap) this.f171083g).get("lqt_fund_agent_entity"));
            m2.j("MicroMsg.WalletOpenViewProxyUI", "open lqt detail ui, ecardtype: %s, extradata: %s, need_open_lqb: %s", str7, str8, str9);
            if (x8.O(str9, 0) == 1) {
                if (x8.K0(str7)) {
                    str7 = "WEB_DEBIT";
                }
                doSceneForceProgress(new e3(str7, str8));
            } else {
                int iO2 = x8.O((String) ((HashMap) this.f171083g).get("auto_jump_charge_setting"), 0);
                int iO3 = x8.O((String) ((HashMap) this.f171083g).get("show_open_toast"), 0);
                Intent intent = new Intent();
                if (iO2 == 1) {
                    intent.putExtra("show_open_toast", iO3);
                    oq4.l.j(getContext(), "wallet", ".balance.ui.lqt.WalletLqtBalanceAutoTransferUI", intent, null);
                } else {
                    O6(intent);
                }
                setResult(-1);
                finish();
            }
        } else {
            O6(null);
            setResult(-1);
            finish();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(663L, 18L, 1L, false);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(580);
        removeSceneEndListener(385);
        removeSceneEndListener(2996);
        removeSceneEndListener(1477);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.WalletOpenViewProxyUI", "onSceneEnd, errType: %s, errCode: %s, errMsg: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (i16 != 0 || i17 != 0) {
            setResult(0);
            finish();
            return true;
        }
        if (n1Var instanceof jf4.d) {
            mq4.x.f306284a = ((jf4.d) n1Var).K();
            M6(getIntent().getStringExtra("packageExt"));
            return true;
        }
        if (n1Var instanceof jf4.a0) {
            M6(getIntent().getStringExtra("packageExt"));
            return true;
        }
        if (!(n1Var instanceof e3)) {
            if (n1Var instanceof xe4.h) {
                this.f171082f = ((xe4.h) n1Var).K();
                j1.u().d().x(y2.USERINFO_WALLET_HB_REFUND_CONFIG_REFACTOR_STRING_SYNC, this.f171082f.b());
                M6(getIntent().getStringExtra("packageExt"));
            }
            return false;
        }
        up4 up4Var = ((e3) n1Var).f167603d;
        m2.j("MicroMsg.WalletOpenViewProxyUI", "on open lqb account scene end, retcode: %s, regmsg: %s", Integer.valueOf(up4Var.f411841d), up4Var.f411842e);
        e34 e34Var = up4Var.f411843f;
        if (e34Var != null) {
            this.f171081e.a(e34Var, null);
        }
        if (up4Var.f411841d == 0) {
            Intent intent = new Intent();
            intent.putExtra("key_account_type", 2);
            O6(intent);
            setResult(-1);
        } else if (up4Var.f411843f == null) {
            co.a.makeText(this, up4Var.f411842e, 1).show();
            setResult(0);
        }
        finish();
        return true;
    }
}
