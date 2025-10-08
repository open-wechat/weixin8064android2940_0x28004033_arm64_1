package mf;

import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.plugin.appbrand.widget.input.u4;
import com.tencent.mm.plugin.appbrand.widget.input.x3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class o0 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final InputConnection f304693a;

    /* renamed from: b, reason: collision with root package name */
    public ge1.f f304694b;

    /* renamed from: c, reason: collision with root package name */
    public final x3 f304695c;

    /* renamed from: d, reason: collision with root package name */
    public final ee1.b f304696d;

    /* renamed from: e, reason: collision with root package name */
    public u4 f304697e;

    public o0(com.tencent.mm.plugin.appbrand.jsapi.t appBrandPage, InputConnection inputConnection, int i16) {
        kotlin.jvm.internal.o.g(appBrandPage, "appBrandPage");
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        this.f304693a = inputConnection;
        x3 x3VarV = x3.v(appBrandPage.getContentView(), appBrandPage instanceof p5 ? ((p5) appBrandPage).d1() : null);
        kotlin.jvm.internal.o.f(x3VarV, "settleKeyboard(...)");
        this.f304695c = x3VarV;
        this.f304696d = new m0(this);
    }

    @Override // mf.g
    public void a(boolean z16) {
    }

    @Override // mf.g
    public void b() {
        this.f304695c.w(this.f304696d);
    }

    @Override // mf.g
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
        ge1.f fVar = this.f304694b;
        if (fVar == null) {
            this.f304694b = (ge1.f) params;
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
        return this.f304695c.getMinimumHeight();
    }

    @Override // mf.g
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        return true;
    }

    @Override // mf.g
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        this.f304695c.setOnDoneListener(new n0(l16));
    }

    @Override // mf.g
    public ge1.f getParams() {
        return this.f304694b;
    }

    @Override // mf.g
    public View getView() {
        return this.f304695c;
    }

    @Override // mf.g
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
    }

    @Override // mf.g
    public void hideKeyboard() {
        this.f304695c.u();
    }

    @Override // mf.g
    public synchronized u4 i() {
        u4 nVar;
        nVar = this.f304697e;
        if (nVar == null) {
            ge1.f fVar = this.f304694b;
            BaseInputConnection baseInputConnection = null;
            String str = fVar != null ? fVar.R : null;
            InputConnection inputConnection = this.f304693a;
            BaseInputConnection baseInputConnection2 = inputConnection instanceof BaseInputConnection ? (BaseInputConnection) inputConnection : null;
            if (baseInputConnection2 == null) {
                m2.e("MicroMsg.WebviewExtendWcPayNumberKeyboard", "getInputConnection, inputConnection: " + inputConnection, null);
            } else {
                baseInputConnection = baseInputConnection2;
            }
            nVar = new com.tencent.mm.plugin.appbrand.widget.input.n(str, baseInputConnection);
            this.f304697e = nVar;
        }
        return nVar;
    }

    @Override // mf.g
    public void j(boolean z16) {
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
