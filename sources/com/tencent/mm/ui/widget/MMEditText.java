package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.accessibility.feature.IAccessibilityService;
import com.tencent.mm.pluginsdk.ui.chat.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import d55.c;
import d55.d;
import d55.e;
import d55.f;
import d55.g;
import e55.i;
import eo.h;
import java.util.ArrayList;
import java.util.Arrays;
import k55.j;
import k55.k0;
import k55.p;
import k55.q;
import k55.s;
import k55.u;
import y45.b1;
import y45.c1;
import y45.d1;
import y45.e1;
import y45.g1;
import y45.i1;

/* loaded from: classes12.dex */
public class MMEditText extends PasterEditText implements g, InputFilter {
    public static final /* synthetic */ int F = 0;
    public e1 A;
    public g1 B;
    public i1 C;
    public k0 D;
    public j E;

    /* renamed from: s */
    public InputConnection f197921s;

    /* renamed from: t */
    public boolean f197922t;

    /* renamed from: u */
    public d f197923u;

    /* renamed from: v */
    public f f197924v;

    /* renamed from: w */
    public c f197925w;

    /* renamed from: x */
    public boolean f197926x;

    /* renamed from: y */
    public int f197927y;

    /* renamed from: z */
    public boolean f197928z;

    public MMEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197922t = false;
        this.f197926x = true;
        this.f197927y = 0;
        this.f197928z = false;
        this.E = null;
        addTextChangedListener(new c1(this));
    }

    @Override // d55.g
    public void a(String str, String str2, u uVar, q qVar) {
        s sVar = new s(this);
        sVar.f286513g = str;
        sVar.f286512f = str2;
        if (qVar != null) {
            qVar.a(sVar);
        }
        k0 k0Var = new k0(sVar);
        this.D = k0Var;
        k0Var.f286483s = uVar;
    }

    @Override // d55.g
    public void b(boolean z16) {
    }

    @Override // d55.g
    public void c(e eVar) {
        if (eVar == null) {
            return;
        }
        setOnEditorActionListener(new d1(this, eVar));
    }

    @Override // d55.g
    public void d(j jVar) {
        this.E = jVar;
    }

    @Override // d55.g
    public void destroy() {
        k0 k0Var = this.D;
        if (k0Var != null) {
            k0Var.b();
        }
    }

    @Override // d55.g
    public boolean e() {
        return false;
    }

    @Override // d55.g
    public void f() {
        k0 k0Var = this.D;
        if (k0Var != null) {
            k0Var.a();
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (this.f197926x && (charSequence instanceof String)) {
            return ((String) charSequence).replaceAll(APLogFileUtil.SEPARATOR_LINE, "\n").replaceAll("\r", "\n");
        }
        return null;
    }

    @Override // d55.g
    public InputConnection getInputConnection() {
        return this.f197921s;
    }

    public g getRealEditText() {
        return this;
    }

    @Override // d55.g
    public k0 getSelectHelper() {
        return this.D;
    }

    @Override // d55.g
    public iw4.g getSizeAnimController() {
        int i16 = iw4.g.f274842a;
        return iw4.e.f274841a;
    }

    @Override // d55.g
    public View k() {
        return this;
    }

    @Override // d55.g
    public void l(boolean z16) {
        k0 k0Var = this.D;
        if (k0Var != null) {
            if (z16) {
                k0Var.a();
                k0Var.R = false;
            } else {
                k0Var.R = true;
                k0Var.a();
            }
        }
    }

    public void m(String str) {
        InputFilter[] filters;
        int iD = z05.d.d(getContext(), getText().toString(), getSelectionStart());
        int iD2 = z05.d.d(getContext(), getText().toString(), getSelectionEnd());
        StringBuffer stringBuffer = new StringBuffer(getText());
        String str2 = stringBuffer.substring(0, iD) + str + stringBuffer.substring(iD2, stringBuffer.length());
        int max = -1;
        if (h.c(21) && (filters = getFilters()) != null) {
            for (InputFilter inputFilter : filters) {
                if (inputFilter instanceof InputFilter.LengthFilter) {
                    max = ((InputFilter.LengthFilter) inputFilter).getMax();
                }
            }
        }
        int length = iD + str.length();
        if (max <= 0 || length <= max) {
            setText(z05.d.b(str2, false));
            setSelection(length);
        }
    }

    @Override // d55.g
    public void n() {
        k0 k0Var = this.D;
        if (k0Var != null) {
            k0Var.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null) {
            this.f197921s = new p(inputConnectionOnCreateInputConnection);
        } else {
            this.f197921s = inputConnectionOnCreateInputConnection;
        }
        if (this.f197921s != null && this.f197922t) {
            editorInfo.imeOptions &= -1073741825;
            editorInfo.inputType &= -131073;
        }
        if (editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putInt("SUPPORT_SOGOU_EXPRESSION", 1);
        }
        InputConnection inputConnection = this.f197921s;
        return inputConnection != null ? new b1(this, this.f197921s, true) : inputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i16, KeyEvent keyEvent) {
        if (this.A != null && i16 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    this.A.a();
                    InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                    }
                    return true;
                }
            }
        }
        i1 i1Var = this.C;
        if (i1Var == null || !((h1) i1Var).a(i16, keyEvent)) {
            return super.onKeyPreIme(i16, keyEvent);
        }
        return true;
    }

    @Override // d55.g
    public void onPause() {
        k0 k0Var = this.D;
        if (k0Var != null) {
            k0Var.a();
        }
    }

    @Override // com.tencent.mm.ui.widget.edittext.PasterEditText, android.widget.TextView
    public boolean onPrivateIMECommand(String str, Bundle bundle) {
        if (i.a(str, bundle, this.f197923u)) {
            return true;
        }
        j jVar = this.E;
        return jVar != null ? jVar.a(str, bundle) : super.onPrivateIMECommand(str, bundle);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        super.onSelectionChanged(i16, i17);
        if (this.f197924v == null || this.f197928z) {
            return;
        }
        Layout layout = getLayout();
        if (layout != null && layout.getLineCount() >= 0) {
            int lineForOffset = layout.getLineForOffset(i16);
            layout.getLineTop(lineForOffset);
            layout.getLineBottom(lineForOffset);
        }
        this.f197924v.a(i16, i17, layout);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        c cVar = this.f197925w;
        if (cVar != null) {
            cVar.onSizeChanged(i16, i17, i18, i19);
        }
    }

    @Override // com.tencent.mm.ui.widget.edittext.PasterEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        boolean zOnTextContextMenuItem;
        try {
            zOnTextContextMenuItem = super.onTextContextMenuItem(i16);
        } catch (IndexOutOfBoundsException e16) {
            m2.e("MicroMsg.MMEditText", "!!MMEditText IndexOutOfBoundsException %s", e16);
            zOnTextContextMenuItem = false;
        } catch (NullPointerException e17) {
            m2.e("MicroMsg.MMEditText", "!!MMEditText NullPointerException %s", e17);
            return false;
        }
        if (i16 == 16908322) {
            this.f197927y = 0;
            String string = getText().toString();
            try {
                q(string);
            } catch (IndexOutOfBoundsException e18) {
                m2.e("MicroMsg.MMEditText", "!!MMEditText Exception %d", Integer.valueOf(this.f197927y));
                if (this.f197927y >= 3) {
                    throw e18;
                }
                this.f197927y++;
                q(" " + string);
            }
        }
        return zOnTextContextMenuItem;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void q(String str) {
        this.f197928z = true;
        int selectionStart = getSelectionStart();
        setText(z05.d.b(str, false));
        int length = getText().length() - str.length();
        if (length > 0) {
            int i16 = selectionStart + length;
            if (i16 <= getText().length()) {
                setSelection(i16);
            }
        } else {
            setSelection(selectionStart);
        }
        this.f197928z = false;
    }

    public void r() {
        if (getInputConnection() != null) {
            getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
            getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
        } else {
            dispatchKeyEvent(new KeyEvent(0, 67));
            dispatchKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // android.view.View
    public boolean requestFocus(int i16, Rect rect) {
        try {
            return super.requestFocus(i16, rect);
        } catch (IllegalStateException e16) {
            m2.e("MicroMsg.MMEditText", "[requestFocus] error:%s", e16);
            return false;
        }
    }

    public void setAutoCompactLineBreak(boolean z16) {
        this.f197926x = z16;
    }

    @Override // d55.g
    public void setBackListener(e1 e1Var) {
        this.A = e1Var;
    }

    @Override // d55.g
    public void setEnableSendBtn(boolean z16) {
        this.f197922t = z16;
    }

    @Override // android.widget.TextView, d55.g
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter[] inputFilterArr2;
        try {
            boolean z16 = false;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this) {
                    z16 = true;
                }
            }
            if (z16) {
                inputFilterArr2 = inputFilterArr;
            } else {
                ArrayList arrayList = new ArrayList(Arrays.asList(inputFilterArr));
                arrayList.add(this);
                inputFilterArr2 = (InputFilter[]) arrayList.toArray(new InputFilter[0]);
            }
            super.setFilters(inputFilterArr2);
        } catch (Throwable th6) {
            kk.d("MicroMsg.MMEditText", th6, "set Filters err", new Object[0]);
            super.setFilters(inputFilterArr);
        }
    }

    @Override // d55.g
    public void setImeSendImageCallback(d dVar) {
        this.f197923u = dVar;
    }

    public void setInputListener(g1 g1Var) {
        this.B = g1Var;
    }

    @Override // d55.g
    public void setKeyCodeEnterListener(i1 i1Var) {
        this.C = i1Var;
    }

    @Override // android.view.View, d55.g
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (this.D == null || onClickListener == null || onClickListener.getClass().getName().contains("SelectableEditTextHelper")) {
            super.setOnClickListener(onClickListener);
        } else {
            this.D.f286482r = onClickListener;
        }
    }

    @Override // android.view.View, d55.g
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        if (this.D == null || onFocusChangeListener == null || onFocusChangeListener.getClass().getName().contains("SelectableEditTextHelper")) {
            super.setOnFocusChangeListener(onFocusChangeListener);
        } else {
            this.D.f286481q = onFocusChangeListener;
        }
    }

    @Override // android.view.View, d55.g
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (this.D == null || onLongClickListener == null || onLongClickListener.getClass().getName().contains("SelectableEditTextHelper")) {
            super.setOnLongClickListener(onLongClickListener);
        } else {
            this.D.f286479o = onLongClickListener;
        }
    }

    @Override // android.view.View, d55.g
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        if (this.D == null || onTouchListener == null || onTouchListener.getClass().getName().contains("SelectableEditTextHelper")) {
            super.setOnTouchListener(onTouchListener);
        } else {
            this.D.f286480p = onTouchListener;
        }
    }

    public void setPasterLen(int i16) {
    }

    @Override // android.widget.EditText, d55.g
    public void setSelection(int i16) {
        try {
            super.setSelection(i16);
        } catch (IndexOutOfBoundsException e16) {
            m2.n("MicroMsg.MMEditText", e16, "IndexOutOfBoundsExceptionindex = " + i16, new Object[0]);
        }
    }

    @Override // d55.g
    public void setSelectionChangedListener(f fVar) {
        this.f197924v = fVar;
    }

    public void setSizeChangeListener(c cVar) {
        this.f197925w = cVar;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int i16 = wt4.e.f417236h1;
        wt4.e eVar = (wt4.e) n0.c(wt4.e.class);
        if (!(eVar != null ? eVar.isEvilTraceNow() : false)) {
            super.setText(charSequence, bufferType);
        } else {
            m2.e("MicroMsg.MMEditText", "skip! evil setText", null);
            ((IAccessibilityService) n0.c(IAccessibilityService.class)).onInjectionIntercept();
        }
    }

    @Override // d55.g
    public View view() {
        return this;
    }

    @Override // android.widget.EditText
    public void setSelection(int i16, int i17) {
        super.setSelection(i16, i17);
    }

    public MMEditText(Context context) {
        super(context);
        this.f197922t = false;
        this.f197926x = true;
        this.f197927y = 0;
        this.f197928z = false;
        this.E = null;
        addTextChangedListener(new c1(this));
    }

    public MMEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197922t = false;
        this.f197926x = true;
        this.f197927y = 0;
        this.f197928z = false;
        this.E = null;
        addTextChangedListener(new c1(this));
    }
}
