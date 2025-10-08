package com.tencent.mm.plugin.remittance.mobile.ui;

import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MobilePayCheckEvent;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.s6;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.au3;
import wq4.ic6;

/* loaded from: classes10.dex */
public class MobileRemitResultUI extends MobileRemitBaseUI {
    public String A;
    public String B;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f147283e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f147284f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f147285g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f147286h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f147287i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f147288m;

    /* renamed from: n, reason: collision with root package name */
    public WalletTextView f147289n;

    /* renamed from: o, reason: collision with root package name */
    public View f147290o;

    /* renamed from: p, reason: collision with root package name */
    public LinearLayout f147291p;

    /* renamed from: q, reason: collision with root package name */
    public PayInfo f147292q;

    /* renamed from: r, reason: collision with root package name */
    public String f147293r;

    /* renamed from: s, reason: collision with root package name */
    public String f147294s;

    /* renamed from: t, reason: collision with root package name */
    public String f147295t;

    /* renamed from: u, reason: collision with root package name */
    public String f147296u;

    /* renamed from: v, reason: collision with root package name */
    public int f147297v;

    /* renamed from: w, reason: collision with root package name */
    public String f147298w;

    /* renamed from: x, reason: collision with root package name */
    public String f147299x;

    /* renamed from: y, reason: collision with root package name */
    public int f147300y;

    /* renamed from: z, reason: collision with root package name */
    public String f147301z;

    public final void M6(int i16) {
        if (i16 == 0) {
            this.f147285g.setImageDrawable(is4.a.i(this, R.raw.icons_filled_done2));
            this.f147285g.getDrawable().setColorFilter(getResources().getColor(R.color.f35342m), PorterDuff.Mode.SRC_ATOP);
        } else {
            this.f147285g.setImageDrawable(is4.a.i(this, R.raw.icons_filled_time));
            this.f147285g.getDrawable().setColorFilter(getResources().getColor(R.color.f35336g), PorterDuff.Mode.SRC_ATOP);
        }
    }

