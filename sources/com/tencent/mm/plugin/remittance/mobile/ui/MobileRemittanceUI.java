package com.tencent.mm.plugin.remittance.mobile.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MobilePayCheckEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhoneActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTransferToPhonePlaceOrderExceptionReportStruct;
import com.tencent.mm.plugin.remittance.mobile.cgi.NetSceneMobileRemitGetRecvInfo$DelayOptionParcel;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.au3;
import wq4.gc6;
import wq4.h00;
import wq4.l90;
import wq4.lc5;
import wq4.mc5;
import wq4.sb6;

/* loaded from: classes10.dex */
public class MobileRemittanceUI extends MobileRemitBaseUI {

    /* renamed from: l1 */
    public static final /* synthetic */ int f147303l1 = 0;
    public TextView A;
    public TextView B;
    public View C;
    public TextView D;
    public CdnImageView E;
    public WalletFormView F;
    public RelativeLayout G;
    public TextView H;
    public RelativeLayout I;

    /* renamed from: J */
    public LinearLayout f147304J;
    public TextView K;
    public TextView L;
    public RelativeLayout M;
    public TextView N;
    public String P;
    public double Q;
    public String R;
    public int S;
    public String V;
    public Intent W;

    /* renamed from: e */
    public String f147305e;

    /* renamed from: f */
    public String f147306f;

    /* renamed from: g */
    public String f147307g;

    /* renamed from: h */
    public String f147308h;

    /* renamed from: i */
    public String f147309i;

    /* renamed from: m */
    public String f147310m;

    /* renamed from: n */
    public int f147311n;

    /* renamed from: p */
    public String f147313p;

    /* renamed from: q */
    public String f147315q;

    /* renamed from: r */
    public String f147316r;

    /* renamed from: s */
    public String f147317s;

    /* renamed from: t */
    public String f147318t;

    /* renamed from: u */
    public int f147319u;

    /* renamed from: v */
    public String f147320v;

    /* renamed from: w */
    public ScrollView f147321w;

    /* renamed from: x */
    public WcPayKeyboard f147322x;

    /* renamed from: y */
    public LinearLayout f147324y;

    /* renamed from: z */
    public TextView f147326z;

