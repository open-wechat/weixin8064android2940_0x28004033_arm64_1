package com.tencent.mm.plugin.luckymoney.sns;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import b23.d;
import b23.e;
import b23.f;
import b23.g;
import b23.h;
import b23.i;
import b23.k;
import b23.l;
import b23.o;
import b23.p;
import b23.q;
import b23.r;
import b23.s;
import b23.t;
import b23.v;
import b23.w;
import b23.x;
import b23.y;
import b23.z;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.model.a6;
import com.tencent.mm.plugin.luckymoney.model.k5;
import com.tencent.mm.plugin.luckymoney.model.u5;
import com.tencent.mm.plugin.luckymoney.model.x0;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMoneyInputView;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMyRecordUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyTextInputView;
import com.tencent.mm.plugin.luckymoney.ui.nj;
import com.tencent.mm.plugin.luckymoney.ui.tj;
import com.tencent.mm.plugin.luckymoney.ui.wj;
import com.tencent.mm.plugin.luckymoney.ui.z5;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.b4;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.MyKeyboardWindow;
import j13.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import je0.c;
import tw4.a;
import tw4.e1;

@a(19)
/* loaded from: classes10.dex */
public class SnsLuckyMoneyPrepareUI extends LuckyMoneyBaseUI implements nj {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f137066J = 0;
    public int A;
    public int B;
    public String C;
    public int D;
    public boolean E;
    public x0 F;
    public String G;
    public int H;

    /* renamed from: q, reason: collision with root package name */
    public MyKeyboardWindow f137073q;

    /* renamed from: r, reason: collision with root package name */
    public View f137074r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f137075s;

    /* renamed from: u, reason: collision with root package name */
    public View f137077u;

    /* renamed from: v, reason: collision with root package name */
    public View f137078v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f137079w;

    /* renamed from: x, reason: collision with root package name */
    public ScrollView f137080x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f137081y;

    /* renamed from: h, reason: collision with root package name */
    public LuckyMoneyNumInputView f137067h = null;

    /* renamed from: i, reason: collision with root package name */
    public LuckyMoneyMoneyInputView f137068i = null;

    /* renamed from: m, reason: collision with root package name */
    public LuckyMoneyTextInputView f137069m = null;

    /* renamed from: n, reason: collision with root package name */
    public TextView f137070n = null;

    /* renamed from: o, reason: collision with root package name */
    public Button f137071o = null;

    /* renamed from: p, reason: collision with root package name */
    public Button f137072p = null;

    /* renamed from: t, reason: collision with root package name */
    public Dialog f137076t = null;

    /* renamed from: z, reason: collision with root package name */
    public final z5 f137082z = new z5();
    public e4 I = null;

    static {
        w9.a(R.string.f48127fy2);
    }

    public static void M6(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        View view = snsLuckyMoneyPrepareUI.f137074r;
        if (view == null || view.isShown()) {
            return;
        }
        View view2 = snsLuckyMoneyPrepareUI.f137074r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "showTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "showTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.nj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E4(boolean r17, int r18) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI.E4(boolean, int):void");
    }

    public final int N6() {
        if (this.E) {
            return getIntent().getIntExtra("key_chatroom_num", 0) > 0 ? 2 : 1;
        }
        return 3;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || this.f137077u.getVisibility() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        View view = this.f137077u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        L6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45285bv4;
    }

