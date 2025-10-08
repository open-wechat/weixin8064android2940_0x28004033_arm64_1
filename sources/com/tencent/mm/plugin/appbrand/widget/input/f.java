package com.tencent.mm.plugin.appbrand.widget.input;

import android.graphics.Rect;
import android.text.Editable;
import android.text.Selection;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.za;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public abstract class f extends y45.b2 implements o4 {

    /* renamed from: d */
    public z4 f86176d;

    /* renamed from: e */
    public x4 f86177e;

    /* renamed from: f */
    public final int f86178f;

    /* renamed from: g */
    public final String f86179g;

    /* renamed from: h */
    public final WeakReference f86180h;

    /* renamed from: i */
    public final View.OnFocusChangeListener f86181i = new c(this);

    /* renamed from: m */
    public final a45.e f86182m = new d(this);

    /* renamed from: n */
    public u4 f86183n = null;

    public f(String str, com.tencent.mm.plugin.appbrand.page.p5 p5Var, int i16) {
        this.f86179g = str;
        this.f86180h = new WeakReference(p5Var);
        this.f86178f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean a() {
        return q();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        z4 z4Var = this.f86176d;
        if (z4Var != null) {
            ((s0) z4Var).a(editable == null ? "" : editable.toString(), Selection.getSelectionEnd(editable), y4.CHANGED);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public Editable currentValue() {
        if (n() == null) {
            return null;
        }
        return n().getEditableText();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public final void d(String str, Integer num) {
        t(str);
        Integer numValueOf = Integer.valueOf(num == null ? -1 : num.intValue());
        b.b(n(), numValueOf.intValue(), numValueOf.intValue());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public final int e() {
        return this.f86178f;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public final void f(int i16) throws JSONException {
        x4 x4Var = this.f86177e;
        if (x4Var != null) {
            t0 t0Var = (t0) x4Var;
            int i17 = t0Var.f86398b;
            try {
                com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) t0Var.f86397a.get();
                if (p5Var == null) {
                    return;
                }
                int iE = zc1.z.e(i16);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("inputId", i17);
                    try {
                        jSONObject.put("height", iE);
                        p5Var.e("onKeyboardShow", jSONObject.toString(), 0);
                        new com.tencent.mm.plugin.appbrand.jsapi.o1().x(i16, p5Var.c1(), p5Var, Integer.valueOf(i17));
                    } catch (JSONException e16) {
                        throw new lf0.f(e16);
                    }
                } catch (JSONException e17) {
                    throw new lf0.f(e17);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public boolean g(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        return p5Var != null && p5Var == this.f86180h.get();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o4
    public EditText h() {
        return n();
    }

    public final boolean j(ge1.i iVar) {
        ge1.i iVarS = s(iVar);
        if (iVarS == null) {
            return false;
        }
        Integer num = iVarS.f237713n;
        if (num == null) {
            iVarS.f237713n = 140;
        } else if (num.intValue() <= 0) {
            iVarS.f237713n = Integer.MAX_VALUE;
        }
        if (n() == null) {
            return false;
        }
        u1 u1VarG = u1.g(n());
        int iIntValue = iVarS.f237713n.intValue();
        u1VarG.f1004f = 0;
        u1VarG.f1003e = iIntValue;
        u1VarG.f999a = false;
        u1VarG.f1005g = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_1;
        u1VarG.d(this.f86182m);
        return true;
    }

    public final void k() {
        za zaVar;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get();
        if (p5Var == null || (zaVar = p5Var.L) == null) {
            return;
        }
        r.f86375b.b(zaVar);
    }

    public final void l(Editable editable) {
        z4 z4Var = this.f86176d;
        if (z4Var != null) {
            ((s0) z4Var).a(editable == null ? "" : editable.toString(), Selection.getSelectionEnd(editable), y4.COMPLETE);
        }
    }

    public final void m(Editable editable, String str, String str2) throws JSONException {
        z4 z4Var = this.f86176d;
        if (z4Var != null) {
            String string = editable == null ? "" : editable.toString();
            int selectionEnd = Selection.getSelectionEnd(editable);
            s0 s0Var = (s0) z4Var;
            s0Var.getClass();
            try {
                com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) s0Var.f86384a.get();
                if (p5Var == null) {
                    return;
                }
                JSONObject jSONObjectPut = new JSONObject().put("value", string).put("keyCode", (int) ((d4) ((s4) s0Var.f86385b.n())).getLastKeyPressed()).put("inputId", s0Var.f86386c).put("cursor", selectionEnd);
                if (str != null) {
                    jSONObjectPut.put("encryptValue", str);
                }
                if (str2 != null) {
                    jSONObjectPut.put("encryptError", str2);
                }
                String string2 = jSONObjectPut.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandInputJsApiHandler", "onKeyboardCompleteWithEncryptedValue, eventData: " + string2, null);
                p5Var.e("onKeyboardComplete", string2, 0);
            } catch (Exception unused) {
            }
        }
    }

    public abstract EditText n();

    public abstract Rect o();

    public abstract boolean p(boolean z16);

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean q() {
        o oVar;
        EditText editTextN = n();
        if (editTextN == 0) {
            return false;
        }
        s4 s4Var = (s4) editTextN;
        View.OnFocusChangeListener onFocusChangeListener = this.f86181i;
        d4 d4Var = (d4) s4Var;
        if (onFocusChangeListener != null) {
            ((t0.n) d4Var.f86140i).remove(onFocusChangeListener);
        }
        editTextN.removeTextChangedListener(this);
        d4Var.n();
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get();
        if (p5Var == null || (oVar = (o) p5Var.R0()) == null) {
            return false;
        }
        oVar.p(editTextN);
        q1.h(p5Var, s4Var);
        return true;
    }

    public final void r() {
        za zaVar;
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) this.f86180h.get();
        if (p5Var == null || (zaVar = p5Var.L) == null) {
            return;
        }
        r.f86375b.c(zaVar);
    }

    public abstract ge1.i s(ge1.i iVar);

    public abstract boolean t(String str);
}
