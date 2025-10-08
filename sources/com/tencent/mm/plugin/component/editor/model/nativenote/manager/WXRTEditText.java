package com.tencent.mm.plugin.component.editor.model.nativenote.manager;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ParagraphStyle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.feature.emoji.api.c7;
import com.tencent.mm.feature.emoji.ua;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.adapter.EditorLinearLayoutManager;
import com.tencent.mm.plugin.component.editor.p1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import java.util.ArrayList;
import java.util.Iterator;
import tp1.a;
import vp1.d;
import vp1.p;
import vp1.s;
import vp1.t;
import vp1.w;
import vp1.x;
import vp1.z;
import wp1.c;
import xp1.b;
import xp1.f;
import xp1.h;
import xp1.j;
import xp1.k;
import xp1.l;
import xp1.r;
import xp1.u;
import xp1.v;
import yp1.q;

/* loaded from: classes13.dex */
public class WXRTEditText extends PasterEditText implements SpanWatcher {
    public String A;
    public Spannable B;
    public int C;
    public WXRTEditText D;
    public boolean E;
    public h3 F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f91175J;
    public x K;
    public boolean L;
    public int M;
    public boolean N;
    public int P;
    public Paint Q;
    public e4 R;
    public c S;
    public boolean T;
    public Path U;
    public int V;
    public int W;

    /* renamed from: l1 */
    public int f91176l1;

    /* renamed from: p0 */
    public int f91177p0;

    /* renamed from: s */
    public up1.c f91178s;

    /* renamed from: t */
    public int f91179t;

    /* renamed from: u */
    public int f91180u;

    /* renamed from: v */
    public boolean f91181v;

    /* renamed from: w */
    public boolean f91182w;

    /* renamed from: x */
    public int f91183x;

    /* renamed from: x0 */
    public boolean f91184x0;

    /* renamed from: y */
    public int f91185y;

    /* renamed from: y0 */
    public final TextWatcher f91186y0;

    /* renamed from: z */
    public String f91187z;

