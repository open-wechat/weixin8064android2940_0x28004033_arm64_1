package mf;

import android.content.Context;
import android.text.Editable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.d4;
import com.tencent.mm.plugin.appbrand.widget.input.e3;
import com.tencent.mm.plugin.appbrand.widget.input.h6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.miniapp.MiniAppSecureEditText;
import g4.a1;
import g4.o1;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class f extends d4 {
    public ge1.f A;

    /* renamed from: v, reason: collision with root package name */
    public final InputConnection f304656v;

    /* renamed from: w, reason: collision with root package name */
    public final MiniAppSecureEditText f304657w;

    /* renamed from: x, reason: collision with root package name */
    public c f304658x;

    /* renamed from: y, reason: collision with root package name */
    public String f304659y;

    /* renamed from: z, reason: collision with root package name */
    public String f304660z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, InputConnection sameLayerInputConnection) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sameLayerInputConnection, "sameLayerInputConnection");
        this.f304656v = sameLayerInputConnection;
        MiniAppSecureEditText miniAppSecureEditText = new MiniAppSecureEditText(context);
        this.f304657w = miniAppSecureEditText;
        setImeOptions(1);
        new h6(this);
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart >= 0 && selectionEnd >= 0 && selectionStart <= selectionEnd) {
            try {
                miniAppSecureEditText.setSelection(selectionStart, selectionEnd);
            } catch (Exception unused) {
            }
        }
        miniAppSecureEditText.setOnPasswdInputListener(new a(this));
        miniAppSecureEditText.addTextChangedListener(new b());
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void b(p5 p5Var) {
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        KeyEvent keyEvent = w(event) ? new KeyEvent(event.getAction(), 155) : event;
        event.toString();
        keyEvent.toString();
        if (w(event) && event.getAction() == 0) {
            Editable text = getText();
            if ((text != null ? text.length() : 0) >= getMaxEms()) {
                m2.j("MicroMsg.DelegateEditText", "over max ems, return", null);
                return false;
            }
        }
        super.dispatchKeyEvent(keyEvent);
        MiniAppSecureEditText miniAppSecureEditText = this.f304657w;
        miniAppSecureEditText.requestFocus();
        boolean zDispatchKeyEvent = miniAppSecureEditText.dispatchKeyEvent(event);
        miniAppSecureEditText.clearFocus();
        InputConnection inputConnection = this.f304656v;
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(keyEvent);
        }
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.s4
    public boolean e() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public boolean f() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void g(p5 p5Var) {
    }

    public final c getListener() {
        return this.f304658x;
    }

    public final Editable getRealText$luggage_xweb_ext_release() {
        return this.f304657w.getText();
    }

    public final MiniAppSecureEditText getSecureInputWidgetLogic$luggage_xweb_ext_release() {
        return this.f304657w;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void i(CharSequence charSequence) {
        m2.e("MicroMsg.DelegateEditText", "appendText, text: " + ((Object) charSequence), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void m() {
        dispatchKeyEvent(new KeyEvent(0, 67));
        dispatchKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void o() {
        e3 inputPanel;
        WeakHashMap weakHashMap = o1.f235921a;
        if (!a1.b(this) || (inputPanel = getInputPanel()) == null) {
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

    @Override // android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        m2.j("MicroMsg.DelegateEditText", "onSelectionChanged, selStart: " + i16 + ", selEnd: " + i17, null);
        Editable text = getText();
        int length = text != null ? text.length() : 0;
        m2.j("MicroMsg.DelegateEditText", "onSelectionChangedDisable, sel: " + length, null);
        if (i16 != length || i17 != length) {
            setSelection(length, length);
        } else {
            super.onSelectionChanged(i16, i17);
            post(new d(this, i16, i17));
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public void setInputId(int i16) {
        super.setInputId(i16);
    }

    public final void setListener(c cVar) {
        this.f304658x = cVar;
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
                sb6.append(cCharAt);
            }
            string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = (String) charSequence;
        }
        m2.j("MicroMsg.DelegateEditText", "setText, text: " + ((Object) charSequence) + ", shownText: " + string + ", type: " + bufferType, null);
        super.setText(string, bufferType);
        try {
            this.f304657w.setText(charSequence, bufferType);
        } catch (NullPointerException unused) {
        }
        InputConnection inputConnection = this.f304656v;
        if (inputConnection != null) {
            inputConnection.deleteSurroundingText(Integer.MAX_VALUE, Integer.MAX_VALUE);
            inputConnection.commitText(string, 1);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4
    public void v(char c16) {
        if (Character.isLetterOrDigit(c16)) {
            c16 = '*';
        }
        this.f86149u = c16;
    }

    public final boolean w(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (7 <= keyCode && keyCode < 17) {
            return true;
        }
        int keyCode2 = keyEvent.getKeyCode();
        return 29 <= keyCode2 && keyCode2 < 55;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.d4, com.tencent.mm.plugin.appbrand.widget.input.s4
    public e3 getInputPanel() {
        e3 e3VarA = e3.f86164n.a(this);
        Objects.toString(e3VarA);
        return e3VarA;
    }
}
