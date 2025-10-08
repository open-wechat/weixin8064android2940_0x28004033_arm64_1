package le;

import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a implements e {
    @Override // le.e
    public void a(boolean z16) {
        m2.j("Luggage.DummyExtendKeyboard", "onKeyboardStateChanged", null);
    }

    @Override // le.e
    public void b() {
        m2.j("Luggage.DummyExtendKeyboard", m51.v.NAME, null);
    }

    @Override // le.e
    public void c(ge1.i params) {
        kotlin.jvm.internal.o.g(params, "params");
        m2.j("Luggage.DummyExtendKeyboard", "updateParams", null);
    }

    @Override // le.e
    public void d(int i16) {
        m2.j("Luggage.DummyExtendKeyboard", "refreshHeight", null);
    }

    @Override // le.e
    public int e() {
        m2.j("Luggage.DummyExtendKeyboard", "getToolbarHeight", null);
        return 0;
    }

    @Override // le.e
    public boolean f(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        m2.j("Luggage.DummyExtendKeyboard", "releaseEditText", null);
        return false;
    }

    @Override // le.e
    public void g(di5.l l16) {
        kotlin.jvm.internal.o.g(l16, "l");
        m2.j("Luggage.DummyExtendKeyboard", "setOnDoneListener", null);
    }

    @Override // le.e
    public View getView() {
        m2.j("Luggage.DummyExtendKeyboard", "getView", null);
        return null;
    }

    @Override // le.e
    public void h(EditText text) {
        kotlin.jvm.internal.o.g(text, "text");
        m2.j("Luggage.DummyExtendKeyboard", "attachEditText", null);
    }

    @Override // le.e
    public void hideKeyboard() {
        m2.j("Luggage.DummyExtendKeyboard", m51.e.NAME, null);
    }

    @Override // le.e
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        m2.j("Luggage.DummyExtendKeyboard", "updateInputConnection", null);
    }

    @Override // le.e
    public void j(boolean z16) {
        m2.j("Luggage.DummyExtendKeyboard", "updateToolbar", null);
    }

    @Override // le.e
    public void k(o3 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j("Luggage.DummyExtendKeyboard", "addOnHeightChangedListener", null);
    }

    @Override // le.e
    public void m(o3 o3Var) {
        m2.j("Luggage.DummyExtendKeyboard", "removeOnHeightChangeListener", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        m2.j("Luggage.DummyExtendKeyboard", "isRealHeightSettled", null);
        return false;
    }

    @Override // le.e
    public void setXMode(int i16) {
        m2.j("Luggage.DummyExtendKeyboard", "setXMode", null);
    }
}
