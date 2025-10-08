package com.tencent.mm.plugin.remittance.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fLargeMoneyPayEvent;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

@tw4.a(3)
/* loaded from: classes10.dex */
public class RemittanceF2fLargeMoneyUI extends WalletBaseUI {

    /* renamed from: e */
    public RelativeLayout f148098e;

    /* renamed from: f */
    public TextView f148099f;

    /* renamed from: g */
    public TextView f148100g;

    /* renamed from: h */
    public WalletFormView f148101h;

    /* renamed from: i */
    public WcPayKeyboard f148102i;

    /* renamed from: m */
    public RelativeLayout f148103m;

    /* renamed from: n */
    public TextView f148104n;

    /* renamed from: o */
    public RelativeLayout f148105o;

    /* renamed from: p */
    public RelativeLayout f148106p;

    /* renamed from: q */
    public int f148107q = 4;

    /* renamed from: r */
    public int f148108r;

    /* renamed from: s */
    public String f148109s;

    /* renamed from: t */
    public String f148110t;

    /* renamed from: u */
    public double f148111u;

    public void L6(double d16) {
        F2fLargeMoneyPayEvent f2fLargeMoneyPayEvent = new F2fLargeMoneyPayEvent();
        String stringExtra = getIntent().getStringExtra("key_amount_remind_sign");
        dl.h9 h9Var = f2fLargeMoneyPayEvent.f51571g;
        h9Var.f213011a = stringExtra;
        h9Var.f213013c = getIntent().getStringExtra("key_qr_code");
        h9Var.f213012b = (int) Math.round(d16 * 100.0d);
        h9Var.getClass();
        f2fLargeMoneyPayEvent.e();
    }

    public void M6() {
        this.f148107q = getIntent().getIntExtra("key_amount_remind_bit", 4);
        this.f148109s = getIntent().getStringExtra("key_title");
        this.f148110t = getIntent().getStringExtra("key_desc");
    }

    public void N6() {
        this.f148099f.setText(this.f148109s);
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((com.tencent.mm.plugin.remittance.model.s1) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.remittance.model.s1.class)).setValue("page_title_key", this.f148109s);
        this.f148100g.setText(this.f148110t);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fLargeMoneyUI", "finish()", null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new n6(this));
        this.f148098e = (RelativeLayout) findViewById(R.id.root_view);
        this.f148099f = (TextView) findViewById(R.id.dm1);
        this.f148100g = (TextView) findViewById(R.id.dm0);
        this.f148101h = (WalletFormView) findViewById(R.id.luu);
        this.f148102i = (WcPayKeyboard) findViewById(R.id.pok);
        this.f148105o = (RelativeLayout) findViewById(R.id.pcl);
        this.f148106p = (RelativeLayout) findViewById(R.id.pco);
        ImageView imageView = (ImageView) findViewById(R.id.pck);
        if (oj.C()) {
            View viewFindViewById = findViewById(R.id.pcp);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.pcm);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chv);
        } else {
            View viewFindViewById3 = findViewById(R.id.pcp);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = findViewById(R.id.pcm);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/remittance/ui/RemittanceF2fLargeMoneyUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chu);
        }
        N6();
        ((WalletTextView) this.f148101h.getTitleTv()).setTypeface(4);
        TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) this.f148101h.getContentEt();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tenpaySecureEditText.getLayoutParams();
        layoutParams.leftMargin = 0;
        tenpaySecureEditText.setLayoutParams(layoutParams);
        TextView titleTv = this.f148101h.getTitleTv();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) titleTv.getLayoutParams();
        layoutParams2.width = -2;
        titleTv.setLayoutParams(layoutParams2);
        setWPKeyboard(this.f148101h.getContentEt(), true, true);
        this.f148102i.setActionText(getString(R.string.x1));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((fe4.c) d05.z.f207384a.a(activity).a(fe4.c.class)).setValue("keyboard_title_key", getString(R.string.x1));
        ((RelativeLayout.LayoutParams) this.f148102i.getLayoutParams()).addRule(12);
        this.f148101h.r(7, 2);
        WalletFormView walletFormView = this.f148101h;
        int iB = is4.a.b(getContext(), 2);
        TenpaySecureEditText tenpaySecureEditText2 = walletFormView.f200804h;
        if (tenpaySecureEditText2 != null) {
            tenpaySecureEditText2.setPadding(iB, 0, 0, 0);
        }
        this.f148101h.getContentEt().setOnEditorActionListener(new o6(this));
        this.f148101h.b(new p6(this));
        WcPayKeyboard wcPayKeyboard = this.f148102i;
        if (wcPayKeyboard != null) {
            wcPayKeyboard.e(false);
        }
        this.f148106p.setVisibility(0);
        if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK")) {
            this.f148103m = (RelativeLayout) findViewById(R.id.pcn);
            this.f148104n = (TextView) findViewById(R.id.pcq);
            this.f148103m.post(new q6(this));
            this.f148101h.setmWalletFormViewListener(new r6(this));
        } else {
            this.f148105o.setVisibility(8);
        }
        this.f148098e.setOnTouchListener(new s6(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fLargeMoneyUI", "RemittanceF2fLargeMoneyUI show", null);
        int intExtra = getIntent().getIntExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
        int intExtra2 = getIntent().getIntExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
        if (intExtra != 0 && intExtra2 != 0) {
            overridePendingTransition(intExtra, intExtra2);
        }
        M6();
        initView();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceF2fLargeMoneyUI", "onResume()", null);
        r1.d();
        q1.f148592a.a(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.remittance.model.s1.class);
    }
}
