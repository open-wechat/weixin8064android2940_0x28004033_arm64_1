package com.tencent.mm.ui.widget.cedit.api;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.pluginsdk.ui.chat.h1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import d55.a;
import d55.b;
import d55.d;
import d55.e;
import d55.f;
import d55.g;
import e55.i;
import eo.h;
import k55.j;
import k55.k0;
import k55.q;
import k55.u;
import vs4.c;
import y45.e1;
import y45.i1;

/* loaded from: classes12.dex */
public class MMCustomEditText extends PasterEditTextCompact implements g {
    public static final String J2 = "^[\\u0001-\\u00b7\\u4E00-\\u9FA5\\ue001-\\ue537\\u2005-\\u2027\\u3001-\\u3011\\uff01-\\uffe5\\u2100-\\u2900[\\ud83c\\udc00-\\ud83c\\udfff]|[\\ud83d\\udc00-\\ud83d\\udfff]]+$".substring(1, u1.CTRL_INDEX);
    public InputConnection A2;
    public boolean B2;
    public boolean C2;
    public d D2;
    public int E2;
    public e1 F2;
    public i1 G2;
    public a H2;
    public j I2;

    public MMCustomEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.B2 = false;
        this.C2 = false;
        this.E2 = 0;
        this.I2 = null;
        this.H2 = new d55.j(this);
    }

    private String getFilterText() {
        Editable text = getText();
        return text == null ? "" : text.toString().replaceAll(J2, "*");
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public void M(Context context, AttributeSet attributeSet, int i16, int i17) {
        try {
            super.M(context, attributeSet, i16, i17);
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MMCustomEditText", "init crash:%s", c4.c(th6));
            b.a(0);
            this.C2 = true;
        }
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public boolean Z(String str, Bundle bundle) {
        if (i.a(str, bundle, this.D2)) {
            return true;
        }
        j jVar = this.I2;
        if (jVar != null) {
            return jVar.a(str, bundle);
        }
        return false;
    }

    @Override // d55.g
    public void a(String str, String str2, u uVar, q qVar) {
        setHighlightColor(getContext().getResources().getColor(R.color.a3y));
        setMenuCallback(uVar);
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public void a0(int i16, int i17) {
        super.a0(i16, i17);
    }

    @Override // d55.g
    public void b(boolean z16) {
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.PasterEditTextCompact, com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    public boolean b0(int i16) {
        boolean zB0;
        try {
            zB0 = super.b0(i16);
        } catch (IndexOutOfBoundsException e16) {
            m2.e("MicroMsg.MMCustomEditText", "!!MMEditText IndexOutOfBoundsException %s", e16);
            zB0 = false;
        } catch (NullPointerException e17) {
            m2.e("MicroMsg.MMCustomEditText", "!!MMEditText NullPointerException %s", e17);
            return false;
        }
        if (i16 == 16908322) {
            this.E2 = 0;
            String string = getText().toString();
            try {
                y0(string);
            } catch (IndexOutOfBoundsException e18) {
                m2.e("MicroMsg.MMCustomEditText", "!!MMEditText Exception %d", Integer.valueOf(this.E2));
                if (this.E2 >= 3) {
                    throw e18;
                }
                this.E2++;
                y0(" " + string);
            }
        }
        return zB0;
    }

    @Override // d55.g
    public void c(e eVar) {
        if (eVar == null) {
            return;
        }
        setOnEditorActionListener(new d55.i(this, eVar));
    }

    @Override // d55.g
    public void d(j jVar) {
        this.I2 = jVar;
    }

    @Override // d55.g
    public void destroy() {
    }

    @Override // d55.g
    public boolean e() {
        return this.C2;
    }

    @Override // d55.g
    public void f() {
    }

    @Override // d55.g
    public InputConnection getInputConnection() {
        return this.A2;
    }

    public g getRealEditText() {
        return this;
    }

    @Override // d55.g
    public k0 getSelectHelper() {
        return null;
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
    }

    @Override // d55.g
    public void m(String str) {
        InputFilter[] filters;
        int iD = z05.d.d(getContext(), getText().toString(), getSelectionStart());
        int iD2 = z05.d.d(getContext(), getText().toString(), getSelectionEnd());
        StringBuffer stringBuffer = new StringBuffer(getText());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(stringBuffer.substring(0, iD));
        sb6.append(str);
        sb6.append(stringBuffer.substring(iD2, stringBuffer.length()));
        String string = sb6.toString();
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
            setText(z05.d.a(getContext(), string));
            setSelection(length);
        }
    }

    @Override // d55.g
    public void n() {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0036 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003f A[DONT_GENERATE, FINALLY_INSNS] */
    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(java.lang.CharSequence r2, android.widget.TextView.BufferType r3, boolean r4, int r5) {
        /*
            r1 = this;
            super.n0(r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4
            goto L42
        L4:
            r2 = move-exception
            java.lang.String r3 = r1.getFilterText()
            java.lang.String r4 = "[setText] text:%s, e:%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r3, r2}
            java.lang.String r0 = "MicroMsg.MMCustomEditText"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r4, r5)
            d55.a r4 = r1.H2
            if (r4 == 0) goto L21
            d55.a r4 = r1.H2
            java.lang.String r5 = "setText"
            d55.j r4 = (d55.j) r4
            r4.a(r2, r3, r5)
        L21:
            r3 = 3
            d55.b.a(r3)
            int r3 = com.tencent.mm.sdk.platformtools.z.f182623h
            r4 = 788529167(0x2f00000f, float:1.1641553E-10)
            r5 = 0
            r0 = 1
            if (r3 == r4) goto L36
            r4 = 788529166(0x2f00000e, float:1.1641552E-10)
            if (r3 != r4) goto L34
            goto L36
        L34:
            r3 = r5
            goto L37
        L36:
            r3 = r0
        L37:
            if (r3 != 0) goto L3f
            boolean r3 = vs4.c.a()
            if (r3 == 0) goto L40
        L3f:
            r5 = r0
        L40:
            if (r5 != 0) goto L43
        L42:
            return
        L43:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.api.MMCustomEditText.n0(java.lang.CharSequence, android.widget.TextView$BufferType, boolean, int):void");
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.A2 = inputConnectionOnCreateInputConnection;
        if (inputConnectionOnCreateInputConnection != null && this.B2) {
            editorInfo.imeOptions &= -1073741825;
            editorInfo.inputType &= -131073;
        }
        if (editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putInt("SUPPORT_SOGOU_EXPRESSION", 1);
        }
        return this.A2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0036 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003f A[DONT_GENERATE, FINALLY_INSNS] */
    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r5) {
        /*
            r4 = this;
            super.onDraw(r5)     // Catch: java.lang.Throwable -> L4
            goto L42
        L4:
            r5 = move-exception
            java.lang.String r0 = r4.getFilterText()
            java.lang.String r1 = "[onDraw] text:%s, e:%s"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r5}
            java.lang.String r3 = "MicroMsg.MMCustomEditText"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r2)
            d55.a r1 = r4.H2
            if (r1 == 0) goto L21
            d55.a r1 = r4.H2
            java.lang.String r2 = "onDraw"
            d55.j r1 = (d55.j) r1
            r1.a(r5, r0, r2)
        L21:
            r0 = 2
            d55.b.a(r0)
            int r0 = com.tencent.mm.sdk.platformtools.z.f182623h
            r1 = 788529167(0x2f00000f, float:1.1641553E-10)
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L36
            r1 = 788529166(0x2f00000e, float:1.1641552E-10)
            if (r0 != r1) goto L34
            goto L36
        L34:
            r0 = r2
            goto L37
        L36:
            r0 = r3
        L37:
            if (r0 != 0) goto L3f
            boolean r0 = vs4.c.a()
            if (r0 == 0) goto L40
        L3f:
            r2 = r3
        L40:
            if (r2 != 0) goto L43
        L42:
            return
        L43:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.api.MMCustomEditText.onDraw(android.graphics.Canvas):void");
    }

    @Override // com.tencent.mm.ui.widget.cedit.api.PasterEditTextCompact, com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    public boolean onKeyPreIme(int i16, KeyEvent keyEvent) {
        if (this.F2 != null && i16 == 4) {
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
                    this.F2.a();
                    InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                    }
                    return true;
                }
            }
        }
        i1 i1Var = this.G2;
        if (i1Var == null || !((h1) i1Var).a(i16, keyEvent)) {
            return super.onKeyPreIme(i16, keyEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0035 A[DONT_GENERATE, FINALLY_INSNS] */
    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            super.onMeasure(r4, r5)     // Catch: java.lang.Throwable -> L4
            goto L42
        L4:
            r4 = move-exception
            java.lang.String r5 = r3.getFilterText()
            java.lang.String r0 = "[onMeasure] text:%s, e:%s"
            java.lang.Object[] r1 = new java.lang.Object[]{r5, r4}
            java.lang.String r2 = "MicroMsg.MMCustomEditText"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            d55.a r0 = r3.H2
            if (r0 == 0) goto L21
            d55.a r0 = r3.H2
            java.lang.String r1 = "onMeasure"
            d55.j r0 = (d55.j) r0
            r0.a(r4, r5, r1)
        L21:
            r5 = 1
            d55.b.a(r5)
            int r0 = com.tencent.mm.sdk.platformtools.z.f182623h
            r1 = 788529167(0x2f00000f, float:1.1641553E-10)
            r2 = 0
            if (r0 == r1) goto L35
            r1 = 788529166(0x2f00000e, float:1.1641552E-10)
            if (r0 != r1) goto L33
            goto L35
        L33:
            r0 = r2
            goto L36
        L35:
            r0 = r5
        L36:
            if (r0 != 0) goto L40
            boolean r0 = vs4.c.a()
            if (r0 == 0) goto L3f
            goto L40
        L3f:
            r5 = r2
        L40:
            if (r5 != 0) goto L43
        L42:
            return
        L43:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.api.MMCustomEditText.onMeasure(int, int):void");
    }

    @Override // d55.g
    public void onPause() {
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        try {
            super.onPreDraw();
            return true;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.MMCustomEditText", "onPreDraw err:%s", c4.c(th6));
            b.a(8);
            return false;
        }
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomTextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th6) {
            String filterText = getFilterText();
            m2.e("MicroMsg.MMCustomEditText", "[onTouchEvent] text:%s, e:%s", filterText, th6);
            if (this.H2 != null) {
                ((d55.j) this.H2).a(th6, filterText, "onTouchEvent");
            }
            b.a(4);
            int i16 = z.f182623h;
            boolean z16 = true;
            if (!(i16 == 788529167 || i16 == 788529166) && !c.a()) {
                z16 = false;
            }
            if (z16) {
                throw th6;
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean requestFocus(int i16, Rect rect) {
        try {
            return super.requestFocus(i16, rect);
        } catch (IllegalStateException e16) {
            m2.e("MicroMsg.MMCustomEditText", "[requestFocus] error:%s", e16);
            return false;
        }
    }

    @Override // d55.g
    public void setBackListener(e1 e1Var) {
        this.F2 = e1Var;
    }

    public void setEditCrashListener(a aVar) {
        this.H2 = aVar;
    }

    @Override // d55.g
    public void setEnableSendBtn(boolean z16) {
        this.B2 = z16;
    }

    @Override // d55.g
    public void setImeSendImageCallback(d dVar) {
        this.D2 = dVar;
    }

    @Override // d55.g
    public void setKeyCodeEnterListener(i1 i1Var) {
        this.G2 = i1Var;
    }

    public void setPasterLen(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.cedit.edit.CustomEditText, d55.g
    public void setSelection(int i16) {
        try {
            super.setSelection(i16);
        } catch (IndexOutOfBoundsException e16) {
            m2.n("MicroMsg.MMCustomEditText", e16, "IndexOutOfBoundsExceptionindex = " + i16, new Object[0]);
        }
    }

    @Override // d55.g
    public void setSelectionChangedListener(f fVar) {
    }

    @Override // d55.g
    public View view() {
        return this;
    }

    public void y0(String str) {
        int selectionStart = getSelectionStart();
        setText(z05.d.b(str, false));
        int length = getText().length() - str.length();
        if (length <= 0) {
            setSelection(selectionStart);
            return;
        }
        int i16 = selectionStart + length;
        if (i16 <= getText().length()) {
            setSelection(i16);
        }
    }

    public MMCustomEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B2 = false;
        this.C2 = false;
        this.E2 = 0;
        this.I2 = null;
    }
}
