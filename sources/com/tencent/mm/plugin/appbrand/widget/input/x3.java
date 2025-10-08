package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class x3 extends LinearLayout implements t4 {

    /* renamed from: d */
    public boolean f86452d;

    /* renamed from: e */
    public w3 f86453e;

    /* renamed from: f */
    public ViewGroup f86454f;

    /* renamed from: g */
    public EditText f86455g;

    /* renamed from: h */
    public x81.b f86456h;

    /* renamed from: i */
    public int f86457i;

    public x3(Context context) {
        super(context);
        this.f86452d = false;
        this.f86456h = null;
        this.f86457i = -1;
        v3 v3Var = new v3(this);
        setId(R.id.y7);
        setOrientation(1);
        setBackgroundColor(-1);
        ee1.d dVar = (ee1.d) uc.f.a(ee1.d.class);
        Context context2 = getContext();
        ((com.tencent.mm.plugin.appbrand.utils.x4) dVar).getClass();
        this.f86454f = ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).aa(context2, this, new com.tencent.mm.plugin.appbrand.utils.w4(v3Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setInputReceiver(ee1.b bVar) {
        w4 w4VarA;
        if (bVar == 0) {
            return;
        }
        boolean z16 = bVar instanceof View;
        if (z16 && (w4VarA = v4.a(((View) bVar).getContext())) != null) {
            w4VarA.hideVKB();
        }
        if (bVar instanceof EditText) {
            EditText editText = (EditText) bVar;
            editText.setShowSoftInputOnFocus(false);
            l5.b(editText).hideSoftInputFromInputMethod(editText.getWindowToken(), 0);
        }
        if (z16) {
            ((View) bVar).requestFocus();
        }
        ((com.tencent.mm.plugin.appbrand.utils.x4) ((ee1.d) uc.f.a(ee1.d.class))).a(this.f86454f, bVar);
    }

    public static x3 v(View view, x81.b bVar) {
        x3 x3Var = (x3) view.getRootView().findViewById(R.id.y7);
        g1 g1VarD = g1.d(view);
        if (g1VarD == null) {
            return null;
        }
        if (x3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWcPayNumberKeyboardPanel", "set new AppBrandWcPayNumberKeyboardPanel", null);
            x3Var = new x3(view.getContext());
        }
        g1VarD.a(x3Var, false);
        if (bVar != null && bVar != x3Var.f86456h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWcPayNumberKeyboardPanel", "set mComponentView %s", bVar.toString());
            x3Var.f86456h = bVar;
        }
        return x3Var;
    }

    public EditText getAttachedEditText() {
        return this.f86455g;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return 0;
    }

    public int getPanelHeight() {
        return is4.a.b(getContext(), 240);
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

    public <_Input extends EditText & ee1.b> void setInputEditText(_Input _input) {
        this.f86455g = _input;
        setInputReceiver(_input);
    }

    public <_InputEventReceiver extends ee1.b> void setInputEventReceiver(_InputEventReceiver _inputeventreceiver) {
        ((com.tencent.mm.plugin.appbrand.utils.x4) ((ee1.d) uc.f.a(ee1.d.class))).a(this.f86454f, _inputeventreceiver);
        setInputReceiver(_inputeventreceiver);
    }

    public void setOnDoneListener(w3 w3Var) {
        this.f86453e = w3Var;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        w3 w3Var;
        if (getVisibility() == i16 && (getVisibility() == 0 || getVisibility() == 8)) {
            return;
        }
        if (i16 == 0) {
            super.setVisibility(i16);
            return;
        }
        super.setVisibility(8);
        if (this.f86452d || (w3Var = this.f86453e) == null) {
            return;
        }
        this.f86452d = true;
        w3Var.onDone();
        this.f86452d = false;
    }

    public void u() {
        this.f86454f.setVisibility(8);
        setVisibility(8);
        EditText editText = this.f86455g;
        if (editText != null) {
            editText.clearFocus();
            this.f86455g = null;
            this.f86453e = null;
            this.f86452d = false;
        }
        ee1.d dVar = (ee1.d) uc.f.a(ee1.d.class);
        ViewGroup viewGroup = this.f86454f;
        ((com.tencent.mm.plugin.appbrand.utils.x4) dVar).getClass();
        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).getClass();
        if (viewGroup instanceof WcPayKeyboard) {
            ((WcPayKeyboard) viewGroup).i();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletService", "hideNumKeyboard error, kbView is not WcPayKeyboard", null);
        }
    }

    public void w(ee1.b bVar) {
        if (bVar == null) {
            return;
        }
        setInputEventReceiver(bVar);
        this.f86454f.setVisibility(0);
        setVisibility(0);
        ee1.d dVar = (ee1.d) uc.f.a(ee1.d.class);
        ViewGroup viewGroup = this.f86454f;
        ((com.tencent.mm.plugin.appbrand.utils.x4) dVar).getClass();
        ((gf4.g) ((vm4.l) bv4.n0.c(vm4.l.class))).da(viewGroup);
    }
}
