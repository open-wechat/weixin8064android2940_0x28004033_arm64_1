package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.sj;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TempSecureEditText;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import wq4.eq5;
import wq4.fq5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI;", "Lcom/tencent/mm/ui/MMWizardActivity;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TeenModePrivatePwdUI extends MMWizardActivity {

    /* renamed from: s */
    public static final /* synthetic */ int f162998s = 0;

    /* renamed from: n */
    public com.tencent.mm.ui.widget.dialog.r3 f163004n;

    /* renamed from: o */
    public boolean f163005o;

    /* renamed from: q */
    public MyKeyboardWindow f163007q;

    /* renamed from: r */
    public View f163008r;

    /* renamed from: f */
    public final oh5.g f162999f = oh5.h.a(new w6(this));

    /* renamed from: g */
    public final oh5.g f163000g = oh5.h.a(new e7(this));

    /* renamed from: h */
    public final oh5.g f163001h = oh5.h.a(new y6(this));

    /* renamed from: i */
    public final oh5.g f163002i = oh5.h.a(new v6(this));

    /* renamed from: m */
    public final oh5.g f163003m = oh5.h.a(x6.f163282d);

    /* renamed from: p */
    public final oh5.g f163006p = oh5.h.a(new f7(this));

    public static final void R6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        teenModePrivatePwdUI.getClass();
        if (nt0.b2.X()) {
            if (((l44.a0) bv4.n0.c(l44.a0.class)).Hd() == null) {
                teenModePrivatePwdUI.S6(4);
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(teenModePrivatePwdUI.getContext());
            r1Var.g(teenModePrivatePwdUI.getString(R.string.jtu));
            r1Var.j(teenModePrivatePwdUI.getString(R.string.sg));
            r1Var.m(R.string.ya);
            r1Var.l(new m6(teenModePrivatePwdUI));
            r1Var.o();
            return;
        }
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc("wxalitebff7a643e2eefdb070cb79979b6ddd7f");
        if (teenModePrivatePwdUI.W6()) {
            Bundle bundle = new Bundle();
            bundle.putString("appId", "wxalitebff7a643e2eefdb070cb79979b6ddd7f");
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/entry/index");
            bundle.putDouble("heightPercent", 1.0d);
            bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
            bundle.putBoolean("forbidRightGesture", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePrivatePwdUI", "open liteapp:wxalitebff7a643e2eefdb070cb79979b6ddd7f,page:", null);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(teenModePrivatePwdUI.getContext(), bundle, true, false, null);
        }
        if (teenModePrivatePwdUI.W6()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=parental/resetpassword");
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.n(teenModePrivatePwdUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, 101);
        ((m44.t1) bv4.n0.c(m44.t1.class)).m(30);
    }

    public final byte[] Q6(byte[] bArr, byte[] bArr2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePrivatePwdUI", "HmacSHA256Encrypt: %s   %s   %s", x8.l(bArr), x8.l(bArr2), x8.l(mac.doFinal(bArr2)));
            byte[] bArrDoFinal = mac.doFinal(bArr2);
            kotlin.jvm.internal.o.f(bArrDoFinal, "doFinal(...)");
            return bArrDoFinal;
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public final void S6(int i16) {
        eq5 eq5Var = new eq5();
        eq5Var.f398405g = i16;
        eq5Var.f398406h = ((m44.t1) bv4.n0.c(m44.t1.class)).f302564h;
        eq5Var.f398407i = 2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4277;
        lVar.f66576c = "/cgi-bin/micromsg-bin/setteenagermodepwd";
        lVar.f66574a = eq5Var;
        lVar.f66575b = new fq5();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar.a());
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        LifecycleScope lifecycleScopeB3 = ((mb3.b) c1VarA).B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.c(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, kotlinx.coroutines.z0.DEFAULT, new a6(jVarA, this, i16, null));
    }

    public final com.tencent.mm.protobuf.g T6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePrivatePwdUI", "getEncryptBuf, %s, %s", str, rg0.j1.b().j());
        Charset charset = wk5.c.f393260a;
        byte[] bytes = str.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strJ = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
        byte[] bytes2 = strJ.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
        byte[] bArrQ6 = Q6(bytes, bytes2);
        String strJ2 = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ2, "getUinString(...)");
        byte[] bytes3 = strJ2.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
        byte[] bArrQ62 = Q6(bArrQ6, bytes3);
        return new com.tencent.mm.protobuf.g(bArrQ62, 0, bArrQ62.length);
    }

    public final TempSecureEditText U6() {
        Object value = ((oh5.n) this.f163002i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TempSecureEditText) value;
    }

    public final int V6() {
        return ((Number) ((oh5.n) this.f162999f).getValue()).intValue();
    }

    public final boolean W6() {
        return ((Boolean) ((oh5.n) this.f163003m).getValue()).booleanValue();
    }

    public final int X6() {
        return ((Number) ((oh5.n) this.f163001h).getValue()).intValue();
    }

    public final boolean Y6() {
        return ((Boolean) ((oh5.n) this.f163000g).getValue()).booleanValue();
    }

    public final boolean Z6() {
        return ((Boolean) ((oh5.n) this.f163006p).getValue()).booleanValue();
    }

    public final void a7() {
        int i16 = X6() == 1 ? R.string.jtl : R.string.jtb;
        TextView textView = (TextView) findViewById(R.id.cu2);
        if (Y6()) {
            textView.setText(getString(i16));
            textView.setTextColor(textView.getResources().getColor(R.color.a0b));
            textView.setVisibility((V6() == 1 || V6() == 5) ? 8 : 0);
        }
    }

    public final String b7() {
        return U6().getText().toString();
    }

    public final void c7(String str) {
        TextView textView = (TextView) findViewById(R.id.cu2);
        textView.setText(str);
        textView.setVisibility(0);
        textView.setTextColor(textView.getResources().getColor(R.color.ac));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cyb;
    }

    public final void hideTenpayKB() {
        View view = this.f163008r;
        if (view == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        if (view == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        if (view.isShown()) {
            View view2 = this.f163008r;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("mKBLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 100 && i17 == 0 && intent != null) {
            String stringExtra = intent.getStringExtra("result_err");
            if (stringExtra == null) {
                stringExtra = "";
            }
            c7(stringExtra);
            return;
        }
        if (i16 != 100 || i17 != -1) {
            if (i16 != 101 || intent == null) {
                return;
            }
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            Map map = (Map) (bundleExtra != null ? bundleExtra.getSerializable("next_params") : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePrivatePwdUI", "onActivityResult: %s", map);
            if (map != null && wk5.i0.n("goback", (String) map.get("next_step"), true)) {
                if (X6() == 3) {
                    Intent intent2 = new Intent(getContext(), (Class<?>) SettingsTeenModeMain.class);
                    intent2.addFlags(67108864);
                    intent2.putExtra("intent_close_me", true);
                    intent2.putExtra("intent_from_sys_to_inner", this.f163005o);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    finish();
                }
            }
            ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(7);
            rg0.j1.d().g(new com.tencent.mm.modelsimple.o0(nt0.w1.s()));
            return;
        }
        if (nt0.b2.X() && ((l44.a0) bv4.n0.c(l44.a0.class)).Hd() == null) {
            Intent intent3 = new Intent(this, (Class<?>) BindGuardianUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent3);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent4 = new Intent(this, (Class<?>) SettingsTeenModeMain.class);
            intent4.addFlags(67108864);
            intent4.putExtra("intent_from_sys_to_inner", this.f163005o);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        n6 n6Var = new n6(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(n6Var, 200L, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i16;
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        if (((l44.a0) bv4.n0.c(l44.a0.class)).A2() && !((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            this.f163005o = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TeenModePrivatePwdUI", "process:{" + V6() + "}, scene:{" + X6() + "}, stepOne:" + Y6(), null);
        if (V6() == 4) {
            if (nt0.b2.X() && ((l44.a0) bv4.n0.c(l44.a0.class)).Hd() == null) {
                Intent intent = new Intent(this, (Class<?>) BindGuardianUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                rd5.u0 u0Var = rd5.t0.f344539d;
                o6 o6Var = new o6(this);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(o6Var, 200L, false);
                return;
            }
            if (Z6()) {
                setResult(-1);
                finish();
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) SettingsTeenModeMain.class);
            intent2.addFlags(67108864);
            intent2.putExtra("intent_from_sys_to_inner", this.f163005o);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            rd5.u0 u0Var2 = rd5.t0.f344539d;
            p6 p6Var = new p6(this);
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(p6Var, 200L, false);
            return;
        }
        if (V6() == 3 && !Y6()) {
            i16 = R.string.jta;
        } else if (V6() == 1 || V6() == 5) {
            i16 = X6() == 3 ? R.string.jtj : R.string.jtm;
        } else if (V6() == 2) {
            i16 = Y6() ? R.string.jth : R.string.jti;
            ((m44.t1) bv4.n0.c(m44.t1.class)).m(15);
        } else {
            i16 = R.string.jt_;
        }
        ((TextView) findViewById(R.id.obc)).setText(getString(i16));
        View viewFindViewById = findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        sj.b((TextView) viewFindViewById);
        a7();
        TextView textView = (TextView) findViewById(R.id.nty);
        if (V6() == 3 && X6() != 1 && Y6() && !nt0.b2.X()) {
            textView.setVisibility(0);
        }
        textView.setOnClickListener(new q6(this, textView));
        TextView textView2 = (TextView) findViewById(R.id.gcp);
        if (textView2 != null && W6()) {
            textView2.setVisibility(8);
        }
        TextView textView3 = (TextView) findViewById(R.id.gcr);
        if (V6() == 1 && X6() != 3) {
            Object parent = textView3.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
            View view = (View) parent;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (W6()) {
            textView3.setText(textView3.getResources().getString(R.string.jtk));
        }
        textView3.setOnClickListener(new r6(this));
        U6().addTextChangedListener(new t6(this));
        View viewFindViewById2 = findViewById(com.tenpay.R.id.tenpay_push_down);
        if (viewFindViewById2 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideKeyboardPushDownBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideKeyboardPushDownBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = findViewById(com.tenpay.R.id.tenpay_keyboard_top_line);
        if (viewFindViewById3 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideKeyboardPushDownBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "hideKeyboardPushDownBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TempSecureEditText tempSecureEditTextU6 = U6();
        View viewFindViewById4 = findViewById(com.tenpay.R.id.tenpay_num_keyboard);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type com.tenpay.android.wechat.MyKeyboardWindow");
        this.f163007q = (MyKeyboardWindow) viewFindViewById4;
        View viewFindViewById5 = findViewById(com.tenpay.R.id.tenpay_keyboard_layout);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.view.View");
        this.f163008r = viewFindViewById5;
        View viewFindViewById6 = findViewById(com.tenpay.R.id.tenpay_push_down);
        kotlin.jvm.internal.o.e(viewFindViewById6, "null cannot be cast to non-null type android.view.View");
        if (this.f163007q == null) {
            kotlin.jvm.internal.o.o("mKeyboard");
            throw null;
        }
        if (this.f163008r == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        View.OnFocusChangeListener onFocusChangeListener = tempSecureEditTextU6.getOnFocusChangeListener();
        hideVKB();
        tempSecureEditTextU6.setInputType(0);
        tempSecureEditTextU6.setPwdLength(4);
        tempSecureEditTextU6.setOnFocusChangeListener(new b7(this, false, onFocusChangeListener, 0, tempSecureEditTextU6));
        tempSecureEditTextU6.setOnClickListener(new c7(this, false, 0, tempSecureEditTextU6));
        viewFindViewById6.setOnClickListener(new d7(this));
        showTenpayKB();
        U6().setIsPasswordFormat(true, true);
        U6().requestFocus();
        setBackBtn(new u6(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public final void showTenpayKB() {
        View view = this.f163008r;
        if (view == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        if (view == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        if (view.isShown()) {
            return;
        }
        View view2 = this.f163008r;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mKBLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "showTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/teenmode/ui/TeenModePrivatePwdUI", "showTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
