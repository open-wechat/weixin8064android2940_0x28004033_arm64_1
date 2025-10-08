package f03;

import android.view.View;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a implements c {
    @Override // f03.c
    public void a(boolean z16) {
        m2.j("Luggage.DummyExtendKeyboard", "onKeyboardStateChanged", null);
    }

    @Override // f03.c
    public void b() {
        m2.j("Luggage.DummyExtendKeyboard", m51.v.NAME, null);
    }

    @Override // f03.c
    public View getView() {
        m2.j("Luggage.DummyExtendKeyboard", "getView", null);
        return null;
    }

    @Override // f03.c
    public void hideKeyboard() {
        m2.j("Luggage.DummyExtendKeyboard", m51.e.NAME, null);
    }

    @Override // f03.c
    public void i(InputConnection inputConnection) {
        kotlin.jvm.internal.o.g(inputConnection, "inputConnection");
        m2.j("Luggage.DummyExtendKeyboard", "updateInputConnection", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        m2.j("Luggage.DummyExtendKeyboard", "isRealHeightSettled", null);
        return false;
    }

    @Override // f03.c
    public void setXMode(int i16) {
        m2.j("Luggage.DummyExtendKeyboard", "setXMode", null);
    }
}
