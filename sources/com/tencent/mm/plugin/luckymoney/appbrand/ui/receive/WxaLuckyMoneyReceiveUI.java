package com.tencent.mm.plugin.luckymoney.appbrand.ui.receive;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import r13.b;
import r13.d;
import r13.e;
import r13.f;
import r13.g;
import r13.k;
import tw4.a;
import tw4.e1;

@a(3)
/* loaded from: classes10.dex */
public class WxaLuckyMoneyReceiveUI extends WxaLuckyMoneyBaseUI implements b {

    /* renamed from: z */
    public static final /* synthetic */ int f136378z = 0;

    /* renamed from: n */
    public r13.a f136381n;

    /* renamed from: o */
    public ImageView f136382o;

    /* renamed from: p */
    public TextView f136383p;

    /* renamed from: q */
    public TextView f136384q;

    /* renamed from: r */
    public TextView f136385r;

    /* renamed from: s */
    public Button f136386s;

    /* renamed from: t */
    public ImageView f136387t;

    /* renamed from: u */
    public View f136388u;

    /* renamed from: v */
    public ImageView f136389v;

    /* renamed from: w */
    public TextView f136390w;

    /* renamed from: x */
    public View f136391x;

    /* renamed from: i */
    public int f136379i = -1;

    /* renamed from: m */
    public int f136380m = -1;

    /* renamed from: y */
    public r3 f136392y = null;

    public final void L6() {
        if (this.f136386s == null) {
            return;
        }
        String strN = k2.n(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a);
        if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
            this.f136386s.setBackgroundResource(R.drawable.amv);
            this.f136386s.setText(R.string.gmm);
        }
    }

    public final void M6(int i16, int i17) {
        m2.j("MicroMsg.WxaLuckyMoneyReceiveUI", "setBackResult cgiType:[%d],errCode:[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            setResult(0, new Intent().putExtra("result_error_code", 10001).putExtra("result_error_msg", "fail:no permission to receive the red packet"));
        } else if (i16 == 4) {
            setResult(0, new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{user cancel}}"));
        }
    }

    public final void N6(TextView textView, int i16) {
        int iF = (int) (is4.a.f(getContext(), i16) * is4.a.w(getContext()));
        int iH = is4.a.h(getContext(), i16);
        if (iH <= iF) {
            iF = iH;
        }
        textView.setTextSize(0, iF);
    }

    public final void O6(boolean z16, boolean z17) {
        if (!z16) {
            View view = this.f136388u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showCheckDetailBtnOrImg", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showCheckDetailBtnOrImg", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f136389v.setVisibility(0);
            return;
        }
        View view2 = this.f136388u;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showCheckDetailBtnOrImg", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showCheckDetailBtnOrImg", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (z17) {
            this.f136390w.setText(R.string.gk1);
        } else {
            this.f136390w.setText(R.string.gjl);
        }
        this.f136389v.setVisibility(8);
        this.f136388u.setOnClickListener(new d(this));
    }

    public final void P6() {
        z4.B(this.f136391x, null);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showRedPacket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "showRedPacket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void Q6(String str, String str2) {
        if (x8.K0(str)) {
            this.f136384q.setVisibility(8);
        } else {
            this.f136384q.setText(str);
            this.f136384q.setVisibility(0);
        }
        if (x8.K0(str2)) {
            return;
        }
        z4.E(getContext(), this.f136385r, str2);
        this.f136385r.setVisibility(0);
    }

    public void R6() {
        r3 r3Var = this.f136392y;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f136392y.dismiss();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d_r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f136391x = findViewById(R.id.j63);
        this.f136382o = (ImageView) findViewById(R.id.j67);
        this.f136383p = (TextView) findViewById(R.id.j68);
        this.f136384q = (TextView) findViewById(R.id.j6_);
        this.f136385r = (TextView) findViewById(R.id.j6c);
        this.f136386s = (Button) findViewById(R.id.j6g);
        this.f136387t = (ImageView) findViewById(R.id.j6h);
        this.f136390w = (TextView) findViewById(R.id.j6d);
        this.f136388u = findViewById(R.id.j6e);
        this.f136389v = (ImageView) findViewById(R.id.iy6);
        ((ImageView) findViewById(R.id.j6f)).setOnClickListener(new e(this));
        N6(this.f136383p, R.dimen.a4r);
        N6(this.f136384q, R.dimen.a4s);
        N6(this.f136385r, R.dimen.a4t);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/appbrand/ui/receive/WxaLuckyMoneyReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r3 r3VarP = e1.P(getContext(), null, getString(R.string.ggc), true, true, new f(this));
        this.f136392y = r3VarP;
        r3VarP.show();
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        M6(this.f136380m, this.f136379i);
        finish();
    }

    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.WxaLuckyMoneyReceiveUI", "WxaLuckyMoneyReceiveUI.onCreate ", null);
        initView();
        getIntent();
        k kVar = new k();
        this.f136381n = kVar;
        Intent intent = getIntent();
        m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onCreate ", null);
        kVar.f341490a = this;
        if (intent == null) {
            m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onCreate intent == null", null);
            kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{intent is null}}"));
            return;
        }
        kVar.f341491b = intent.getStringExtra("appId");
        kVar.f341492c = intent.getStringExtra("sendId");
        if (!x8.K0(kVar.f341491b) && !x8.K0(kVar.f341492c)) {
            new n13.e(kVar.f341491b, kVar.f341492c).a(new g(kVar));
        } else {
            m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onCreate appId = [%s] sendId = [%s]", kVar.f341491b, kVar.f341492c);
            kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{appid or send is nil}}"));
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.WxaLuckyMoneyReceiveUI", "WxaLuckyMoneyReceiveUI.onDestroy ", null);
        r3 r3Var = this.f136392y;
        if (r3Var != null && r3Var.isShowing()) {
            this.f136392y.dismiss();
        }
        r13.a aVar = this.f136381n;
        if (aVar != null) {
            k kVar = (k) aVar;
            m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onDestroy ", null);
            kVar.f341490a = null;
            kVar.f341494e = null;
            kVar.f341495f = null;
            this.f136381n = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f136386s.setVisibility(0);
        z4.H(this.f136387t);
        this.f136386s.setBackgroundResource(R.drawable.c3t);
        L6();
    }
}
