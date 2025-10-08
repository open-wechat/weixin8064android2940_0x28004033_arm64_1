package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class v2 extends f {

    /* renamed from: o, reason: collision with root package name */
    public final String f86433o;

    /* renamed from: p, reason: collision with root package name */
    public final String f86434p;

    /* renamed from: q, reason: collision with root package name */
    public a3 f86435q;

    /* renamed from: r, reason: collision with root package name */
    public e3 f86436r;

    /* renamed from: s, reason: collision with root package name */
    public ge1.i f86437s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f86438t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f86439u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f86440v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(String inputType, com.tencent.mm.plugin.appbrand.page.p5 pageView, ge1.f inputParams) {
        String str;
        a3 a3Var;
        nt0.i2 i2VarB;
        super(inputType, pageView, inputParams.Q);
        kotlin.jvm.internal.o.g(inputType, "inputType");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(inputParams, "inputParams");
        this.f86433o = "MicroMsg.AppBrand.AppBrandSecureInputComponent#" + this.f86178f;
        Integer num = inputParams.X;
        String strF = null;
        if (num != null) {
            str = String.format("AppBrandSecureInput#%s#%s", Arrays.copyOf(new Object[]{Integer.valueOf(pageView.getComponentId()), num}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            str = null;
        }
        this.f86434p = str;
        Context context = pageView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f86435q = new a3(context);
        pageView.f(new r2(this));
        a3 a3Var2 = this.f86435q;
        if (a3Var2 != null) {
            a3Var2.setListener(new s2(this));
        }
        if (str != null && (i2VarB = nt0.k2.d().b(str)) != null) {
            strF = i2VarB.f("SecureInputValue", null);
        }
        if ((strF == null || strF.length() == 0) || (a3Var = this.f86435q) == null) {
            return;
        }
        a3Var.setText(strF);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public int b() {
        ge1.i iVar = this.f86437s;
        Integer num = iVar != null ? iVar.f237724y : null;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean c(int i16, int i17, boolean z16) {
        e3 e3Var;
        a3 a3Var = this.f86435q;
        String str = this.f86433o;
        if (a3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "showKeyboard, inputWidget is null", null);
            return false;
        }
        WeakReference weakReference = this.f86180h;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
        ViewGroup viewGroup = p5Var != null ? p5Var.F : null;
        if (viewGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "showKeyboard, pageContentView is null", null);
            return false;
        }
        c3 c3Var = e3.f86164n;
        ge1.i iVar = this.f86437s;
        Boolean bool = iVar != null ? iVar.G : null;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        com.tencent.mm.plugin.appbrand.page.p5 p5Var2 = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
        e3 e3VarB = c3Var.b(viewGroup, zBooleanValue, p5Var2 != null ? p5Var2.d1() : null);
        this.f86436r = e3VarB;
        if (e3VarB == null) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "showKeyboard, keyboardPanel is null", null);
            return false;
        }
        this.f86439u = true;
        k();
        this.f86438t = z16;
        if (z16 && (e3Var = this.f86436r) != null) {
            AppBrandSecureKeyboard appBrandSecureKeyboard = e3Var.f86168g;
            TextView textView = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_0"));
            textView.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView.setBackgroundResource(R.drawable.b5p);
            TextView textView2 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_1"));
            textView2.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView2.setBackgroundResource(R.drawable.b5p);
            TextView textView3 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_2"));
            textView3.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView3.setBackgroundResource(R.drawable.b5p);
            TextView textView4 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_3"));
            textView4.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView4.setBackgroundResource(R.drawable.b5p);
            TextView textView5 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_4"));
            textView5.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView5.setBackgroundResource(R.drawable.b5p);
            TextView textView6 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_5"));
            textView6.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView6.setBackgroundResource(R.drawable.b5p);
            TextView textView7 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_6"));
            textView7.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView7.setBackgroundResource(R.drawable.b5p);
            TextView textView8 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_7"));
            textView8.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView8.setBackgroundResource(R.drawable.b5p);
            TextView textView9 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_8"));
            textView9.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView9.setBackgroundResource(R.drawable.b5p);
            TextView textView10 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_9"));
            textView10.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView10.setBackgroundResource(R.drawable.b5p);
            TextView textView11 = (TextView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_x"));
            textView11.setTextColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            textView11.setBackgroundResource(R.drawable.b5k);
            appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_d")).setBackgroundResource(R.drawable.b5k);
            ((WeImageView) appBrandSecureKeyboard.findViewById(appBrandSecureKeyboard.getId("tenpay_keyboard_d_inner"))).setIconColor(appBrandSecureKeyboard.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            appBrandSecureKeyboard.findViewById(R.id.root_view).setBackgroundResource(R.color.BW_BG_100);
            appBrandSecureKeyboard.findViewById(R.id.divider1).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider2).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider3).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider4).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider5).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider6).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider7).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider8).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider9).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider10).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider11).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
            appBrandSecureKeyboard.findViewById(R.id.divider12).setBackgroundResource(R.color.UN_BW_0_Alpha_0_1);
        }
        e3 e3Var2 = this.f86436r;
        if (e3Var2 != null) {
            e3Var2.u(this.f86435q);
        }
        e3 e3Var3 = this.f86436r;
        if (e3Var3 != null) {
            e3Var3.setOnDoneListener(new t2(this));
        }
        b.b(n(), i16, i17);
        c1.b(weakReference).d(this.f86178f);
        this.f86439u = false;
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f, com.tencent.mm.plugin.appbrand.widget.input.o4
    public Editable currentValue() {
        Editable editableCurrentValue = super.currentValue();
        Objects.toString(editableCurrentValue);
        return editableCurrentValue;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public View getInputPanel() {
        e3 e3VarV = v();
        Objects.toString(e3VarV);
        return e3VarV;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean hideKeyboard() {
        e3 e3VarV = v();
        if (e3VarV == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f86433o, "hideKeyboardInternal, keyboardPanel is null", null);
            return false;
        }
        if (!w()) {
            return false;
        }
        e3VarV.setVisibility(8);
        EditText editText = e3VarV.f86169h;
        if (editText != null) {
            editText.clearFocus();
            e3VarV.f86169h = null;
            e3VarV.f86170i = null;
            e3VarV.f86171m = false;
        }
        Objects.toString(this.f86435q);
        a3 a3Var = this.f86435q;
        if (a3Var != null) {
            a3Var.setFocusable(false);
            a3Var.setFocusableInTouchMode(false);
            a3Var.setEnabled(false);
        }
        r();
        c1.b(this.f86180h).c(this.f86178f);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean i() {
        ge1.i iVar = this.f86437s;
        if (iVar != null) {
            return kotlin.jvm.internal.o.b(Boolean.TRUE, iVar.B);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public EditText n() {
        Objects.toString(this.f86435q);
        return this.f86435q;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public Rect o() {
        ge1.i iVar = this.f86437s;
        if (iVar == null) {
            return null;
        }
        Integer inputLeft = iVar.f237704e;
        kotlin.jvm.internal.o.f(inputLeft, "inputLeft");
        int iIntValue = inputLeft.intValue();
        Integer inputTop = iVar.f237703d;
        kotlin.jvm.internal.o.f(inputTop, "inputTop");
        int iIntValue2 = inputTop.intValue();
        int iIntValue3 = iVar.f237704e.intValue();
        Integer inputWidth = iVar.f237701b;
        kotlin.jvm.internal.o.f(inputWidth, "inputWidth");
        int iIntValue4 = iIntValue3 + inputWidth.intValue();
        int iIntValue5 = iVar.f237703d.intValue();
        Integer inputHeight = iVar.f237702c;
        kotlin.jvm.internal.o.f(inputHeight, "inputHeight");
        return new Rect(iIntValue, iIntValue2, iIntValue4, iIntValue5 + inputHeight.intValue());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean p(boolean z16) {
        if (z16) {
            boolean zW = w();
            if (this.f86439u || zW) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f86433o, "doShowKeyboard, performingShowKeyboard: " + this.f86439u + ", isFocused: " + zW, null);
            } else {
                this.f86439u = true;
                c(-2, -2, this.f86438t);
                this.f86439u = false;
            }
        } else {
            u(false);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public ge1.i s(ge1.i params) {
        a3 a3Var;
        kotlin.jvm.internal.o.g(params, "params");
        ge1.i iVar = this.f86437s;
        if (iVar == null) {
            this.f86437s = params;
        } else if (iVar != null) {
            iVar.a(params);
            g6.f86211a.a(iVar, params);
        }
        a3 a3Var2 = this.f86435q;
        if (a3Var2 == null) {
            return null;
        }
        b.a(a3Var2, this.f86437s);
        ge1.i iVar2 = this.f86437s;
        Integer num = iVar2 != null ? iVar2.I : null;
        if (num != null && (a3Var = this.f86435q) != null) {
            a3Var.setLength$luggage_wxa_app_input_ext_release(num.intValue());
        }
        ((rd5.t0) rd5.t0.f344539d).B(new u2(this, num));
        return this.f86437s;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.f
    public boolean t(String str) {
        if (!(str == null || str.length() == 0)) {
            return false;
        }
        a3 a3Var = this.f86435q;
        if (a3Var != null) {
            a3Var.setText(str);
        }
        return true;
    }

    public final void u(boolean z16) {
        String str;
        String strA;
        String str2;
        boolean zW = w();
        boolean z17 = this.f86440v;
        String str3 = this.f86433o;
        if (z17 || !zW) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "doHideKeyboard, performingHideKeyboard: " + this.f86440v + ", isFocused: " + zW, null);
            return;
        }
        this.f86440v = true;
        if (z16) {
            try {
                strA = b3.a(this.f86435q, (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get(), this.f86437s);
                str = null;
            } catch (IllegalStateException e16) {
                String message = e16.getMessage();
                com.tencent.mm.sdk.platformtools.m2.j(str3, "dispatchKeyboardComplete, encryptErrorMsg: " + message, null);
                str = message;
                strA = null;
            }
            m(currentValue(), strA, str);
        } else {
            l(currentValue());
        }
        a3 a3Var = this.f86435q;
        String realText$luggage_wxa_app_input_ext_release = a3Var != null ? a3Var.getRealText$luggage_wxa_app_input_ext_release() : null;
        if (realText$luggage_wxa_app_input_ext_release != null && (str2 = this.f86434p) != null) {
            nt0.k2.d().c(str2, true).k("SecureInputValue", realText$luggage_wxa_app_input_ext_release);
        }
        hideKeyboard();
        q();
        this.f86440v = false;
        this.f86435q = null;
    }

    public final e3 v() {
        if (this.f86436r == null) {
            a3 a3Var = this.f86435q;
            this.f86436r = a3Var != null ? a3Var.getInputPanel() : null;
        }
        return this.f86436r;
    }

    public boolean w() {
        a3 a3Var = this.f86435q;
        if (a3Var == null) {
            return false;
        }
        if (a3Var != null && true == a3Var.isFocused()) {
            return true;
        }
        e3 e3VarV = v();
        if (e3VarV != null && e3VarV.isShown()) {
            return kotlin.jvm.internal.o.b(e3VarV.getAttachedInputWidget(), this.f86435q);
        }
        return false;
    }
}