    public void hideTenpayKB() {
        View view = this.f137074r;
        if (view == null || !view.isShown()) {
            return;
        }
        View view2 = this.f137074r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        throw null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        getResources().getDrawable(R.drawable.f38705c91);
        setBackBtn(new q(this));
        this.f137077u = findViewById(R.id.j5g);
        this.f137078v = findViewById(R.id.j5k);
        this.f137072p = (Button) findViewById(R.id.j5j);
        LuckyMoneyTextInputView luckyMoneyTextInputView = (LuckyMoneyTextInputView) findViewById(R.id.j7e);
        this.f137069m = luckyMoneyTextInputView;
        luckyMoneyTextInputView.setHintText(getString(R.string.gjq));
        this.f137071o = (Button) findViewById(R.id.j58);
        this.f137073q = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.f137074r = findViewById(R.id.o1v);
        this.f137075s = (TextView) findViewById(R.id.j56);
        this.f137067h = (LuckyMoneyNumInputView) findViewById(R.id.j4z);
        this.f137068i = (LuckyMoneyMoneyInputView) findViewById(R.id.f42150iy1);
        this.f137070n = (TextView) findViewById(R.id.j5l);
        this.f137079w = (ViewGroup) findViewById(R.id.j5e);
        this.f137080x = (ScrollView) findViewById(R.id.j6v);
        this.f137081y = (TextView) findViewById(R.id.j5c);
        if (this.A == 1) {
            this.f137068i.setTitle(getString(R.string.go8));
            this.f137068i.setShowGroupIcon(true);
        } else {
            this.f137068i.setTitle(getString(R.string.go9));
            this.f137068i.setShowGroupIcon(false);
        }
        this.f137068i.setOnInputValidChangerListener(this);
        this.f137067h.setOnInputValidChangerListener(this);
        this.f137069m.setOnInputValidChangerListener(this);
        EditText editText = (EditText) this.f137068i.findViewById(R.id.j1d);
        EditText editText2 = (EditText) this.f137067h.findViewById(R.id.j1d);
        r1.x0(editText);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
        editText.setOnClickListener(new y(this, editText, editText2));
        r1.x0(editText2);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText2, 0);
        editText2.setOnClickListener(new z(this, editText, editText2));
        x0 x0Var = this.F;
        if (x0Var != null) {
            if (this.A == 1) {
                this.f137068i.setMaxAmount(x0Var.f136957e);
            } else {
                this.f137068i.setMaxAmount(x0Var.f136960h);
            }
            this.f137068i.setMinAmount(this.F.f136962m);
        }
        if (!this.E || getIntent().getIntExtra("key_chatroom_num", 0) > 1) {
            this.f137067h.setNum("");
        } else {
            this.f137067h.setNum("1");
        }
        this.f137067h.setMaxNum(this.F.f136956d);
        if (this.A == 1) {
            this.f137067h.setMinNum(1);
        } else {
            this.f137067h.setMinNum(1);
        }
        this.f137067h.getInput();
        this.f137068i.setMaxLen(12);
        if (!this.E) {
            int i16 = this.A;
            if (i16 == 1) {
                this.f137075s.setText(this.F.f136958f);
                this.f137075s.setVisibility(0);
            } else if (i16 == 0) {
                this.f137075s.setText(this.F.f136959g);
                this.f137075s.setVisibility(0);
            }
        } else if (getIntent().getIntExtra("key_chatroom_num", 0) > 0) {
            String string = getString(R.string.gle);
            String string2 = getString(R.string.glb);
            String string3 = getString(R.string.gld);
            String string4 = getString(R.string.glc);
            SpannableString spannableString = new SpannableString(string + string2);
            b4 b4Var = new b4(this);
            spannableString.setSpan(b4Var, string.length(), string.length() + string2.length(), 33);
            SpannableString spannableString2 = new SpannableString(string3 + string4);
            b4 b4Var2 = new b4(this);
            spannableString2.setSpan(b4Var2, string3.length(), string3.length() + string4.length(), 33);
            b4Var.f170114d = new s(this, spannableString2);
            b4Var2.f170114d = new t(this, spannableString);
            this.f137075s.setMovementMethod(LinkMovementMethod.getInstance());
            this.f137075s.setText(spannableString);
            this.f137075s.setVisibility(0);
        } else {
            this.f137067h.setVisibility(8);
        }
        this.f137071o.setOnClickListener(new v(this));
        this.f137070n.setText(r1.m(0.0d));
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f137067h;
        z5 z5Var = this.f137082z;
        z5Var.d(luckyMoneyNumInputView);
        z5Var.d(this.f137068i);
        z5Var.d(this.f137069m);
        TextView textView = (TextView) findViewById(R.id.j5_);
        if (textView != null) {
            z5Var.f139087d = textView;
        } else {
            z5Var.getClass();
        }
        if (this.E && this.A == 1) {
            TextView textView2 = (TextView) findViewById(R.id.j5d);
            textView2.setText(getString(R.string.gmb, Integer.valueOf(getIntent().getIntExtra("key_chatroom_num", 8))));
            textView2.setVisibility(0);
        }
        this.I = new e4(new w(this), false);
        ScrollView scrollView = this.f137080x;
        if (scrollView != null) {
            scrollView.setOnTouchListener(new x(this));
        }
        this.f137068i.setType(this.A);
        if (this.E && getIntent().getIntExtra("key_chatroom_num", 0) == 0) {
            this.f137068i.requestFocus();
        } else {
            this.f137067h.requestFocus();
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 2) {
                if (i17 == -1 && intent != null) {
                    String stringExtra = intent.getStringExtra("Select_Conv_User");
                    g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(N6()), 7, stringExtra);
                    if (x8.K0(stringExtra)) {
                        finish();
                    } else {
                        doSceneProgress(new a6(stringExtra.replaceAll(",", "|"), this.C, 1, "v1.0"));
                    }
                } else if (i17 == 0) {
                    Intent intent2 = new Intent();
                    intent2.setClass(getContext(), LuckyMoneyMyRecordUI.class);
                    intent2.putExtra("key_type", 1);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
        } else if (i17 == -1) {
            g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(N6()), 5);
            String stringExtra2 = getIntent().getStringExtra("key_username");
            if (!this.E || x8.K0(stringExtra2)) {
                K6();
                new q3().postDelayed(new i(this), 200L);
                this.f137072p.setOnClickListener(new k(this));
                ((ImageView) findViewById(R.id.j59)).setOnClickListener(new l(this));
            } else {
                e1.S(this, getString(R.string.fw6));
                Map mapC = da.c(this.G, "msg", null);
                if (mapC == null) {
                    m2.e("MicroMsg.LuckyMoneyPrepareUI", "luckymoneyPrepareUI onActivityResult values is null", null);
                    finish();
                    return;
                }
                String str = (String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid");
                if (m.ma().ya().a(str)) {
                    m2.j("MicroMsg.LuckyMoneyPrepareUI", "insert a local msg for luckymoney", null);
                    if (!z4.C(this.G, stringExtra2, 1)) {
                        m2.e("MicroMsg.LuckyMoneyPrepareUI", "LuckyMoneyUtil.sendLocalMsg fail!", null);
                        m.ma().ya().b(str);
                    }
                } else {
                    m2.e("MicroMsg.LuckyMoneyPrepareUI", "it is a duplicate msg", null);
                }
                finish();
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        this.A = getIntent().getIntExtra("key_type", 1);
        this.B = getIntent().getIntExtra("key_way", 3);
        this.E = getIntent().getIntExtra("key_from", 0) == 1;
        this.H = getIntent().getIntExtra("pay_channel", -1);
        doSceneProgress(new k5(0, "v1.0", 0), false);
        x0 x0VarA = m.ma().aa().a();
        this.F = x0VarA;
        Objects.toString(x0VarA);
        initView();
        g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(N6()), 1);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        z5 z5Var = this.f137082z;
        ((LinkedList) z5Var.f139084a).clear();
        z5Var.f139087d = null;
        this.I.e();
        Dialog dialog = this.f137076t;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f137076t.dismiss();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        View view;
        if (i16 != 4 || (view = this.f137074r) == null || !view.isShown()) {
            return super.onKeyUp(i16, keyEvent);
        }
        hideTenpayKB();
        return true;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof u5) {
            Dialog dialog = this.f137076t;
            if (dialog != null && dialog.isShowing()) {
                this.f137076t.hide();
            }
            if (i16 != 0 || i17 != 0) {
                if (i17 != 401) {
                    e1.S(this, str);
                    return true;
                }
                this.f137071o.setEnabled(false);
                this.f137071o.setClickable(false);
                this.I.c(5000L, 5000L);
                e1.S(this, str);
                return true;
            }
            u5 u5Var = (u5) n1Var;
            this.D = u5Var.f136939n;
            this.C = u5Var.f136936h;
            this.G = u5Var.f136938m;
            PayInfo payInfo = new PayInfo();
            payInfo.f181654m = u5Var.f136937i;
            payInfo.f181649e = 37;
            payInfo.f181651g = this.H;
            mq4.z.e(this, payInfo, 1);
            return true;
        }
        if (n1Var instanceof a6) {
            if (i16 == 0 && i17 == 0) {
                if (this.E) {
                    e1.S(this, getString(R.string.fw6));
                    finish();
                } else {
                    K6();
                    this.f137078v.postDelayed(new d(this), 1000L);
                }
                return true;
            }
            if (i17 == 402) {
                e1.z(getContext(), str, "", getString(R.string.gnq), getString(R.string.f46319sg), new e(this), new f(this));
                return true;
            }
        } else if (n1Var instanceof k5) {
            if (i16 == 0 && i17 == 0) {
                k5 k5Var = (k5) n1Var;
                x0 x0VarA = m.ma().aa().a();
                this.F = x0VarA;
                Objects.toString(x0VarA);
                if (this.A == 1) {
                    this.f137068i.setMaxAmount(this.F.f136957e);
                } else {
                    this.f137068i.setMaxAmount(this.F.f136960h);
                }
                this.f137068i.setMinAmount(this.F.f136962m);
                this.f137067h.setMaxNum(this.F.f136956d);
                if (k5Var.f136743i && this.E) {
                    TextView textView = (TextView) findViewById(R.id.j5a);
                    textView.setOnClickListener(new g(this));
                    g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(N6()), 8);
                    textView.setVisibility(0);
                }
                if (x8.K0(k5Var.f136745n)) {
                    this.f137081y.setVisibility(8);
                } else {
                    m2.j("MicroMsg.LuckyMoneyPrepareUI", "Put notice :" + k5Var.f136745n, null);
                    this.f137081y.setText(k5Var.f136745n);
                    if (!x8.K0(k5Var.f136746o)) {
                        this.f137081y.setOnClickListener(new h(this, k5Var));
                    }
                    this.f137081y.setVisibility(0);
                }
                tj tjVar = new tj();
                tjVar.f138843a = getResources().getColor(R.color.a_w);
                wj.a(this, this.f137079w, k5Var.f136753v, tjVar);
            }
            return true;
        }
        return false;
    }

    public void setEditFocusListener(View view, int i16, boolean z16) {
        this.f137073q = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.f137074r = findViewById(R.id.o1v);
        View viewFindViewById = findViewById(R.id.tenpay_push_down);
        EditText editText = (EditText) view.findViewById(R.id.j1d);
        if (this.f137073q == null || editText == null || this.f137074r == null) {
            return;
        }
        r1.x0(editText);
        editText.setOnFocusChangeListener(new o(this, z16, i16, editText));
        editText.setOnClickListener(new p(this, z16, i16, editText));
        viewFindViewById.setOnClickListener(new r(this));
    }
}