    public final void N6(ic6 ic6Var) {
        if (ic6Var == null) {
            M6(this.f147300y);
            this.f147286h.post(new q0(this));
            this.f147289n.setText(com.tencent.mm.wallet_core.ui.r1.n(this.f147297v / 100.0d, "CNY"));
            View view = this.f147290o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f147291p.setVisibility(8);
        } else {
            M6(ic6Var.f401488f);
            if (ic6Var.f401490h != null) {
                this.f147283e.setVisibility(0);
                this.f147284f.setText(ic6Var.f401490h.f403433d);
                this.f147283e.setOnClickListener(new s0(this, ic6Var));
            }
            LinkedList linkedList = ic6Var.f401489g;
            if (linkedList == null || linkedList.isEmpty()) {
                this.f147291p.setVisibility(8);
                View view2 = this.f147290o;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                for (int i16 = 0; i16 < linkedList.size(); i16++) {
                    au3 au3Var = (au3) linkedList.get(i16);
                    View viewInflate = getLayoutInflater().inflate(R.layout.c28, (ViewGroup) null);
                    ((TextView) viewInflate.findViewById(R.id.hqa)).setText(au3Var.f395109d);
                    ((TextView) viewInflate.findViewById(R.id.own)).setText(au3Var.f395110e);
                    this.f147291p.addView(viewInflate);
                }
                this.f147291p.setVisibility(0);
                View view3 = this.f147290o;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitResultUI", "updateView", "(Lcom/tencent/mm/protocal/protobuf/TransferPhoneSuccPageResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        s6.a(getContext(), (ScrollView) findViewById(R.id.root_view), findViewById(R.id.auz), findViewById(R.id.f40159aw1), findViewById(R.id.auj), 48);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c29;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(null);
        setBackBtnVisible(false);
        this.f147283e = (LinearLayout) findViewById(R.id.jo9);
        this.f147284f = (TextView) findViewById(R.id.af7);
        this.f147285g = (ImageView) findViewById(R.id.f42336jo3);
        this.f147286h = (LinearLayout) findViewById(R.id.f42335jo2);
        this.f147287i = (TextView) findViewById(R.id.f42334jo1);
        this.f147288m = (TextView) findViewById(R.id.f42337jo4);
        WalletTextView walletTextView = (WalletTextView) findViewById(R.id.jo5);
        this.f147289n = walletTextView;
        walletTextView.setTypeface(0);
        this.f147290o = findViewById(R.id.jo7);
        this.f147291p = (LinearLayout) findViewById(R.id.jo8);
        ((Button) findViewById(R.id.jo6)).setOnClickListener(new p0(this));
        N6(null);
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.wallet_core.b.a().getClass();
        com.tencent.mm.wallet_core.b.a().getClass();
        Boolean bool = Boolean.TRUE;
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "isKindaEnable: %s\uff0cisKindaMobileRemittanceEnable \uff1a%s", bool, bool);
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "use Kinda", null);
        if (getIntent() == null || getIntent().getExtras() == null) {
            PayInfo payInfo = (PayInfo) getInput().getParcelable("key_pay_info");
            this.f147292q = payInfo;
            if (payInfo == null || payInfo.f181662u == null) {
                m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "payInfo != null && payInfo.extInfo != null", null);
                L6();
            } else {
                m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "use native", null);
                Bundle bundle2 = this.f147292q.f181662u;
                this.f147293r = bundle2.getString("extinfo_key_1");
                this.f147294s = bundle2.getString("extinfo_key_2");
                this.f147295t = bundle2.getString("extinfo_key_3");
                this.f147296u = bundle2.getString("extinfo_key_4");
                this.f147297v = bundle2.getInt("extinfo_key_5");
                this.f147298w = bundle2.getString("extinfo_key_6");
                this.f147299x = bundle2.getString("extinfo_key_7");
                this.f147300y = bundle2.getInt("extinfo_key_8");
                this.f147301z = bundle2.getString("extinfo_key_9");
                this.A = bundle2.getString("extinfo_key_10");
                this.B = bundle2.getString("extinfo_key_11");
            }
        } else {
            Bundle extras = getIntent().getExtras();
            this.f147293r = extras.getString("extinfo_key_1");
            this.f147294s = extras.getString("extinfo_key_2");
            this.f147295t = extras.getString("extinfo_key_3");
            this.f147296u = extras.getString("extinfo_key_4");
            this.f147297v = extras.getInt("extinfo_key_5");
            this.f147298w = extras.getString("extinfo_key_6");
            this.f147299x = extras.getString("extinfo_key_7");
            this.f147300y = extras.getInt("extinfo_key_8");
            this.f147301z = extras.getString("extinfo_key_9");
            this.A = extras.getString("extinfo_key_10");
            this.B = extras.getString("extinfo_key_11");
        }
        initView();
        doSceneProgress(new zk3.i(this.f147293r, this.f147294s, this.f147295t, this.f147296u, this.f147297v, this.f147298w, this.f147299x));
        addSceneEndListener(1903);
        MobilePayCheckEvent mobilePayCheckEvent = new MobilePayCheckEvent();
        mobilePayCheckEvent.f51843g.f214256a = this.B;
        mobilePayCheckEvent.e();
    }

    @Override // com.tencent.mm.plugin.remittance.mobile.ui.MobileRemitBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1903);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "onKeyUp KEYCODE_BACK click", null);
            L6();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scenetype:" + n1Var.getType(), null);
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof zk3.i)) {
            return false;
        }
        ic6 ic6Var = ((zk3.i) n1Var).f445917t;
        if (ic6Var == null) {
            ic6Var = null;
        }
        if (ic6Var == null) {
            m2.e("MicroMsg.mobileRemit.MobileRemitResultUI", "NetSceneMobileRemitGetSuccPage succPageResp is null", null);
            return true;
        }
        int i18 = ic6Var.f401486d;
        if (i18 == 0) {
            N6(ic6Var);
            return false;
        }
        m2.j("MicroMsg.mobileRemit.MobileRemitResultUI", "NetSceneMobileRemitGetSuccPage ret_code:%s ret_msg:%s", Integer.valueOf(i18), ic6Var.f401487e);
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(u0.class);
    }
}
