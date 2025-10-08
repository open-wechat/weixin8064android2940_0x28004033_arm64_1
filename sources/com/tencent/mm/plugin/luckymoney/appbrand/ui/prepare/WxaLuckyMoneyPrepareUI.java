package com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyMoneyInputView;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyTextInputView;
import com.tencent.mm.plugin.luckymoney.ui.nj;
import com.tencent.mm.plugin.luckymoney.ui.z5;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.MyKeyboardWindow;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import n13.i;
import q13.a0;
import q13.c;
import q13.e;
import q13.f;
import q13.g;
import q13.h;
import q13.k;
import q13.l;
import q13.n;
import q13.o;
import q13.p;
import q13.q;
import q13.r;
import q13.s;
import q13.t;
import q13.u;
import q13.w;
import q13.x;
import tw4.a;

@a(19)
/* loaded from: classes10.dex */
public class WxaLuckyMoneyPrepareUI extends WxaLuckyMoneyBaseUI implements c, nj {
    public static final String A = "https://" + w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf7";

    /* renamed from: s */
    public MyKeyboardWindow f136370s;

    /* renamed from: t */
    public LinearLayout f136371t;

    /* renamed from: u */
    public View f136372u;

    /* renamed from: v */
    public TextView f136373v;

    /* renamed from: w */
    public TextView f136374w;

    /* renamed from: x */
    public MMScrollView f136375x;

    /* renamed from: i */
    public q13.a f136363i = null;

    /* renamed from: m */
    public i f136364m = i.RANDOM_LUCK;

    /* renamed from: n */
    public LuckyMoneyNumInputView f136365n = null;

    /* renamed from: o */
    public WxaLuckyMoneyMoneyInputView f136366o = null;

    /* renamed from: p */
    public LuckyMoneyTextInputView f136367p = null;

    /* renamed from: q */
    public TextView f136368q = null;

    /* renamed from: r */
    public Button f136369r = null;

    /* renamed from: y */
    public int f136376y = 0;

    /* renamed from: z */
    public final z5 f136377z = new z5();