    public WXRTEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f91179t = -1;
        this.f91180u = -1;
        this.f91181v = false;
        this.A = "";
        this.C = 0;
        this.D = null;
        this.E = false;
        this.I = false;
        this.L = false;
        this.M = 0;
        this.N = false;
        this.P = -1;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = false;
        this.U = null;
        this.V = -1;
        this.W = -1;
        this.f91177p0 = -1;
        this.f91184x0 = false;
        this.f91186y0 = new s(this);
        this.f91176l1 = 0;
        w();
    }

    private x getRTLayout() {
        x xVar;
        synchronized (this) {
            if (this.K == null || this.f91175J) {
                this.K = new x(getText());
                this.f91175J = false;
            }
            xVar = this.K;
        }
        return xVar;
    }

    public synchronized void setParagraphsAreUp2Date(boolean z16) {
        if (!this.H) {
            this.G = z16;
        }
    }

    public synchronized void A() {
        this.f91182w = false;
    }

    public final void B() {
        c cVar = this.S;
        if (cVar == null) {
            this.S = new c();
            return;
        }
        cVar.f394164a = 0;
        cVar.f394165b = -1.0f;
        cVar.f394166c = -1.0f;
        cVar.f394167d = -1.0f;
        cVar.f394168e = -1.0f;
        cVar.f394169f = -1;
        cVar.f394170g = -1.0f;
        cVar.f394171h = -1.0f;
        cVar.f394172i = -1.0f;
        cVar.f394173j = -1.0f;
        cVar.f394174k = -1;
    }

    public final void C() {
        e4 e4Var = this.R;
        if (e4Var == null) {
            this.R = new e4(new t(this), false);
        } else {
            e4Var.d();
        }
    }

    public final void D(int i16, int i17) {
        int i18 = this.C;
        if (i18 == 2) {
            wp1.s sVarH = wp1.s.h();
            int i19 = this.P;
            sVarH.v(i19, 1, i19, 1);
        } else if (i18 == 1) {
            wp1.s sVarH2 = wp1.s.h();
            int i26 = this.P;
            sVarH2.v(i26, 0, i26, 0);
        } else {
            wp1.s sVarH3 = wp1.s.h();
            int i27 = this.P;
            sVarH3.v(i27, i16, i27, i17);
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public k[] getCurrentEditorCursorNumberSpan() {
        p paragraphsInSelection = getParagraphsInSelection();
        return (k[]) getText().getSpans(paragraphsInSelection.f385345d, paragraphsInSelection.f385346e, k.class);
    }

    public String getCurrentEditorCursorParagraphStr() {
        p paragraphsInSelection = getParagraphsInSelection();
        return getText().subSequence(paragraphsInSelection.f385345d, paragraphsInSelection.f385346e).toString().trim();
    }

    public int getEditTextType() {
        return this.C;
    }

    public ArrayList<l> getParagraphs() {
        return getRTLayout().f385357e;
    }

    public p getParagraphsInSelection() {
        x rTLayout = getRTLayout();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart > selectionEnd) {
            selectionEnd = selectionStart;
            selectionStart = selectionEnd;
        }
        int iA = rTLayout.a(selectionStart);
        int i16 = 0;
        if (!(selectionStart == selectionEnd)) {
            selectionEnd--;
        }
        int iA2 = rTLayout.a(selectionEnd);
        ArrayList arrayList = rTLayout.f385357e;
        int i17 = rTLayout.f385356d;
        int i18 = (i17 == 0 || iA < 0) ? 0 : iA < i17 ? ((l) arrayList.get(iA)).f385345d : ((l) arrayList.get(i17 - 1)).f385346e - 1;
        if (i17 != 0 && iA2 >= 0) {
            i16 = iA2 < i17 ? ((l) arrayList.get(iA2)).f385346e : ((l) arrayList.get(i17 - 1)).f385346e - 1;
        }
        return new p(i18, i16);
    }

    public int getPosInDataList() {
        return this.P;
    }

    public int getRecyclerItemPosition() {
        if (this.F.getLayoutPosition() == -1) {
            return 0;
        }
        return this.F.getLayoutPosition();
    }

    public String getSelectedText() {
        int i16;
        Editable text = getText();
        p selection = getSelection();
        if (selection.f385345d < 0 || (i16 = selection.f385346e) < 0 || i16 > text.length()) {
            return null;
        }
        return text.subSequence(selection.f385345d, selection.f385346e).toString();
    }

    public p getSelection() {
        return new p(getSelectionStart(), getSelectionEnd());
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x01e0  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r22) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        this.f91184x0 = false;
        this.f91179t = -1;
        this.f91180u = -1;
        super.onFocusChanged(z16, i16, rect);
        up1.c cVar = this.f91178s;
        if (cVar != null) {
            int recyclerItemPosition = getRecyclerItemPosition();
            z zVar = (z) cVar;
            synchronized (zVar) {
                EditorUI editorUI = (EditorUI) zVar.f385362b;
                editorUI.getClass();
                if (editorUI.f91089u) {
                    EditorLinearLayoutManager editorLinearLayoutManager = (EditorLinearLayoutManager) editorUI.f91076e.getLayoutManager();
                    if (editorLinearLayoutManager != null) {
                        if (editorUI.f91087s) {
                            editorLinearLayoutManager.f91101x = false;
                        } else {
                            editorLinearLayoutManager.f91101x = z16;
                        }
                    }
                    if (!z16) {
                        d.q().z(-1, false, true);
                    } else if (getEditTextType() == 1) {
                        d.q().y(recyclerItemPosition, true);
                    } else {
                        d.q().y(recyclerItemPosition, false);
                    }
                }
            }
        }
        if (!z16 || this.f91184x0) {
            return;
        }
        onSelectionChanged(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        synchronized (this) {
            if (this.f91181v) {
                return;
            }
            this.f91184x0 = true;
            if (i16 < 0) {
                return;
            }
            if (this.f91179t != i16 || this.f91180u != i17) {
                this.f91179t = i16;
                this.f91180u = i17;
                super.onSelectionChanged(i16, i17);
                if (!this.G) {
                    this.H = true;
                    v.b(this, new u[0]);
                    this.H = false;
                    setParagraphsAreUp2Date(true);
                }
                up1.c cVar = this.f91178s;
                if (cVar != null) {
                    this.I = true;
                    z zVar = (z) cVar;
                    if (zVar.f385364d) {
                        EditorUI editorUI = (EditorUI) zVar.f385362b;
                        editorUI.getClass();
                        editorUI.f91087s = Math.abs(i17 - i16) >= 1;
                        if (getEditTextType() == 0) {
                            Iterator it = v.f425839f.iterator();
                            z16 = false;
                            z17 = false;
                            z18 = false;
                            z19 = false;
                            while (it.hasNext()) {
                                u uVar = (u) it.next();
                                if (!uVar.d(getText(), uVar.c(this), r.SPAN_FLAGS).isEmpty()) {
                                    if (uVar instanceof b) {
                                        z19 = true;
                                    } else if (uVar instanceof xp1.c) {
                                        z16 = true;
                                    } else if (uVar instanceof j) {
                                        z17 = true;
                                    } else if (uVar instanceof xp1.s) {
                                        z18 = true;
                                    }
                                }
                            }
                        } else {
                            z16 = false;
                            z17 = false;
                            z18 = false;
                            z19 = false;
                        }
                        q qVar = (q) zVar.f385363c;
                        qVar.f438341n = z19;
                        qVar.f438335h.setPressed(z19);
                        q qVar2 = (q) zVar.f385363c;
                        qVar2.f438338k = z16;
                        qVar2.f438332e.setPressed(z16);
                        q qVar3 = (q) zVar.f385363c;
                        qVar3.f438339l = z17;
                        qVar3.f438333f.setPressed(z17);
                        q qVar4 = (q) zVar.f385363c;
                        qVar4.f438340m = z18;
                        qVar4.f438334g.setPressed(z18);
                    }
                    this.I = false;
                }
            }
            if (!wp1.s.K || this.T || !hasFocus() || this.P < 0) {
                return;
            }
            D(i16, i17);
            if (wp1.s.h().g(this.P) == 1) {
                wp1.s sVarH = wp1.s.h();
                if (!wp1.s.K) {
                    sVarH.getClass();
                    return;
                }
                sVarH.E(true, 0L);
                sVarH.n();
                sVarH.p();
            }
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanAdded(Spannable spannable, Object obj, int i16, int i17) {
        if ((obj instanceof h) && (obj instanceof ParagraphStyle)) {
            setParagraphsAreUp2Date(false);
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanChanged(Spannable spannable, Object obj, int i16, int i17, int i18, int i19) {
        if ((obj instanceof h) && (obj instanceof ParagraphStyle)) {
            setParagraphsAreUp2Date(false);
        }
    }

    @Override // android.text.SpanWatcher
    public void onSpanRemoved(Spannable spannable, Object obj, int i16, int i17) {
        if ((obj instanceof h) && (obj instanceof ParagraphStyle)) {
            setParagraphsAreUp2Date(false);
        }
    }

    @Override // com.tencent.mm.ui.widget.edittext.PasterEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        if (i16 == 16908319) {
            EditorUI editorUI = (EditorUI) ((z) this.f91178s).f385362b;
            editorUI.getClass();
            if (!editorUI.f91079h.f438336i) {
                editorUI.S6();
                editorUI.f91086r.postDelayed(new p1(editorUI, editorUI.getContext()), 400L);
            }
            return true;
        }
        boolean z16 = false;
        if (i16 == 16908321 || i16 == 16908320) {
            vp1.b.a();
        } else if (i16 == 16908322) {
            int iC = vp1.b.c(getContext());
            if (iC == 2) {
                vp1.b.a();
            } else if (iC == 3) {
                EditorUI editorUI2 = (EditorUI) ((z) this.f91178s).f385362b;
                editorUI2.getClass();
                ArrayList arrayList = vp1.b.f385309b;
                if (arrayList != null && arrayList.size() > 0) {
                    z16 = true;
                }
                if (z16) {
                    ArrayList arrayListB = vp1.b.b();
                    if (d.q().g(arrayListB)) {
                        editorUI2.X6();
                    } else {
                        d.q().s(arrayListB, this, true, true, true, false, false);
                        int recyclerItemPosition = getRecyclerItemPosition();
                        d.q().d(recyclerItemPosition, arrayListB.size() + recyclerItemPosition + 1, true);
                        editorUI2.S6();
                        if (editorUI2.f91083o) {
                            wp1.s.h().c();
                        }
                    }
                }
                return true;
            }
        }
        try {
            boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i16);
            if (i16 == 16908322) {
                this.f91176l1 = 0;
                Editable text = getText();
                try {
                    z(text);
                } catch (IndexOutOfBoundsException e16) {
                    m2.e("noteeditor.WXRTEditText", "!!MMEditText Exception %d", Integer.valueOf(this.f91176l1));
                    if (this.f91176l1 >= 3) {
                        throw e16;
                    }
                    this.f91176l1++;
                    z(new SpannableStringBuilder(TextUtils.concat(" ", text)));
                }
            }
            if (i16 == 16908322 && this.E) {
                up1.c cVar = this.f91178s;
                if (cVar != null) {
                    ((z) cVar).h(false, 0L);
                    ((z) this.f91178s).g(0, 0L);
                }
                this.E = false;
            }
            return zOnTextContextMenuItem;
        } catch (NullPointerException e17) {
            m2.e("noteeditor.WXRTEditText", "!!MMEditText NullPointerException %s", e17);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0178  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r() {
        Editable text = getText();
        if (text.getSpans(0, text.length(), getClass()) != null) {
            text.setSpan(this, 0, text.length(), 18);
        }
    }

    public void s(u uVar, Object obj) {
        if (this.I) {
            return;
        }
        Spannable spannableT = this.f91182w ? null : t();
        uVar.a(this, obj);
        synchronized (this) {
            if (this.f91178s != null && !this.f91182w) {
                ((z) this.f91178s).e(this, spannableT, t(), getSelectionStart(), getSelectionEnd(), getSelectionStart(), getSelectionEnd());
            }
            this.f91175J = true;
        }
    }

    public void setEditTextType(int i16) {
        this.C = i16;
    }

    public void setIgnoreSelectChangeByMultiSelect(boolean z16) {
        this.T = z16;
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int i16) {
        super.setMaxHeight(i16);
    }

    public void setPosInDataList(int i16) {
        this.P = i16;
    }

    public void setRichTextEditing(String str) {
        v();
        if (x8.K0(str)) {
            setText("");
        } else {
            setSpannableText(a.a(str));
        }
        A();
    }

    public void setSpannableText(Spanned spanned) {
        v();
        synchronized (this) {
            this.f91181v = true;
        }
        super.setText(spanned, TextView.BufferType.EDITABLE);
        synchronized (this) {
            this.f91181v = false;
        }
        r();
        v.b(this, new u[0]);
        A();
    }

    public void setText(String str) {
        v();
        super.setText((CharSequence) str);
        A();
    }

    public void setTextWithoutIgnore(String str) {
        super.setText((CharSequence) str);
    }

    public Spannable t() {
        CharSequence text = super.getText();
        if (text == null) {
            text = "";
        }
        return new vp1.a(text);
    }

    public String u(w wVar) {
        return wVar == w.f385353a ? getText().toString() : wVar == w.f385354b ? tp1.c.a(getText()) : "";
    }

    public synchronized void v() {
        this.f91182w = true;
    }

    public final void w() {
        this.D = this;
        TextWatcher textWatcher = this.f91186y0;
        removeTextChangedListener(textWatcher);
        addTextChangedListener(textWatcher);
        if (f.f425797a == null) {
            f.f425797a = new f();
        }
        setMovementMethod(f.f425797a);
        this.P = -1;
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(1347529272);
        this.S = new c();
        this.U = new Path();
        this.V = -1;
        this.W = -1;
        this.f91177p0 = -1;
        if (wp1.s.K) {
            setHighlightColor(0);
            setCustomSelectionActionModeCallback(new vp1.r(this));
        }
        t05.c.f360109a.a(this, 1);
    }

    public void x() {
        up1.c cVar = this.f91178s;
        if (cVar != null) {
            ((z) cVar).h(true, 50L);
            ((z) this.f91178s).g(1, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(int r10, boolean r11) {
        /*
            r9 = this;
            android.text.Editable r0 = r9.getText()
            if (r0 != 0) goto L7
            return
        L7:
            android.text.Layout r1 = r9.getLayout()
            if (r1 != 0) goto Le
            return
        Le:
            int r2 = r0.length()
            if (r10 < 0) goto L83
            if (r10 <= r2) goto L18
            goto L83
        L18:
            r3 = 0
            if (r2 != 0) goto L1d
            r10 = r3
            goto L3a
        L1d:
            if (r10 >= r2) goto L2e
            if (r11 != 0) goto L29
            char r11 = r0.charAt(r10)
            r0 = 10
            if (r11 == r0) goto L3a
        L29:
            int r11 = r1.getOffsetToRightOf(r10)
            goto L3b
        L2e:
            if (r10 != r2) goto L3a
            if (r11 == 0) goto L3a
            int r11 = r1.getOffsetToLeftOf(r10)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L3b
        L3a:
            r11 = r10
        L3b:
            if (r10 < 0) goto L83
            if (r10 > r2) goto L83
            if (r11 < 0) goto L83
            if (r11 <= r2) goto L44
            goto L83
        L44:
            wp1.s r0 = wp1.s.h()
            boolean r1 = wp1.s.K
            r2 = 1
            if (r1 == 0) goto L53
            boolean r0 = r0.f394198a
            if (r0 == 0) goto L56
            r0 = r2
            goto L57
        L53:
            r0.getClass()
        L56:
            r0 = r3
        L57:
            r4 = 50
            if (r0 == 0) goto L79
            r9.requestFocus()
            r9.setIgnoreSelectChangeByMultiSelect(r2)
            r9.setSelection(r10, r11)
            r9.setIgnoreSelectChangeByMultiSelect(r3)
            up1.c r0 = r9.f91178s
            if (r0 == 0) goto L79
            vp1.z r0 = (vp1.z) r0
            r0.h(r2, r4)
            up1.c r0 = r9.f91178s
            r6 = 0
            vp1.z r0 = (vp1.z) r0
            r0.g(r2, r6)
        L79:
            r9.D(r10, r11)
            wp1.s r10 = wp1.s.h()
            r10.A(r2, r2, r4)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText.y(int, boolean):void");
    }

    public void z(Spannable spannable) {
        int selectionStart = getSelectionStart();
        ((ua) ((c7) n0.c(c7.class))).getClass();
        w1 w1VarGa = w1.ga();
        getContext();
        setSpannableText(w1VarGa.sa(spannable, true));
        int length = getText().length() - spannable.length();
        if (length <= 0) {
            setSelection(selectionStart);
            return;
        }
        int i16 = selectionStart + length;
        if (i16 <= getText().length()) {
            setSelection(i16);
        }
    }

    public WXRTEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f91179t = -1;
        this.f91180u = -1;
        this.f91181v = false;
        this.A = "";
        this.C = 0;
        this.D = null;
        this.E = false;
        this.I = false;
        this.L = false;
        this.M = 0;
        this.N = false;
        this.P = -1;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = false;
        this.U = null;
        this.V = -1;
        this.W = -1;
        this.f91177p0 = -1;
        this.f91184x0 = false;
        this.f91186y0 = new s(this);
        this.f91176l1 = 0;
        w();
    }
}
