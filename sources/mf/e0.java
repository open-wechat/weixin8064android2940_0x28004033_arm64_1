package mf;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.n2;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.u4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class e0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final InputConnection f304650a;

    /* renamed from: b, reason: collision with root package name */
    public final int f304651b;

    /* renamed from: c, reason: collision with root package name */
    public ge1.f f304652c;

    /* renamed from: d, reason: collision with root package name */
    public final n2 f304653d;

    /* renamed from: e, reason: collision with root package name */
    public final ee1.b f304654e;

    /* renamed from: f, reason: collision with root package name */
    public u4 f304655f;

    public e0(com.tencent.mm.plugin.appbrand.jsapi.t appBrandPage, InputConnection inputConnection, int i16) {
        kotlin.jvm.internal.o.g(appBrandPage, "appBrandPage");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f304650a = inputConnection;
        this.f304651b = i16;
        n2 n2VarV = n2.v(appBrandPage.getContentView(), appBrandPage instanceof p5 ? ((p5) appBrandPage).d1() : null);
        kotlin.jvm.internal.o.f(n2VarV, "settleKeyboard(...)");
        this.f304653d = n2VarV;
        this.f304654e = new c0(this);
    }

    @Override // mf.g
    public void a(boolean z16) {
    }

    @Override // mf.g
    public void b() {
        n2 n2Var = this.f304653d;
        n2Var.setXMode(this.f304651b);
        ee1.b bVar = this.f304654e;
        if (bVar == null) {
            return;
        }
        n2Var.setInputEventReceiver(bVar);
        n2Var.setVisibility(0);
    }

    @Override // mf.g
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
        ge1.f fVar = this.f304652c;
        if (fVar == null) {
            this.f304652c = (ge1.f) params;
            return;
        }
        kotlin.jvm.internal.o.d(fVar);
        fVar.a(params);
        g6.f86211a.a(fVar, params);
        k4.a(fVar, params);
    }

    @Override // mf.g
    public void d(int i16) {
    }

    @Override // mf.g
    public int e() {
        return this.f304653d.getMinimumHeight();
    }

    @Override // mf.g
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return true;
    }

    @Override // mf.g
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f304653d.setOnDoneListener(new d0(l16));
    }

    @Override // mf.g
    public ge1.f getParams() {
        return this.f304652c;
    }

    @Override // mf.g
    public View getView() {
        return this.f304653d;
    }

    @Override // mf.g
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // mf.g
    public void hideKeyboard() {
        n2 n2Var = this.f304653d;
        n2Var.setVisibility(8);
        EditText editText = n2Var.f86294h;
        if (editText != null) {
            editText.clearFocus();
            n2Var.f86294h = null;
            n2Var.f86292f = null;
            n2Var.f86291e = false;
        }
    }

    @Override // mf.g
    public synchronized u4 i() {
        u4 nVar;
        nVar = this.f304655f;
        if (nVar == null) {
            ge1.f fVar = this.f304652c;
            BaseInputConnection baseInputConnection = null;
            String str = fVar != null ? fVar.R : null;
            InputConnection inputConnection = this.f304650a;
            BaseInputConnection baseInputConnection2 = inputConnection instanceof BaseInputConnection ? (BaseInputConnection) inputConnection : null;
            if (baseInputConnection2 == null) {
                m2.e("MicroMsg.WebviewExtendNumberKeyboard", "getInputConnection, inputConnection: " + inputConnection, null);
            } else {
                baseInputConnection = baseInputConnection2;
            }
            nVar = new com.tencent.mm.plugin.appbrand.widget.input.n(str, baseInputConnection);
            this.f304655f = nVar;
        }
        return nVar;
    }

    @Override // mf.g
    public void j(boolean z16) {
        n2 n2Var = this.f304653d;
        n2Var.setComponentView(z16);
        n2Var.w();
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

    @Override // mf.g
    public void setText(String str) {
    }
}
