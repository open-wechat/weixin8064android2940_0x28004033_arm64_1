package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaGotoExternAppEvent;
import com.tencent.mm.autogen.events.PayLoopInterruptEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.modelpay.PayResp;
import com.tencent.mm.opensdk.modelpay.WXJointPay;
import com.tencent.mm.plugin.appbrand.jsapi.yd;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.model.n1;
import dl.gi;
import dl.r10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import rg0.j1;
import tw4.e1;
import wq4.st6;
import wq4.zt4;

@tw4.a(3)
/* loaded from: classes9.dex */
public class OrderHandlerUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f, reason: collision with root package name */
    public String f171026f;

    /* renamed from: g, reason: collision with root package name */
    public PayReq f171027g;

    /* renamed from: h, reason: collision with root package name */
    public PayResp f171028h;

    /* renamed from: i, reason: collision with root package name */
    public PayReq.Options f171029i;

    /* renamed from: r, reason: collision with root package name */
    public String f171035r;

    /* renamed from: x, reason: collision with root package name */
    public final IListener f171041x;

    /* renamed from: y, reason: collision with root package name */
    public final IListener f171042y;

    /* renamed from: e, reason: collision with root package name */
    public String f171025e = "MicroMsg.OrderHandlerUI";

    /* renamed from: m, reason: collision with root package name */
    public boolean f171030m = false;

    /* renamed from: n, reason: collision with root package name */
    public int f171031n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f171032o = "";

    /* renamed from: p, reason: collision with root package name */
    public boolean f171033p = false;

    /* renamed from: q, reason: collision with root package name */
    public long f171034q = 0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f171036s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f171037t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f171038u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f171039v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f171040w = false;

    public OrderHandlerUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f171041x = new IListener<WalletPayResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI.1
            {
                this.__eventId = 520089918;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
                OrderHandlerUI orderHandlerUI = OrderHandlerUI.this;
                if (walletPayResultEvent == null) {
                    m2.f(orderHandlerUI.f171025e, "event == null!!!", null);
                } else {
                    r10 r10Var = walletPayResultEvent.f52306g;
                    if (r10Var.f213973e) {
                        m2.f(orderHandlerUI.f171025e, "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                    } else {
                        orderHandlerUI.f171030m = true;
                        String str = orderHandlerUI.f171025e;
                        Integer numValueOf = Integer.valueOf(r10Var.f213971c);
                        Boolean boolValueOf = Boolean.valueOf(orderHandlerUI.f171033p);
                        String str2 = orderHandlerUI.f171035r;
                        String str3 = r10Var.f213972d;
                        Integer numValueOf2 = Integer.valueOf(r10Var.f213970b);
                        boolean z16 = x8.f182599a;
                        m2.e(str, "onPayEnd, isOk = %s notifyPay %s reqKey %s %s, manualresult %s, from %s", numValueOf, boolValueOf, str2, str3, numValueOf2, c4.b(true));
                        if (!orderHandlerUI.f171033p) {
                            int i16 = r10Var.f213970b;
                            if (i16 == 1000) {
                                if (!x8.K0(r10Var.f213972d) && r10Var.f213972d.equals(orderHandlerUI.f171035r)) {
                                    orderHandlerUI.finish();
                                }
                            } else if (i16 != 1001) {
                                if (x8.K0(r10Var.f213972d) || r10Var.f213972d.equals(orderHandlerUI.f171035r)) {
                                    if (r10Var.f213971c == -1) {
                                        PayResp payResp = orderHandlerUI.f171028h;
                                        payResp.errCode = 0;
                                        if (orderHandlerUI.f171040w) {
                                            payResp.returnKey = orderHandlerUI.f171032o;
                                        } else {
                                            Intent intent = r10Var.f213969a;
                                            if (intent != null) {
                                                Bundle extras = intent.getExtras();
                                                String string = extras.getString("intent_pay_app_url");
                                                orderHandlerUI.f171032o = extras.getString("intent_wap_pay_jump_url");
                                                orderHandlerUI.f171028h.returnKey = string;
                                            }
                                        }
                                    } else {
                                        orderHandlerUI.f171028h.errCode = -2;
                                    }
                                    if (orderHandlerUI.f171031n == 1) {
                                        orderHandlerUI.O6(orderHandlerUI, orderHandlerUI.f171032o);
                                    } else {
                                        j.a(orderHandlerUI, orderHandlerUI.f171026f, orderHandlerUI.f171028h, orderHandlerUI.f171029i);
                                    }
                                    orderHandlerUI.f171033p = true;
                                    orderHandlerUI.finish();
                                } else {
                                    m2.e(orderHandlerUI.f171025e, "pass notify this req1 %s req2 %s", r10Var.f213972d, orderHandlerUI.f171035r);
                                }
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.f171042y = new IListener<KindaGotoExternAppEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI.2
            {
                this.__eventId = -1268509959;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KindaGotoExternAppEvent kindaGotoExternAppEvent = (KindaGotoExternAppEvent) iEvent;
                OrderHandlerUI orderHandlerUI = OrderHandlerUI.this;
                String str = orderHandlerUI.f171025e;
                gi giVar = kindaGotoExternAppEvent.f51803g;
                m2.j(str, "KindaGotoExternAppEventCallback event.data.returnKey:%s, event.data.errcode\uff1a%d", giVar.f212929b, Integer.valueOf(giVar.f212928a));
                PayResp payResp = orderHandlerUI.f171028h;
                gi giVar2 = kindaGotoExternAppEvent.f51803g;
                payResp.returnKey = giVar2.f212929b;
                payResp.errCode = giVar2.f212928a;
                j.a(orderHandlerUI, orderHandlerUI.f171026f, payResp, orderHandlerUI.f171029i);
                orderHandlerUI.finish();
                return true;
            }
        };
    }

    public final void K6(int i16, String str, boolean z16) {
        if (this.f171031n != 1) {
            j.a(this, this.f171026f, this.f171028h, this.f171029i);
            finish();
        } else if (!TextUtils.isEmpty(this.f171032o) || !z16) {
            O6(this, this.f171032o);
            finish();
        } else {
            setContentViewVisibility(0);
            if (TextUtils.isEmpty(str)) {
                str = getString(R.string.l0g);
            }
            e1.F(this, str, null, false, new i(this));
        }
    }

    public final String L6() {
        String stringExtra = getIntent().getStringExtra("key_app_packagename_safe");
        String stringExtra2 = getIntent().getStringExtra(ConstantsAPI.APP_PACKAGE);
        String str = !x8.K0(stringExtra) ? stringExtra : stringExtra2;
        m2.j(this.f171025e, "getAppPayPackageName new\uff1a%s\uff0cold\uff1a%s,final\uff1a%s", stringExtra, stringExtra2, str);
        return str;
    }

    public final void M6() {
        mq4.e0 e0Var;
        if (!((mq4.p) bv4.n0.c(mq4.p.class)).canOpenKindaCashier(this)) {
            e1.x(this, getString(R.string.knf), "", getString(R.string.apu), new g(this));
            return;
        }
        synchronized (mq4.e0.class) {
            e0Var = mq4.d0.f306258a;
        }
        Object obj = Boolean.FALSE;
        HashMap map = e0Var.f306259a;
        if (map.containsKey("key_pay_offline_is_auth_doing")) {
            obj = map.get("key_pay_offline_is_auth_doing");
        }
        if (((Boolean) obj).booleanValue()) {
            e1.x(this, getString(R.string.knf), "", getString(R.string.apu), new h(this));
            return;
        }
        PayLoopInterruptEvent payLoopInterruptEvent = new PayLoopInterruptEvent();
        payLoopInterruptEvent.f51958g.f212829a = 1;
        payLoopInterruptEvent.e();
    }

    public final PayReq N6() {
        PayReq jointPayReq = c2.f(getIntent().getExtras(), "_wxapi_command_type", 0) == 27 ? new WXJointPay.JointPayReq() : new PayReq();
        jointPayReq.fromBundle(c2.e(getIntent()));
        return jointPayReq;
    }

    public final void O6(Context context, String str) {
        if (context == null) {
            m2.e(this.f171025e, "startOuterApp context == null", null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            m2.e(this.f171025e, "startOuterApp callbackUrl is empty", null);
            return;
        }
        m2.j(this.f171025e, "startOuterApp callbackUrl is " + str, null);
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        if (x8.I0(context, intent, true, false)) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/wallet_index/ui/OrderHandlerUI", "startOuterApp", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/wallet_index/ui/OrderHandlerUI", "startOuterApp", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (Exception e16) {
                m2.n(this.f171025e, e16, "", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String str = this.f171025e;
        Boolean boolValueOf = Boolean.valueOf(this.f171039v);
        boolean z16 = x8.f182599a;
        m2.j(str, "finish hasFinish %s %s", boolValueOf, c4.b(true));
        if (this.f171039v) {
            return;
        }
        this.f171039v = true;
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c8t;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j(this.f171025e, "onActivityResult resp %s, onPayEndCalled %s", this.f171028h, Boolean.valueOf(this.f171030m));
        if (intent != null) {
            int intExtra = intent.getIntExtra("key_pay_reslut_type", 0);
            if (intExtra == 1000) {
                m2.j(this.f171025e, "onActivityResult resp %s, onPayEndCalled %s payResultType %s", this.f171028h, Boolean.valueOf(this.f171030m), Integer.valueOf(intExtra));
                finish();
                return;
            } else if (intExtra == 1001) {
                return;
            }
        }
        if (this.f171028h == null || this.f171030m) {
            return;
        }
        m2.e(this.f171025e, "onActivityResult, onPayEnd not called", null);
        this.f171028h.errCode = -2;
        K6(0, "", false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m2.j(this.f171025e, "onConfigurationChanged", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f171025e = "MicroMsg.OrderHandlerUI@" + hashCode();
        this.f171034q = getIntent().getLongExtra("wallet_pay_key_check_time", -1L);
        setContentViewVisibility(8);
        n1.f200594a = System.currentTimeMillis();
        getController().H0(0);
        this.f171041x.alive();
        this.f171042y.alive();
        com.tencent.mm.wallet_core.b.a().getClass();
        this.f171036s = true;
        this.f171037t = true;
        com.tencent.mm.wallet_core.b bVarA = com.tencent.mm.wallet_core.b.a();
        bVarA.getClass();
        this.f171038u = bVarA.d(iw1.d0.clicfg_kinda_sns_app_pay_open_android, false);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).da();
        jd5.b.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.i();
        j1.n().f345592b.s(397, this);
        j1.i();
        j1.n().f345592b.s(2655, this);
        j1.i();
        j1.n().f345592b.s(yd.CTRL_INDEX, this);
        this.f171041x.dead();
        this.f171042y.dead();
        super.onDestroy();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:23|(2:25|(2:29|30))|31|(1:33)(1:34)|35|(2:37|(2:39|40)(2:41|(2:43|44)))(10:(1:46)|48|93|49|95|50|57|(1:59)(1:60)|61|(6:67|(3:69|(1:73)|(2:80|81))|82|(2:85|(1:87)(2:88|(1:90)))|91|92)(2:65|66))|47|48|93|49|95|50|57|(0)(0)|61|(1:63)|67|(0)|82|(0)|91|92) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01b4, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b6, code lost:
    
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01b7, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b8, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n(r14.f171025e, r3, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0278  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 687
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_index.ui.OrderHandlerUI.onResume():void");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        if (n1Var.getType() == 397 || n1Var.getType() == 2655 || n1Var.getType() == 283) {
            PayInfo payInfo = new PayInfo();
            if (this.f171031n == 1) {
                payInfo.f181649e = 36;
            } else {
                payInfo.f181649e = 2;
            }
            j1.i();
            j1.n().f345592b.s(n1Var.getType(), this);
            m2.j(this.f171025e, "onSceneEnd, errType = " + i16 + ", errCode = " + i17, null);
            com.tencent.mm.protobuf.f fVar = ((eg4.k) n1Var).f221218e.f66621b.f66604a;
            zt4 zt4Var = (zt4) fVar;
            this.f171032o = zt4Var == null ? null : zt4Var.f416374h;
            if (i16 == 4 && i17 == -5) {
                m2.e(this.f171025e, "onSceneEnd, auth access denied", null);
                this.f171028h.errCode = -1;
                K6(i17, str, true);
                int i18 = payInfo.f181649e;
                PayReq payReq = this.f171027g;
                a2.b(i18, payReq != null ? payReq.prepayId : "", i17);
                return;
            }
            if (i16 != 0 || i17 != 0) {
                m2.e(this.f171025e, "onSceneEnd,  PayAuthApp is failed!", null);
                this.f171028h.errCode = -1;
                K6(i17, str, true);
                int i19 = payInfo.f181649e;
                PayReq payReq2 = this.f171027g;
                a2.b(i19, payReq2 != null ? payReq2.prepayId : "", i17);
                return;
            }
            zt4 zt4Var2 = (zt4) fVar;
            int i26 = zt4Var2 == null ? -1 : zt4Var2.f416371e;
            zt4 zt4Var3 = (zt4) fVar;
            String str2 = zt4Var3 == null ? null : zt4Var3.f416372f;
            zt4 zt4Var4 = (zt4) fVar;
            String str3 = zt4Var4 == null ? null : zt4Var4.f416373g;
            zt4 zt4Var5 = (zt4) fVar;
            String str4 = zt4Var5 == null ? null : zt4Var5.f416370d;
            zt4 zt4Var6 = (zt4) fVar;
            st6 st6Var = zt4Var6 == null ? null : zt4Var6.f416375i;
            m2.j(this.f171025e, "onSceneEnd, respErrCode = %d, respErrMsg = %s, respPrepayId = %s, respAppSource = %s", Integer.valueOf(i26), str2, str3, str4);
            if (x8.K0(str3)) {
                m2.e(this.f171025e, "onSceneEnd, respPrepayId is null", null);
                this.f171028h.errCode = -1;
                K6(i17, str, true);
                return;
            }
            a2.b(payInfo.f181649e, str3, i17);
            if (st6Var == null || x8.K0(st6Var.f410161d)) {
                PayReq payReq3 = this.f171027g;
                payInfo.f181656o = payReq3.appId;
                payInfo.f181654m = str3;
                payInfo.f181658q = payReq3.partnerId;
                payInfo.f181657p = str4;
                payInfo.f181661t = str2;
                if (this.f171034q > 0) {
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    g0Var.idkeyStat(641L, 1L, 1L, true);
                    g0Var.idkeyStat(641L, 2L, System.currentTimeMillis() - this.f171034q, true);
                    if (payInfo.f181662u == null) {
                        payInfo.f181662u = new Bundle();
                    }
                    payInfo.f181662u.putLong("wallet_pay_key_check_time", this.f171034q);
                }
                mq4.z.e(this, payInfo, 123);
            } else {
                this.f171040w = true;
                Intent intent = new Intent();
                intent.putExtra("prepayId", str3);
                intent.putExtra("is_jsapi_offline_pay", false);
                intent.putExtra("pay_gate_url", st6Var.f410161d);
                intent.putExtra("need_dialog", st6Var.f410163f);
                intent.putExtra("dialog_text", st6Var.f410164g);
                intent.putExtra("max_count", st6Var.f410162e.f400957e);
                intent.putExtra("inteval_time", st6Var.f410162e.f400956d);
                intent.putExtra("default_wording", st6Var.f410162e.f400958f);
                oq4.l.k(this, "wallet_core", ".ui.WalletMixOrderInfoUI", intent, true);
            }
            this.f171035r = str3;
            this.f171030m = false;
        }
    }
}
