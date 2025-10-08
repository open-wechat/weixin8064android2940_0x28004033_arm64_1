package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.jt;

@tw4.a(19)
/* loaded from: classes10.dex */
public class RemittanceResultNewUI extends RemittanceResultUI {
    public static int[] B;

    /* renamed from: f, reason: collision with root package name */
    public Orders f148255f;

    /* renamed from: g, reason: collision with root package name */
    public int f148256g;

    /* renamed from: h, reason: collision with root package name */
    public String f148257h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f148258i;

    /* renamed from: m, reason: collision with root package name */
    public PayInfo f148259m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f148260n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f148261o;

    /* renamed from: p, reason: collision with root package name */
    public WalletTextView f148262p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f148263q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f148264r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f148265s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f148266t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f148267u;

    /* renamed from: v, reason: collision with root package name */
    public WalletTextView f148268v;

    /* renamed from: w, reason: collision with root package name */
    public WalletSuccPageAwardWidget f148269w;

    /* renamed from: x, reason: collision with root package name */
    public fl5.c f148270x;

    /* renamed from: y, reason: collision with root package name */
    public jt f148271y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f148272z = false;
    public final IListener A = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceResultNewUI$1, reason: invalid class name */
    public class AnonymousClass1 extends IListener<WalletPayResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "receive pay result event, do finish", null);
            int i16 = ((WalletPayResultEvent) iEvent).f52306g.f213970b;
            if (i16 != 1000 && i16 != 1001) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "doEndRemittance", null);
            RemittanceResultNewUI remittanceResultNewUI = RemittanceResultNewUI.this;
            com.tencent.mm.wallet_core.h process = remittanceResultNewUI.getProcess();
            if (process != null) {
                process.z(remittanceResultNewUI);
            }
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new u7(this), 100L);
            return false;
        }
    }

    public static int N6(Context context, String str, int i16) {
        int iB = is4.a.b(context, 16);
        if (B == null) {
            B = com.tencent.mm.sdk.platformtools.d2.f(context);
        }
        boolean z16 = false;
        int iB2 = ((B[0] - is4.a.b(context, 88)) - i16) / iB;
        int length = str.length();
        int i17 = length / iB2;
        if (i17 > 2 || (i17 == 2 && length % iB2 > 0)) {
            z16 = true;
        }
        return z16 ? (iB2 * 2) - 5 : str.length();
    }

    public final void O6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "doEndRemittance", null);
        getProcess().f(this, getInput());
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new y7(this), 100L);
    }

    public final void P6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "endRemittance", null);
        if (!getInput().containsKey("key_realname_guide_helper")) {
            O6();
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.RemittanceResultUI");
            bundle.putString("realname_verify_process_jump_plugin", "remittance");
            realnameGuideHelper.a(this, bundle, new w7(this), null);
            realnameGuideHelper.c(this, bundle, new x7(this), null, false);
            getInput().remove("key_realname_guide_helper");
        }
    }

    public final View Q6() {
        Orders orders = this.f148255f;
        if (orders == null) {
            return null;
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(orders.f169650n > 0.0d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "need set charge fee: %s", objArr);
        if (this.f148255f.f169650n <= 0.0d) {
            return null;
        }
        String string = getString(R.string.f48627i13);
        Orders orders2 = this.f148255f;
        String strN = com.tencent.mm.wallet_core.ui.r1.n(orders2.f169650n, orders2.f169649m);
        ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.a_s, this.f148264r, false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.odf);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.a_4);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.cut);
        textView.setText(string);
        imageView.setVisibility(8);
        textView2.setText(strN);
        this.f148264r.addView(viewGroup);
        return viewGroup;
    }

    public final ViewGroup R6(String str, boolean z16) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "setF2FNameView", null);
        if (z16) {
            ViewGroup viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.a_v, this.f148264r, false);
            CdnImageView cdnImageView = (CdnImageView) viewGroup.findViewById(R.id.lut);
            TextView textView = (TextView) viewGroup.findViewById(R.id.f42822lj2);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f148257h) || this.f148259m.f181662u == null) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(cdnImageView, this.f148257h, 0.06f);
            } else {
                int iD = com.tencent.mm.sdk.platformtools.j.d(this, 56.0f);
                cdnImageView.setRoundCorner(true);
                cdnImageView.b(this.f148259m.f181662u.getString("extinfo_key_27"), iD, iD, R.drawable.bhm);
            }
            textView.setText(str);
            this.f148264r.addView(viewGroup);
            return viewGroup;
        }
        ViewGroup viewGroup2 = (ViewGroup) getLayoutInflater().inflate(R.layout.a_u, this.f148264r, false);
        CdnImageView cdnImageView2 = (CdnImageView) viewGroup2.findViewById(R.id.lut);
        TextView textView2 = (TextView) viewGroup2.findViewById(R.id.f42822lj2);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f148257h) || this.f148259m.f181662u == null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(cdnImageView2, this.f148257h, 0.06f);
        } else {
            int iD2 = com.tencent.mm.sdk.platformtools.j.d(this, 28.0f);
            cdnImageView2.setRoundCorner(true);
            cdnImageView2.b(this.f148259m.f181662u.getString("extinfo_key_27"), iD2, iD2, R.drawable.bhm);
        }
        textView2.setText(str);
        this.f148264r.addView(viewGroup2);
        return viewGroup2;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "finish this %s %s", this, new com.tencent.mm.sdk.platformtools.c4());
        if (this.f148272z) {
            return;
        }
        super.finish();
        this.f148272z = true;
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cef;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        boolean z16;
        ViewGroup viewGroup;
        Bundle bundle;
        ViewGroup viewGroup2 = null;
        setBackBtn(null);
        showHomeBtn(false);
        enableBackMenu(false);
        this.f148260n = (ViewGroup) findViewById(R.id.dmb);
        this.f148261o = (TextView) findViewById(R.id.f40865dm5);
        this.f148262p = (WalletTextView) findViewById(R.id.f40863dm3);
        this.f148263q = (ViewGroup) findViewById(R.id.dm9);
        this.f148264r = (ViewGroup) findViewById(R.id.dm_);
        this.f148265s = (ViewGroup) findViewById(R.id.kdn);
        this.f148266t = (TextView) findViewById(R.id.kdm);
        this.f148267u = (TextView) findViewById(R.id.kdh);
        this.f148268v = (WalletTextView) findViewById(R.id.kdg);
        ((Button) findViewById(R.id.f43567oj0)).setOnClickListener(new v7(this));
        this.f148269w = (WalletSuccPageAwardWidget) findViewById(R.id.a_t);
        String strZ = com.tencent.mm.wallet_core.ui.r1.z(this.f148257h);
        int i16 = this.f148256g;
        if (i16 == 31 || i16 == 5) {
            this.f148267u.setText(com.tencent.mm.wallet_core.ui.r1.y(this.f148255f.f169649m));
            this.f148268v.setText(com.tencent.mm.wallet_core.ui.r1.o(this.f148255f.f169646h));
            if (this.f148256g == 31) {
                String string = getString(R.string.i16, strZ);
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    this.f148266t.setVisibility(8);
                } else {
                    TextView textView = this.f148266t;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    float textSize = this.f148266t.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string, textSize));
                }
            } else {
                Bundle bundle2 = this.f148259m.f181662u;
                z16 = bundle2 != null && bundle2.getBoolean("extinfo_key_10");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "isEmojiReward: %s", Boolean.valueOf(z16));
                if (z16) {
                    this.f148266t.setText(getString(R.string.i07));
                } else {
                    List list = this.f148255f.M;
                    if (list != null && ((ArrayList) list).get(0) != null && !TextUtils.isEmpty(((Orders.Commodity) ((ArrayList) this.f148255f.M).get(0)).f169676g)) {
                        this.f148266t.setText(((Orders.Commodity) ((ArrayList) this.f148255f.M).get(0)).f169676g);
                    }
                }
            }
            this.f148265s.setVisibility(0);
            if (this.f148255f.f169650n > 0.0d) {
                Q6();
                ((ViewGroup.MarginLayoutParams) this.f148263q.getLayoutParams()).topMargin = is4.a.b(this, 20);
                this.f148263q.setVisibility(0);
                this.f148264r.setVisibility(0);
            }
        } else {
            byte[] byteArray = getInput().getByteArray("key_succpage_resp");
            if (byteArray != null) {
                jt jtVar = new jt();
                this.f148271y = jtVar;
                try {
                    jtVar.parseFrom(byteArray);
                    this.f148270x = this.f148271y.f402683g;
                } catch (Exception e16) {
                    this.f148271y = null;
                    this.f148270x = null;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceResultNewUI", e16, "parse f2FPaySucPageResp error: %s", e16.getMessage());
                }
            }
            String strZ2 = com.tencent.mm.wallet_core.ui.r1.z(this.f148257h);
            this.f148261o.setText(com.tencent.mm.wallet_core.ui.r1.y(this.f148255f.f169649m));
            this.f148262p.setText(com.tencent.mm.wallet_core.ui.r1.o(this.f148255f.f169646h));
            this.f148264r.removeAllViews();
            int i17 = this.f148256g;
            if (i17 == 32 || i17 == 33 || i17 == 48) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(strZ2) && (bundle = this.f148259m.f181662u) != null) {
                    strZ2 = bundle.getString("extinfo_key_28");
                }
                Bundle bundle3 = this.f148259m.f181662u;
                String string2 = bundle3 != null ? bundle3.getString("extinfo_key_2") : "";
                if (strZ2 != null && strZ2.length() > 10) {
                    strZ2 = strZ2.substring(0, 10) + "...";
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strZ2)) {
                        string2 = strZ2 + "(" + com.tencent.mm.wallet_core.ui.r1.A(string2) + ")";
                    }
                    strZ2 = string2;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "setF2FReceiverRemarkView", null);
                String string3 = this.f148259m.f181662u.getString("extinfo_key_3");
                String string4 = this.f148259m.f181662u.getString("extinfo_key_8");
                if (com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
                    viewGroup = null;
                } else {
                    viewGroup = (ViewGroup) getLayoutInflater().inflate(R.layout.a_t, this.f148264r, false);
                    TextView textView2 = (TextView) viewGroup.findViewById(R.id.odf);
                    TextView textView3 = (TextView) viewGroup.findViewById(R.id.cut);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
                        textView2.setText(getString(R.string.b9v));
                    } else {
                        textView2.setText(string4);
                    }
                    textView3.setText(string3);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "setF2FPayerRemarkView", null);
                String string5 = this.f148259m.f181662u.getString("extinfo_key_6");
                String string6 = this.f148259m.f181662u.getString("extinfo_key_7");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string6)) {
                    viewGroup2 = (ViewGroup) getLayoutInflater().inflate(R.layout.a_t, this.f148264r, false);
                    TextView textView4 = (TextView) viewGroup2.findViewById(R.id.odf);
                    TextView textView5 = (TextView) viewGroup2.findViewById(R.id.cut);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(string5)) {
                        textView4.setText(getString(R.string.b9u));
                    } else {
                        textView4.setText(string5);
                    }
                    textView5.setText(string6);
                }
                ViewGroup viewGroup3 = viewGroup2;
                View viewQ6 = Q6();
                z16 = viewGroup == null && viewGroup3 == null && viewQ6 == null;
                this.f148263q.setVisibility(0);
                this.f148264r.setVisibility(0);
                if (WalletSuccPageAwardWidget.e(this.f148270x)) {
                    String str = ((ArrayList) this.f148255f.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f148255f.M).get(0)).f169684r : "";
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "transId: %s", str);
                    this.f148269w.n(this, this.f148270x, str, true, (ImageView) findViewById(R.id.aai));
                    this.f148269w.g();
                    this.f148269w.setVisibility(0);
                    R6(strZ2, false);
                } else {
                    this.f148269w.setVisibility(8);
                    R6(strZ2, z16);
                }
                if (viewGroup != null) {
                    this.f148264r.addView(viewGroup);
                }
                if (viewGroup3 != null) {
                    this.f148264r.addView(viewGroup3);
                }
                if (viewQ6 != null) {
                    this.f148264r.addView(viewQ6);
                }
            }
            this.f148260n.setVisibility(0);
        }
        ((cq2.j2) ((cq2.e1) bv4.n0.c(cq2.e1.class))).da(this);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        String string;
        String string2;
        super.onCreate(bundle);
        if (eo.h.c(21)) {
            if (eo.h.c(23)) {
                getWindow().setStatusBarColor(getResources().getColor(R.color.aaw));
            } else {
                getWindow().setStatusBarColor(getResources().getColor(R.color.BW_90));
            }
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().o();
        }
        this.A.alive();
        this.f148255f = (Orders) getInput().getParcelable("key_orders");
        PayInfo payInfo = (PayInfo) getInput().getParcelable("key_pay_info");
        this.f148259m = payInfo;
        if (payInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceResultNewUI", "payInfo is null!!!", null);
            finish();
            return;
        }
        Bundle bundle2 = payInfo.f181662u;
        if (bundle2 != null) {
            this.f148258i = bundle2.getBoolean("extinfo_key_4");
            string = this.f148259m.f181662u.getString("extinfo_key_1");
            string2 = this.f148259m.f181662u.getString("extinfo_key_16");
        } else {
            string = "";
            string2 = string;
        }
        int i16 = this.f148259m.f181649e;
        this.f148256g = i16;
        this.f148257h = string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "payScene: %s", Integer.valueOf(i16));
        initView();
        if (this.f148256g == 31) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultNewUI", "transId: %s", string2);
            rk3.p.da().ga().d(string2, this.f148257h, "");
        }
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 0, 0, getString(R.string.f46330sr));
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.A.dead();
        if (WalletSuccPageAwardWidget.e(this.f148270x)) {
            this.f148269w.j();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            P6();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (WalletSuccPageAwardWidget.e(this.f148270x)) {
            this.f148269w.k();
        }
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return WalletSuccPageAwardWidget.e(this.f148270x) ? this.f148269w.l(i16, i17, str, n1Var) : super.onSceneEnd(i16, i17, str, n1Var);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/remittance/ui/RemittanceResultNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