    /* renamed from: o */
    public final List f147312o = new ArrayList();
    public int T = 0;
    public int U = 0;
    public final Map X = new HashMap();
    public final Map Y = new HashMap();
    public final IListener Z = new IListener<MobilePayCheckEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.remittance.mobile.ui.MobileRemittanceUI.1
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 251598728;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String str = ((MobilePayCheckEvent) iEvent).f51843g.f214256a;
            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "MobilePayCheckEvent reqKey:%s", str);
            MobileRemittanceUI mobileRemittanceUI = MobileRemittanceUI.this;
            HashMap map = (HashMap) mobileRemittanceUI.X;
            b2 b2Var = (b2) map.get(str);
            map.size();
            if (b2Var == null) {
                m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "no data for: %s", str);
            } else {
                rg0.j1.d().g(new zk3.j(str, b2Var.f147336a, b2Var.f147337b, b2Var.f147338c, b2Var.f147339d, b2Var.f147340e, b2Var.f147341f, b2Var.f147342g));
            }
            Map map2 = mobileRemittanceUI.Y;
            if (map2 == null || !((HashMap) map2).containsKey(str)) {
                return false;
            }
            b2 b2Var2 = (b2) ((HashMap) mobileRemittanceUI.X).get(str);
            String str2 = b2Var2 != null ? b2Var2.f147336a : "";
            if (((Boolean) ((HashMap) map2).get(str)).booleanValue()) {
                mobileRemittanceUI.P6(7, str2);
                return false;
            }
            mobileRemittanceUI.P6(6, str2);
            return false;
        }
    };

    /* renamed from: p0 */
    public int f147314p0 = 0;

    /* renamed from: x0 */
    public final Runnable f147323x0 = new e1(this);

    /* renamed from: y0 */
    public final al3.a f147325y0 = new l1(this);

    /* renamed from: com.tencent.mm.plugin.remittance.mobile.ui.MobileRemittanceUI$1 */
    public class AnonymousClass1 extends IListener<MobilePayCheckEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 251598728;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String str = ((MobilePayCheckEvent) iEvent).f51843g.f214256a;
            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "MobilePayCheckEvent reqKey:%s", str);
            MobileRemittanceUI mobileRemittanceUI = MobileRemittanceUI.this;
            HashMap map = (HashMap) mobileRemittanceUI.X;
            b2 b2Var = (b2) map.get(str);
            map.size();
            if (b2Var == null) {
                m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "no data for: %s", str);
            } else {
                rg0.j1.d().g(new zk3.j(str, b2Var.f147336a, b2Var.f147337b, b2Var.f147338c, b2Var.f147339d, b2Var.f147340e, b2Var.f147341f, b2Var.f147342g));
            }
            Map map2 = mobileRemittanceUI.Y;
            if (map2 == null || !((HashMap) map2).containsKey(str)) {
                return false;
            }
            b2 b2Var2 = (b2) ((HashMap) mobileRemittanceUI.X).get(str);
            String str2 = b2Var2 != null ? b2Var2.f147336a : "";
            if (((Boolean) ((HashMap) map2).get(str)).booleanValue()) {
                mobileRemittanceUI.P6(7, str2);
                return false;
            }
            mobileRemittanceUI.P6(6, str2);
            return false;
        }
    }

    public static void M6(MobileRemittanceUI mobileRemittanceUI) {
        if (x8.K0(mobileRemittanceUI.R)) {
            mobileRemittanceUI.K.setVisibility(8);
            mobileRemittanceUI.L.setText(R.string.hyc);
            mobileRemittanceUI.L.setVisibility(0);
            return;
        }
        new b4(mobileRemittanceUI.getContext());
        String string = mobileRemittanceUI.getString(R.string.i05);
        String string2 = mobileRemittanceUI.getString(R.string.b9z, mobileRemittanceUI.R, string);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(mobileRemittanceUI, string2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringI);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(mobileRemittanceUI.getResources().getColor(R.color.vo)), spannableStringI.length() - string.length(), spannableStringI.length(), 34);
        mobileRemittanceUI.K.setText(spannableStringBuilder);
        mobileRemittanceUI.L.setVisibility(8);
        mobileRemittanceUI.K.setVisibility(0);
    }

    public final void N6(int i16) {
        WCPayTransferToPhoneActionReportStruct wCPayTransferToPhoneActionReportStruct = new WCPayTransferToPhoneActionReportStruct();
        wCPayTransferToPhoneActionReportStruct.f59187d = i16;
        wCPayTransferToPhoneActionReportStruct.k();
    }

    public final void O6(boolean z16, boolean z17) {
        doSceneProgress(new zk3.k(this.f147305e, this.f147306f, this.f147316r, this.Q, this.R, this.S, this.f147318t, this.f147317s, z16, this.f147320v, z17), true);
    }

    public final void P6(int i16, String str) {
        WCPayTransferToPhonePlaceOrderExceptionReportStruct wCPayTransferToPhonePlaceOrderExceptionReportStruct = new WCPayTransferToPhonePlaceOrderExceptionReportStruct();
        wCPayTransferToPhonePlaceOrderExceptionReportStruct.f59190d = i16;
        wCPayTransferToPhonePlaceOrderExceptionReportStruct.f59191e = wCPayTransferToPhonePlaceOrderExceptionReportStruct.b("ReqKey", str, true);
        wCPayTransferToPhonePlaceOrderExceptionReportStruct.k();
    }

    public final void Q6(zk3.k kVar) {
        gc6 gc6Var = kVar.f445921t;
        b2 b2Var = new b2((gc6Var == null ? null : gc6Var).f399807o, (gc6Var == null ? null : gc6Var).f399808p, (gc6Var == null ? null : gc6Var).f399809q, this.f147305e, kVar.f445922u, (gc6Var == null ? null : gc6Var).f399811s, this.f147306f, (gc6Var == null ? null : gc6Var).f399810r, kVar.f445923v, kVar.f445924w, kVar.f445925x);
        Map map = this.X;
        if (gc6Var == null) {
            gc6Var = null;
        }
        ((HashMap) map).put(gc6Var.f399807o, b2Var);
    }

    public final void R6(int i16) throws Exception {
        showCircleStWcKb();
        com.tencent.mm.plugin.remittance.ui.a0 a0Var = new com.tencent.mm.plugin.remittance.ui.a0(this);
        String str = this.f147313p;
        String str2 = this.f147315q;
        a0Var.f148305b = new z1(this, i16);
        View viewInflate = View.inflate(this, R.layout.ccc, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ht7);
        EditText editText = (EditText) viewInflate.findViewById(R.id.g6u);
        ((MMNeat7extView) viewInflate.findViewById(R.id.cgi)).b(str);
        textView.setText(str2);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = getString(R.string.gxh);
        aVar.L = viewInflate;
        a45.f fVarB = a45.f.b(editText);
        fVarB.f1005g = o3.MODE_CHINESE_AS_1;
        fVarB.f1004f = 1;
        fVarB.f1003e = 1;
        fVarB.f999a = false;
        fVarB.d(null);
        x3.i(new com.tencent.mm.plugin.remittance.ui.t(a0Var, editText), 200L);
        aVar.f198338v = getResources().getString(R.string.gxd);
        aVar.W = -2141754475;
        aVar.E = new com.tencent.mm.plugin.remittance.ui.u(a0Var, editText);
        aVar.Z = false;
        aVar.f198339w = getResources().getString(R.string.apj);
        aVar.F = new com.tencent.mm.plugin.remittance.ui.v(a0Var);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar.f198329m;
        if (a0Var2 != null) {
            a0Var2.a(g0Var.f198412r);
        }
        g0Var.show();
        editText.addTextChangedListener(new com.tencent.mm.plugin.remittance.ui.w(a0Var, editText, g0Var));
    }

    public final void S6(String str) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "startPay() reqKey:%s", str);
        b2 b2Var = (b2) ((HashMap) this.X).get(str);
        if (b2Var == null) {
            m2.e("MicroMsg.mobileRemit.MobileRemittanceUI", "startPay() strut == null fail!!", null);
            return;
        }
        if (b2Var.f147344i) {
            ((HashMap) this.Y).put(str, Boolean.valueOf(b2Var.f147345j));
        }
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str;
        payInfo.f181649e = 56;
        payInfo.f181651g = al3.b.f4143a;
        Bundle bundle = new Bundle();
        bundle.putString("extinfo_key_1", b2Var.f147336a);
        bundle.putString("extinfo_key_2", b2Var.f147337b);
        bundle.putString("extinfo_key_3", b2Var.f147338c);
        bundle.putString("extinfo_key_4", b2Var.f147341f);
        bundle.putInt("extinfo_key_5", b2Var.f147339d);
        bundle.putString("extinfo_key_6", b2Var.f147342g);
        bundle.putString("extinfo_key_7", b2Var.f147340e);
        bundle.putInt("extinfo_key_8", b2Var.f147343h);
        bundle.putString("extinfo_key_9", this.f147307g);
        bundle.putString("extinfo_key_10", this.f147308h);
        bundle.putString("extinfo_key_11", str);
        if (!x8.K0(this.P)) {
            bundle.putString("extinfo_key_12", getString(R.string.gwv, this.f147307g, this.P));
        }
        payInfo.f181662u = bundle;
        com.tencent.mm.wallet_core.b.a().getClass();
        com.tencent.mm.wallet_core.b.a().getClass();
        Boolean bool = Boolean.TRUE;
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "isKindaEnable: %s\uff0cisKindaMobileRemittanceEnable \uff1a%s", bool, bool);
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "startPay() for kinda", null);
        hideProgress();
        hideLoading();
        Intent intent = new Intent(getContext(), (Class<?>) MobileRemitResultUI.class);
        this.W = intent;
        intent.putExtras(bundle);
        showProgress();
        ((mq4.p) bv4.n0.c(mq4.p.class)).startSNSPay(getContext(), payInfo);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c2_;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01b7  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 895
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.mobile.ui.MobileRemittanceUI.initView():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        return this.f147322x.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "reqcode=" + i16 + ", resultCode=" + i17, null);
        if (i16 == 1) {
            boolean z16 = i17 == -1;
            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "processResult() isOk:%s", Boolean.valueOf(z16));
            if (z16 || com.tencent.mm.wallet_core.model.b2.b(intent)) {
                finish();
            } else {
                com.tencent.mm.wallet_core.model.b2.c(intent);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f147305e = getIntent().getStringExtra("key_rcvr_openid");
        this.f147306f = getIntent().getStringExtra("key_rcvr_token");
        this.f147307g = getIntent().getStringExtra("key_wx_name");
        this.f147308h = getIntent().getStringExtra("key_real_name");
        this.f147309i = getIntent().getStringExtra("key_phone");
        this.f147310m = getIntent().getStringExtra("key_img_url");
        this.f147311n = getIntent().getIntExtra("key_amount_remind_bit", 4);
        ArrayList<NetSceneMobileRemitGetRecvInfo$DelayOptionParcel> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_delay_options");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            List list = this.f147312o;
            int i16 = zk3.h.f445913w;
            ArrayList arrayList = new ArrayList();
            for (NetSceneMobileRemitGetRecvInfo$DelayOptionParcel netSceneMobileRemitGetRecvInfo$DelayOptionParcel : parcelableArrayListExtra) {
                l90 l90Var = new l90();
                l90Var.f403858d = netSceneMobileRemitGetRecvInfo$DelayOptionParcel.f147246d;
                l90Var.f403859e = netSceneMobileRemitGetRecvInfo$DelayOptionParcel.f147247e;
                arrayList.add(l90Var);
            }
            ((ArrayList) list).addAll(arrayList);
        }
        this.f147313p = getIntent().getStringExtra("key_check_name_wording");
        this.f147315q = getIntent().getStringExtra("key_check_name_mask");
        this.f147316r = getIntent().getStringExtra("key_get_rcvr_ext");
        this.f147317s = getIntent().getStringExtra("key_timestamp_ms");
        initView();
        addSceneEndListener(2878);
        addSceneEndListener(2694);
        this.Z.alive();
        this.f147314p0 = 1;
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.Z.dead();
        removeSceneEndListener(2878);
        removeSceneEndListener(2694);
        Map map = this.X;
        if (map != null) {
            ((HashMap) map).clear();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "onDialogDismiss()", null);
        x3.i(this.f147323x0, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.f147322x;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "onPause()", null);
        if (this.f147322x.p()) {
            return;
        }
        this.f147314p0 = 3;
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "onResume()", null);
        if (this.f147314p0 == 3 && isHandleAutoShowNormalStWcKb()) {
            showNormalStWcKb();
        }
        this.f147314p0 = 2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Exception {
        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof zk3.b) {
                zk3.b bVar = (zk3.b) n1Var;
                sb6 sb6Var = bVar.f445906t;
                if (sb6Var == null) {
                    sb6Var = null;
                }
                if (sb6Var == null) {
                    tw4.e1.D(getContext(), getString(R.string.kkk), "", getResources().getString(R.string.gww), false, null).show();
                } else {
                    if (sb6Var.f409779h != null) {
                        com.tencent.mm.wallet_core.model.f0.d(getContext(), sb6Var.f409779h, null, new f1(this));
                    } else if (sb6Var.f409775d == 0) {
                        this.D.setText(R.string.gxf);
                        this.D.setTextColor(getResources().getColor(R.color.a09));
                        this.D.setOnClickListener(null);
                        this.D.setOnTouchListener(null);
                        this.A.setText(getString(R.string.gxe, sb6Var.f409778g));
                        this.P = sb6Var.f409778g;
                        this.f147318t = sb6Var.f409777f;
                        if (bVar.f445907u == 2) {
                            O6(true, true);
                            P6(2, "");
                        } else {
                            Toast toastMakeText = co.a.makeText(getContext(), "", 0);
                            View viewInflate = View.inflate(getContext(), R.layout.rq, null);
                            ((WeImageView) viewInflate.findViewById(R.id.oe2)).setImageResource(R.raw.icons_filled_done);
                            ((TextView) viewInflate.findViewById(R.id.oe3)).setText(getContext().getResources().getString(R.string.gxg));
                            toastMakeText.setGravity(17, 0, 0);
                            toastMakeText.setView(viewInflate);
                            toastMakeText.show();
                            new q3().postDelayed(new g1(this, toastMakeText, n1Var), 750L);
                        }
                        N6(9);
                    } else {
                        tw4.e1.D(getContext(), x8.K0(sb6Var.f409776e) ? getString(R.string.kkk) : sb6Var.f409776e, "", getResources().getString(R.string.gww), false, null).show();
                    }
                    this.f147318t = sb6Var.f409777f;
                }
                return true;
            }
            if (n1Var instanceof zk3.k) {
                zk3.k kVar = (zk3.k) n1Var;
                gc6 gc6Var = kVar.f445921t;
                if (gc6Var == null) {
                    gc6Var = null;
                }
                if (gc6Var == null) {
                    m2.e("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder placeOrderResp is null", null);
                    return true;
                }
                int i18 = gc6Var.f399799d;
                if (i18 == 0) {
                    this.f147320v = gc6Var.f399812t;
                    this.V = gc6Var.f399813u;
                    if (gc6Var.f399802g != null) {
                        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder show jump_win", null);
                        com.tencent.mm.wallet_core.model.f0.d(getContext(), gc6Var.f399802g, null, new i1(this));
                    } else if (gc6Var.f399803h != 0) {
                        m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder show verify dilog", null);
                        R6(2);
                        P6(1, "");
                    } else {
                        mc5 mc5Var = gc6Var.f399804i;
                        al3.a aVar = this.f147325y0;
                        if (mc5Var != null) {
                            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder show remind_win", null);
                            com.tencent.mm.wallet_core.model.f0.d(getContext(), gc6Var.f399804i, gc6Var.f399807o, aVar);
                            Q6(kVar);
                        } else if (gc6Var.f399805m != null) {
                            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder show check_win", null);
                            AppCompatActivity context = getContext();
                            h00 h00Var = gc6Var.f399805m;
                            String str2 = gc6Var.f399807o;
                            j1 j1Var = new j1(this, gc6Var);
                            k1 k1Var = new k1(this, gc6Var);
                            if (h00Var == null) {
                                m2.j("MicroMsg.JumpItemUtil", "showCheckWin() checkWin == null", null);
                            } else if (h00Var.f400434g == null || h00Var.f400435h == null) {
                                m2.j("MicroMsg.JumpItemUtil", "showCheckWin() left_button == null || right_button == null", null);
                            } else {
                                LinkedList linkedList = h00Var.f400433f;
                                if (linkedList == null || linkedList.isEmpty()) {
                                    m2.j("MicroMsg.JumpItemUtil", "showCheckWin() check_item == null || check_item.isEmpty()", null);
                                } else {
                                    View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.yb, (ViewGroup) null);
                                    ((TextView) viewInflate2.findViewById(R.id.nrk)).setText(h00Var.f400432e);
                                    LinearLayout linearLayout = (LinearLayout) viewInflate2.findViewById(R.id.hhb);
                                    for (int i19 = 0; i19 < linkedList.size(); i19++) {
                                        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.ya, (ViewGroup) null);
                                        ((TextView) viewInflate3.findViewById(R.id.hi0)).setText(((au3) linkedList.get(i19)).f395109d);
                                        ((TextView) viewInflate3.findViewById(R.id.hjw)).setText(((au3) linkedList.get(i19)).f395110e);
                                        linearLayout.addView(viewInflate3);
                                    }
                                    tw4.e1.H(context, false, h00Var.f400431d, viewInflate2, h00Var.f400435h.f403433d, h00Var.f400434g.f403433d, new com.tencent.mm.wallet_core.model.x(context, h00Var, str2, k1Var), new com.tencent.mm.wallet_core.model.y(context, h00Var, str2, j1Var)).show();
                                }
                            }
                            Q6(kVar);
                        } else if (gc6Var.f399806n != null) {
                            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder show dup_pay_win", null);
                            AppCompatActivity context2 = getContext();
                            lc5 lc5Var = gc6Var.f399806n;
                            String str3 = gc6Var.f399807o;
                            if (lc5Var == null) {
                                m2.j("MicroMsg.JumpItemUtil", "showRemindWin3() remindWin3 == null", null);
                            } else {
                                String str4 = lc5Var.f403963d;
                                String str5 = lc5Var.f403965f.f403433d;
                                String str6 = lc5Var.f403964e.f403433d;
                                com.tencent.mm.wallet_core.model.z zVar = new com.tencent.mm.wallet_core.model.z(context2, lc5Var, str3, aVar);
                                com.tencent.mm.wallet_core.model.a0 a0Var = new com.tencent.mm.wallet_core.model.a0(context2, lc5Var, str3, aVar);
                                com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                                aVar2.f198315a = "";
                                aVar2.f198335s = str4;
                                aVar2.f198338v = str5;
                                aVar2.E = zVar;
                                aVar2.f198339w = str6;
                                aVar2.F = a0Var;
                                aVar2.A = false;
                                aVar2.B = true;
                                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context2, R.style.wd);
                                g0Var.e(aVar2);
                                com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar2.f198329m;
                                if (a0Var2 != null) {
                                    a0Var2.a(g0Var.f198412r);
                                }
                                g0Var.show();
                                tw4.e1.a(context2, g0Var);
                            }
                            Q6(kVar);
                        } else {
                            m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "go to start pay", null);
                            Q6(kVar);
                            S6(gc6Var.f399807o);
                        }
                    }
                    return true;
                }
                m2.j("MicroMsg.mobileRemit.MobileRemittanceUI", "NetSceneMobileRemitPlaceOrder ret_code:%s ret_code_action:%s", Integer.valueOf(i18), Integer.valueOf(gc6Var.f399801f));
                tw4.e1.D(getContext(), x8.K0(gc6Var.f399800e) ? getString(R.string.kkk) : gc6Var.f399800e, "", getResources().getString(R.string.gww), false, new h1(this, gc6Var)).show();
            }
        } else {
            if (!(n1Var instanceof zk3.b)) {
                boolean z16 = n1Var instanceof zk3.k;
            }
            if (i17 == 0) {
                tw4.e1.D(getContext(), x8.K0(str) ? getString(R.string.gwx) : str, "", getResources().getString(R.string.gww), false, null).show();
            }
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(d2.class);
    }
}
