package mf;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.t3;
import com.tencent.mm.plugin.appbrand.widget.input.u4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class l0 implements g {

    /* renamed from: a */
    public final InputConnection f304683a;

    /* renamed from: b */
    public ge1.f f304684b;

    /* renamed from: c */
    public final t3 f304685c;

    /* renamed from: d */
    public u4 f304686d;

    public l0(com.tencent.mm.plugin.appbrand.jsapi.t appBrandPage, InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(appBrandPage, "appBrandPage");
        this.f304683a = inputConnection;
        t3 t3VarG = t3.G(appBrandPage.getContentView(), null, appBrandPage instanceof p5 ? ((p5) appBrandPage).d1() : null);
        kotlin.jvm.internal.o.f(t3VarG, "settleKeyboard(...)");
        this.f304685c = t3VarG;
    }

    @Override // mf.g
    public void a(boolean z16) {
        this.f304685c.a(z16);
    }

    @Override // mf.g
    public void b() {
    }

    @Override // mf.g
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
        ge1.f fVar = this.f304684b;
        if (fVar == null) {
            this.f304684b = (ge1.f) params;
            return;
        }
        kotlin.jvm.internal.o.d(fVar);
        fVar.a(params);
        g6.f86211a.a(fVar, params);
        k4.a(fVar, params);
    }

    @Override // mf.g
    public void d(int i16) {
        this.f304685c.d(i16);
    }

    @Override // mf.g
    public int e() {
        return this.f304685c.getMinimumHeight();
    }

    @Override // mf.g
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return this.f304685c.f(text);
    }

    @Override // mf.g
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f304685c.setOnDoneListener(new k0(l16));
    }

    @Override // mf.g
    public ge1.f getParams() {
        return this.f304684b;
    }

    @Override // mf.g
    public View getView() {
        return this.f304685c;
    }

    @Override // mf.g
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        this.f304685c.f86419w = text;
    }

    @Override // mf.g
    public void hideKeyboard() {
    }

    @Override // mf.g
    public synchronized u4 i() {
        u4 nVar;
        nVar = this.f304686d;
        if (nVar == null) {
            ge1.f fVar = this.f304684b;
            BaseInputConnection baseInputConnection = null;
            String str = fVar != null ? fVar.R : null;
            InputConnection inputConnection = this.f304683a;
            BaseInputConnection baseInputConnection2 = inputConnection instanceof BaseInputConnection ? (BaseInputConnection) inputConnection : null;
            if (baseInputConnection2 == null) {
                m2.e("MicroMsg.WebviewExtendSoftKeyboard", "getInputConnection, inputConnection: " + inputConnection, null);
            } else {
                baseInputConnection = baseInputConnection2;
            }
            nVar = new com.tencent.mm.plugin.appbrand.widget.input.n(str, baseInputConnection);
            this.f304686d = nVar;
        }
        return nVar;
    }

    @Override // mf.g
    public void j(boolean z16) {
        t3 t3Var = this.f304685c;
        t3Var.setComponentView(z16);
        t3Var.M();
    }

    @Override // mf.g
    public void k(o3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f304685c.k(listener);
    }

    @Override // mf.g
    public void l(ge1.f params) {
        kotlin.jvm.internal.o.g(params, "params");
        c(params);
    }

    @Override // mf.g
    public void setText(String str) {
    }
}
