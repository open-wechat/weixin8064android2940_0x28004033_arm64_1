package com.tencent.mm.plugin.appbrand.widget.input;

import android.content.Context;
import android.text.Editable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.tenpay.miniapp.MiniAppSecureEditText;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class a3 extends a2 {

    /* renamed from: v, reason: collision with root package name */
    public y2 f86019v;

    /* renamed from: w, reason: collision with root package name */
    public final MiniAppSecureEditText f86020w;

    /* renamed from: x, reason: collision with root package name */
    public String f86021x;

    /* renamed from: y, reason: collision with root package name */
    public String f86022y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        MiniAppSecureEditText miniAppSecureEditText = new MiniAppSecureEditText(context);
        this.f86020w = miniAppSecureEditText;
        setImeOptions(1);
        new h6(this);
        miniAppSecureEditText.setText(getText());
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart >= 0 && selectionEnd >= 0 && selectionStart <= selectionEnd) {
            try {
                miniAppSecureEditText.setSelection(selectionStart, selectionEnd);
            } catch (Exception unused) {
            }
        }
        miniAppSecureEditText.setOnPasswdInputListener(new w2(this));
        miniAppSecureEditText.addTextChangedListener(new x2(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void b(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        getMyTag$luggage_wxa_app_input_ext_release();
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        int keyCode = event.getKeyCode();
        boolean z16 = true;
        if (!(7 <= keyCode && keyCode < 17)) {
            int keyCode2 = event.getKeyCode();
            if (!(29 <= keyCode2 && keyCode2 < 55)) {
                z16 = false;
            }
        }
        KeyEvent keyEvent = z16 ? new KeyEvent(event.getAction(), 155) : event;
        getMyTag$luggage_wxa_app_input_ext_release();
        event.toString();
        keyEvent.toString();
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        this.f86020w.dispatchKeyEvent(event);
        getMyTag$luggage_wxa_app_input_ext_release();
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public boolean f() {
        getMyTag$luggage_wxa_app_input_ext_release();
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void g(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        getMyTag$luggage_wxa_app_input_ext_release();
    }

    public final y2 getListener() {
        return this.f86019v;
    }

    public final String getMyTag$luggage_wxa_app_input_ext_release() {
        return "MicroMsg.AppBrand.AppBrandSecureInputWidget#" + getInputId();
    }

    public final String getRealText$luggage_wxa_app_input_ext_release() {
        Editable text = this.f86020w.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    public final MiniAppSecureEditText getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release() {
        return this.f86020w;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void i(CharSequence charSequence) {
        com.tencent.mm.sdk.platformtools.m2.e(getMyTag$luggage_wxa_app_input_ext_release(), "appendText, text: " + ((Object) charSequence), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void m() {
        getMyTag$luggage_wxa_app_input_ext_release();
        dispatchKeyEvent(new KeyEvent(0, 67));
        dispatchKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void o() {
        e3 inputPanel;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.b(this) || (inputPanel = getInputPanel()) == null) {
            return;
        }
        inputPanel.setInputWidget(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onCreateContextMenu(ContextMenu contextMenu) {
        if (contextMenu != null) {
            contextMenu.clearHeader();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        getMyTag$luggage_wxa_app_input_ext_release();
        return null;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(getMyTag$luggage_wxa_app_input_ext_release(), "onSelectionChanged, selStart: " + i16 + ", selEnd: " + i17, null);
        Editable text = getText();
        int length = text != null ? text.length() : 0;
        com.tencent.mm.sdk.platformtools.m2.j(getMyTag$luggage_wxa_app_input_ext_release(), "onSelectionChangedDisable, sel: " + length, null);
        if (i16 != length || i17 != length) {
            setSelection(length, length);
        } else {
            super.onSelectionChanged(i16, i17);
            post(new z2(this, i16, i17));
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void setInputId(int i16) {
        getMyTag$luggage_wxa_app_input_ext_release();
        super.setInputId(i16);
    }

    public final void setLength$luggage_wxa_app_input_ext_release(int i16) {
        getMyTag$luggage_wxa_app_input_ext_release();
        this.f86020w.setInputLength(i16, i16);
    }

    public final void setListener(y2 y2Var) {
        this.f86019v = y2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String string;
        if (charSequence != null) {
            StringBuilder sb6 = new StringBuilder();
            int length = charSequence.length();
            for (int i16 = 0; i16 < length; i16++) {
                char cCharAt = charSequence.charAt(i16);
                if (Character.isLetterOrDigit(cCharAt)) {
                    cCharAt = '*';
                }
                getMyTag$luggage_wxa_app_input_ext_release();
                sb6.append(cCharAt);
            }
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = (String) charSequence;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandSecureInputWidget", "setText, text: " + ((Object) charSequence) + ", shownText: " + string + ", type: " + bufferType, null);
        super.setText(string, bufferType);
        try {
            this.f86020w.setText(charSequence, bufferType);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void v(char c16) {
        if (Character.isLetterOrDigit(c16)) {
            c16 = '*';
        }
        getMyTag$luggage_wxa_app_input_ext_release();
        this.f86149u = c16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public e3 getInputPanel() {
        e3 e3VarA = e3.f86164n.a(this);
        getMyTag$luggage_wxa_app_input_ext_release();
        Objects.toString(e3VarA);
        return e3VarA;
    }
}