    /* JADX WARN: Removed duplicated region for block: B:152:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c7  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.nj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E4(boolean r22, int r23) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI.E4(boolean, int):void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d_q;
    }

    public void hideTenpayKB() {
        View view = this.f136372u;
        if (view == null || !view.isShown()) {
            return;
        }
        View view2 = this.f136372u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new p(this));
        LuckyMoneyTextInputView luckyMoneyTextInputView = (LuckyMoneyTextInputView) findViewById(R.id.j7e);
        this.f136367p = luckyMoneyTextInputView;
        luckyMoneyTextInputView.setHintText(getString(R.string.gjq));
        String stringExtra = getIntent().getStringExtra("defaultWishingWord");
        m2.j("MicroMsg.WxaLuckyMoneyPrepareUI", "initView defaultWishingWord = %s", stringExtra);
        if (!x8.K0(stringExtra)) {
            this.f136367p.setHintText(stringExtra);
        }
        this.f136369r = (Button) findViewById(R.id.j58);
        this.f136370s = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.f136372u = findViewById(R.id.o1v);
        this.f136373v = (TextView) findViewById(R.id.j56);
        this.f136365n = (LuckyMoneyNumInputView) findViewById(R.id.j4z);
        this.f136366o = (WxaLuckyMoneyMoneyInputView) findViewById(R.id.iy1);
        this.f136368q = (TextView) findViewById(R.id.j5l);
        this.f136375x = (MMScrollView) findViewById(R.id.j6v);
        this.f136371t = (LinearLayout) findViewById(R.id.j5n);
        this.f136374w = (TextView) findViewById(R.id.j5o);
        setMMTitle(R.string.go4);
        i iVar = this.f136364m;
        i iVar2 = i.RANDOM_LUCK;
        if (iVar == iVar2) {
            this.f136366o.setTitle(getString(R.string.go8));
            this.f136366o.setShowGroupIcon(true);
        } else {
            this.f136366o.setTitle(getString(R.string.go9));
            this.f136366o.setShowGroupIcon(false);
        }
        this.f136366o.setOnInputValidChangerListener(this);
        this.f136366o.setHint(getString(R.string.glu));
        this.f136365n.setOnInputValidChangerListener(this);
        this.f136365n.setHint(getString(R.string.gmc));
        this.f136365n.setNum("");
        this.f136367p.setOnInputValidChangerListener(this);
        EditText editText = (EditText) this.f136366o.findViewById(R.id.j1d);
        EditText editText2 = (EditText) this.f136365n.findViewById(R.id.j1d);
        r1.x0(editText);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
        editText.addTextChangedListener(new x(this));
        editText.setOnClickListener(new e(this, editText, editText2));
        editText.requestFocus();
        TextView textView = (TextView) this.f136366o.findViewById(R.id.iy3);
        if (textView != null) {
            textView.setOnClickListener(new f(this, editText, editText2));
        }
        r1.x0(editText2);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText2, 0);
        editText2.setOnClickListener(new g(this, editText, editText2));
        ((MMEditText) this.f136367p.findViewById(R.id.j6x)).setOnFocusChangeListener(new h(this, editText, editText2));
        n13.h hVar = n13.h.GLOBAL;
        if (this.f136364m == iVar2) {
            WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView = this.f136366o;
            hVar.getClass();
            wxaLuckyMoneyMoneyInputView.setMaxAmount(2000.0d);
        } else {
            WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView2 = this.f136366o;
            hVar.getClass();
            wxaLuckyMoneyMoneyInputView2.setMaxAmount(200.0d);
        }
        WxaLuckyMoneyMoneyInputView wxaLuckyMoneyMoneyInputView3 = this.f136366o;
        hVar.getClass();
        wxaLuckyMoneyMoneyInputView3.setMinAmount(0.01d);
        this.f136365n.setMaxNum(100);
        if (this.f136364m == iVar2) {
            this.f136365n.setMinNum(1);
        } else {
            this.f136365n.setMinNum(1);
        }
        this.f136366o.setMaxLen(12);
        String string = getString(R.string.gky);
        String string2 = getString(R.string.glb);
        String string3 = getString(R.string.gkt);
        String string4 = getString(R.string.glc);
        b4 b4Var = new b4(this);
        SpannableString spannableString = new SpannableString(string + string2);
        spannableString.setSpan(b4Var, string.length(), string.length() + string2.length(), 33);
        SpannableString spannableString2 = new SpannableString(string3 + string4);
        b4 b4Var2 = new b4(this);
        spannableString2.setSpan(b4Var2, string3.length(), string3.length() + string4.length(), 33);
        b4Var.f170114d = new t(this, spannableString2);
        b4Var2.f170114d = new u(this, spannableString);
        this.f136373v.setMovementMethod(LinkMovementMethod.getInstance());
        this.f136373v.setText(spannableString);
        this.f136373v.setVisibility(0);
        this.f136369r.setClickable(false);
        this.f136369r.setEnabled(false);
        this.f136369r.setOnClickListener(new q(this, stringExtra));
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f136365n;
        z5 z5Var = this.f136377z;
        z5Var.d(luckyMoneyNumInputView);
        z5Var.d(this.f136366o);
        z5Var.d(this.f136367p);
        TextView textView2 = (TextView) findViewById(R.id.j5_);
        if (textView2 != null) {
            z5Var.f139087d = textView2;
        } else {
            z5Var.getClass();
        }
        MMScrollView mMScrollView = this.f136375x;
        if (mMScrollView != null) {
            mMScrollView.setOnTouchListener(new r(this));
        }
        this.f136366o.setType(this.f136364m);
        addIconOptionMenu(0, R.drawable.ama, new s(this));
        int intExtra = getIntent().getIntExtra("range", 0);
        m2.j("MicroMsg.WxaLuckyMoneyPrepareUI", "initRange range = %d", Integer.valueOf(intExtra));
        this.f136371t.setVisibility(8);
        if (intExtra == 0) {
            this.f136376y = 0;
            return;
        }
        if (intExtra == 1) {
            this.f136376y = 1;
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.lbl));
        arrayList.add(getString(R.string.lbm));
        this.f136371t.setVisibility(0);
        this.f136374w.setText((CharSequence) arrayList.get(this.f136376y));
        this.f136371t.setOnClickListener(new w(this, arrayList));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0, new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{user cancel}}"));
        finish();
    }

    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        a0 a0Var = new a0();
        this.f136363i = a0Var;
        Intent intent = getIntent();
        m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "onCreate ", null);
        a0Var.f332249e = intent.getStringExtra("appId");
        a0Var.f332248d = this;
    }

    @Override // com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        z5 z5Var = this.f136377z;
        ((LinkedList) z5Var.f139084a).clear();
        z5Var.f139087d = null;
        q13.a aVar = this.f136363i;
        if (aVar != null) {
            m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "onDestroy ", null);
            ((a0) aVar).f332248d = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        View view;
        if (i16 != 4 || (view = this.f136372u) == null || !view.isShown()) {
            return super.onKeyUp(i16, keyEvent);
        }
        View view2 = this.f136372u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/prepare/WxaLuckyMoneyPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public void setEditFocusListener(View view, int i16, boolean z16) {
        this.f136370s = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.f136372u = findViewById(R.id.o1v);
        View viewFindViewById = findViewById(R.id.tenpay_push_down);
        EditText editText = (EditText) view.findViewById(R.id.j1d);
        if (this.f136370s == null || editText == null || this.f136372u == null) {
            return;
        }
        r1.x0(editText);
        editText.setOnFocusChangeListener(new k(this, z16, i16, editText));
        editText.setOnClickListener(new l(this, z16, i16, editText));
        TextView textView = (TextView) view.findViewById(R.id.iy3);
        if (textView != null) {
            textView.setOnClickListener(new n(this, z16, editText, view, i16));
        }
        viewFindViewById.setOnClickListener(new o(this));
    }
}
