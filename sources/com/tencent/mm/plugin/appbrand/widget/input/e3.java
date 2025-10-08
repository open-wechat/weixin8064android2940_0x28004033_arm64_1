package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class e3 extends LinearLayout implements t4 {

    /* renamed from: n */
    public static final c3 f86164n = new c3(null);

    /* renamed from: d */
    public final int f86165d;

    /* renamed from: e */
    public final String f86166e;

    /* renamed from: f */
    public View f86167f;

    /* renamed from: g */
    public final AppBrandSecureKeyboard f86168g;

    /* renamed from: h */
    public EditText f86169h;

    /* renamed from: i */
    public d3 f86170i;

    /* renamed from: m */
    public boolean f86171m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(Context context, boolean z16, x81.b bVar) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        int iHashCode = hashCode();
        this.f86165d = iHashCode;
        this.f86166e = "MicroMsg.AppBrand.AppBrandSecureKeyboardPanel#" + iHashCode;
        AppBrandSecureKeyboard appBrandSecureKeyboard = new AppBrandSecureKeyboard(context);
        this.f86168g = appBrandSecureKeyboard;
        super.setId(R.id.y8);
        setOrientation(1);
        setBackgroundColor(-1);
        if (z16 && bVar != null) {
            ViewParent parent = bVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(bVar);
            }
            addView(bVar);
            this.f86167f = bVar;
        }
        addView(appBrandSecureKeyboard, new LinearLayout.LayoutParams(-1, -2));
    }

    public final EditText getAttachedInputWidget() {
        Objects.toString(this.f86169h);
        return this.f86169h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.a1.c(this);
    }

    @Override // android.view.View
    public void setId(int i16) {
    }

    public final void setInputWidget(EditText editText) {
        Objects.toString(editText);
        this.f86169h = editText;
        this.f86168g.setInputEditText(editText);
        if (editText != null) {
            editText.setShowSoftInputOnFocus(false);
        }
        if (editText != null) {
            l5.b(editText).hideSoftInputFromInputMethod(editText.getWindowToken(), 0);
        }
        if (editText != null) {
            editText.requestFocus();
        }
    }

    public final void setOnDoneListener(d3 d3Var) {
        Objects.toString(d3Var);
        this.f86170i = d3Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        int visibility = getVisibility();
        String str = this.f86166e;
        if (i16 == visibility && (visibility == 0 || 8 == visibility)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "setVisibility, same visibility", null);
            return;
        }
        if (i16 == 0) {
            super.setVisibility(i16);
            return;
        }
        super.setVisibility(8);
        if (this.f86171m) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "performOnDone, performingOnDone", null);
            return;
        }
        this.f86171m = true;
        d3 d3Var = this.f86170i;
        if (d3Var != null) {
            v2 v2Var = ((t2) d3Var).f86402a;
            String str2 = v2Var.f86433o;
            v2Var.p(false);
        }
        this.f86171m = false;
    }

    @Override // android.view.View
    public String toString() {
        return "AppBrandSecureKeyboardPanel#" + this.f86165d;
    }

    public final void u(EditText editText) {
        EditText editText2;
        if (editText == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f86166e, "show, inputWidget is null", null);
            return;
        }
        if (!kotlin.jvm.internal.o.b(editText, this.f86169h) && (editText2 = this.f86169h) != null) {
            editText2.clearFocus();
            this.f86169h = null;
            this.f86170i = null;
            this.f86171m = false;
        }
        setInputWidget(editText);
        setVisibility(0);
    }

    public final void v(boolean z16, x81.b bVar) {
        if (!z16) {
            View view = this.f86167f;
            if (view != null && kotlin.jvm.internal.o.b(this, view.getParent())) {
                removeView(view);
            }
            this.f86167f = null;
            return;
        }
        View view2 = this.f86167f;
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        if (bVar != null) {
            ViewParent parent2 = bVar.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(bVar);
            }
            addView(bVar, 0);
        }
        this.f86167f = bVar;
    }
}
