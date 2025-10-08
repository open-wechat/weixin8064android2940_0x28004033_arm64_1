package mf;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.c3;
import com.tencent.mm.plugin.appbrand.widget.input.e3;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.u4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import nt0.i2;
import nt0.k2;
import rd5.t0;

/* loaded from: classes12.dex */
public final class i0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.t f304669a;

    /* renamed from: b, reason: collision with root package name */
    public di5.r f304670b;

    /* renamed from: c, reason: collision with root package name */
    public final e3 f304671c;

    /* renamed from: d, reason: collision with root package name */
    public ge1.f f304672d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f304673e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f304674f;

    /* renamed from: g, reason: collision with root package name */
    public final f f304675g;

    /* renamed from: h, reason: collision with root package name */
    public String f304676h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.w f304677i;

    public i0(com.tencent.mm.plugin.appbrand.jsapi.t appBrandPage, InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(appBrandPage, "appBrandPage");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f304669a = appBrandPage;
        c3 c3Var = e3.f86164n;
        View contentView = appBrandPage.getContentView();
        kotlin.jvm.internal.o.f(contentView, "getContentView(...)");
        e3 e3VarB = c3Var.b(contentView, false, null);
        kotlin.jvm.internal.o.d(e3VarB);
        this.f304671c = e3VarB;
        Context context = appBrandPage.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f304675g = new f(context, inputConnection);
        this.f304677i = new f0(this);
    }

    @Override // mf.g
    public void a(boolean z16) {
    }

    @Override // mf.g
    public void b() {
        String str;
        i2 i2VarB;
        Integer num;
        boolean z16 = true;
        this.f304674f = true;
        ge1.f fVar = this.f304672d;
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f304669a;
        if (fVar == null || (num = fVar.X) == null) {
            str = null;
        } else {
            str = String.format("AppBrandSecureInput#%s#%s", Arrays.copyOf(new Object[]{Integer.valueOf(tVar.getComponentId()), num}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        this.f304676h = str;
        tVar.f(this.f304677i);
        String str2 = this.f304676h;
        String strF = (str2 == null || (i2VarB = k2.d().b(str2)) == null) ? null : i2VarB.f("SecureInputValue", null);
        if (strF != null && strF.length() != 0) {
            z16 = false;
        }
        e3 e3Var = this.f304671c;
        f fVar2 = this.f304675g;
        if (z16 || this.f304673e) {
            fVar2.setText((CharSequence) null);
            EditText attachedInputWidget = e3Var.getAttachedInputWidget();
            if (attachedInputWidget != null) {
                attachedInputWidget.setText((CharSequence) null);
            }
        } else {
            fVar2.setText(strF);
            EditText attachedInputWidget2 = e3Var.getAttachedInputWidget();
            if (attachedInputWidget2 != null) {
                attachedInputWidget2.setText(strF);
            }
        }
        fVar2.setListener(new h0(this));
        e3Var.u(fVar2);
        this.f304674f = false;
    }

    @Override // mf.g
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
        ge1.f fVar = this.f304672d;
        if (fVar == null) {
            this.f304672d = (ge1.f) params;
        } else {
            kotlin.jvm.internal.o.d(fVar);
            fVar.a(params);
            g6.f86211a.a(fVar, params);
        }
        f fVar2 = this.f304675g;
        ge1.f fVar3 = this.f304672d;
        ge1.f fVar4 = fVar2.A;
        if (fVar4 == null) {
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.widget.input.params.InsertParams");
            fVar2.A = fVar3;
        } else if (fVar3 != null) {
            fVar4.a(fVar3);
            g6.f86211a.a(fVar3, fVar3);
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ge1.f fVar5 = fVar2.A;
        Integer num = fVar5 != null ? fVar5.I : null;
        h0Var.f292782d = num;
        if (num != null) {
            fVar2.f304657w.setInputLength(num.intValue(), ((Number) h0Var.f292782d).intValue());
            fVar2.setMaxEms(((Number) h0Var.f292782d).intValue());
        }
        ((t0) t0.f344539d).B(new e(h0Var, fVar2));
    }

    @Override // mf.g
    public void d(int i16) {
    }

    @Override // mf.g
    public int e() {
        return this.f304671c.getMinimumHeight();
    }

    @Override // mf.g
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return true;
    }

    @Override // mf.g
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
    }

    @Override // mf.g
    public ge1.f getParams() {
        return this.f304672d;
    }

    @Override // mf.g
    public View getView() {
        return this.f304671c;
    }

    @Override // mf.g
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // mf.g
    public void hideKeyboard() {
        String str;
        Editable editableM = m();
        String string = editableM != null ? editableM.toString() : null;
        if (string != null && (str = this.f304676h) != null) {
            k2.d().c(str, true).k("SecureInputValue", string);
        }
        e3 e3Var = this.f304671c;
        e3Var.setVisibility(8);
        EditText editText = e3Var.f86169h;
        if (editText != null) {
            editText.clearFocus();
            e3Var.f86169h = null;
            e3Var.f86170i = null;
            e3Var.f86171m = false;
        }
    }

    @Override // mf.g
    public /* bridge */ /* synthetic */ u4 i() {
        return null;
    }

    @Override // mf.g
    public void j(boolean z16) {
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f304669a;
        this.f304671c.v(z16, tVar instanceof p5 ? ((p5) tVar).d1() : null);
    }

    @Override // mf.g
    public void k(o3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
    }

    @Override // mf.g
    public void l(ge1.f params) {
        kotlin.jvm.internal.o.g(params, "params");
        c(params);
    }

    public final Editable m() {
        EditText attachedInputWidget = this.f304671c.getAttachedInputWidget();
        kotlin.jvm.internal.o.e(attachedInputWidget, "null cannot be cast to non-null type com.tencent.luggage.xweb_ext.extendplugin.input.DelegateEditText");
        return ((f) attachedInputWidget).getRealText$luggage_xweb_ext_release();
    }

    @Override // mf.g
    public void setText(String str) {
        if (x8.K0(str)) {
            this.f304673e = true;
        }
    }
}
