package com.tencent.mm.plugin.wenote.model.nativenote.manager;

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
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.plugin.wenote.ui.nativenote.o0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import java.util.ArrayList;
import sl4.b;
import sl4.d;
import tl4.c0;
import tl4.d0;
import tl4.e0;
import tl4.h0;
import tl4.i0;
import tl4.n0;
import tl4.t;
import ul4.c;
import ul4.u;
import vl4.h;
import vl4.j;
import vl4.n;
import vl4.o;
import vl4.v;
import vl4.w;
import zl4.a;

/* loaded from: classes13.dex */
public class WXRTEditText extends PasterEditText implements SpanWatcher {
    public String A;
    public String B;
    public Spannable C;
    public int D;
    public boolean E;
    public a F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f177916J;
    public i0 K;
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
    public int f177917l1;

    /* renamed from: p0 */
    public int f177918p0;

    /* renamed from: p1 */
    public int f177919p1;

    /* renamed from: s */
    public d f177920s;

    /* renamed from: t */
    public int f177921t;

    /* renamed from: u */
    public int f177922u;

    /* renamed from: v */
    public b f177923v;

    /* renamed from: w */
    public boolean f177924w;

    /* renamed from: x */
    public boolean f177925x;

    /* renamed from: x0 */
    public boolean f177926x0;

    /* renamed from: y */
    public int f177927y;

    /* renamed from: y0 */
    public final TextWatcher f177928y0;

    /* renamed from: z */
    public int f177929z;

    public WXRTEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177921t = -1;
        this.f177922u = -1;
        this.f177924w = false;
        this.B = "";
        this.D = 0;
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
        this.f177918p0 = -1;
        this.f177926x0 = false;
        this.f177928y0 = new d0(this);
        this.f177917l1 = 0;
        this.f177919p1 = -1;
        w();
    }

    private int getOffsetForButton() {
        int i16 = this.f177919p1;
        return i16 != -1 ? i16 : this.D == 2 ? 1 : 0;
    }

    private i0 getRTLayout() {
        i0 i0Var;
        synchronized (this) {
            if (this.K == null || this.f177916J) {
                this.K = new i0(getText());
                this.f177916J = false;
            }
            i0Var = this.K;
        }
        return i0Var;
    }

    public synchronized void setParagraphsAreUp2Date(boolean z16) {
        if (!this.H) {
            this.G = z16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(int r9) {
        /*
            r8 = this;
            sl4.b r0 = r8.f177923v
            if (r0 == 0) goto L17
            zl4.q r0 = (zl4.q) r0
            zl4.r r0 = r0.f446227a
            com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText r0 = r0.f446233f
            if (r0 == 0) goto L10
            r0.A(r9)
            return
        L10:
            java.lang.String r9 = "btnPre"
            kotlin.jvm.internal.o.o(r9)
            r9 = 0
            throw r9
        L17:
            ul4.u r0 = ul4.u.h()
            boolean r1 = ul4.u.M
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L27
            boolean r0 = r0.f374104a
            if (r0 == 0) goto L2a
            r0 = r2
            goto L2b
        L27:
            r0.getClass()
        L2a:
            r0 = r3
        L2b:
            r4 = 50
            if (r0 == 0) goto L8c
            boolean r0 = r8.hasFocus()
            if (r0 == 0) goto L4a
            int r0 = r8.getSelectionStart()
            int r1 = r8.getSelectionEnd()
            if (r0 != r1) goto L47
            int r0 = r8.getSelectionStart()
            if (r9 != r0) goto L47
            r0 = r2
            goto L4e
        L47:
            r0 = r2
            r1 = r3
            goto L4f
        L4a:
            r8.requestFocus()
            r0 = r3
        L4e:
            r1 = r0
        L4f:
            r8.setIgnoreSelectChangeByMultiSelect(r2)
            r8.setSelection(r9)
            r8.setIgnoreSelectChangeByMultiSelect(r3)
            sl4.d r6 = r8.f177920s
            if (r6 == 0) goto L81
            tl4.n0 r6 = (tl4.n0) r6
            com.tencent.mm.plugin.wenote.ui.nativenote.x1 r6 = r6.f365674h
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r6 = (com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI) r6
            com.tencent.mm.pluginsdk.ui.chat.t9 r6 = r6.H1
            if (r6 == 0) goto L6f
            int r6 = r6.getVisibility()
            r7 = 8
            if (r6 == r7) goto L6f
            r3 = r2
        L6f:
            if (r3 != 0) goto L81
            sl4.d r3 = r8.f177920s
            tl4.n0 r3 = (tl4.n0) r3
            r3.j(r2, r4)
            sl4.d r3 = r8.f177920s
            r6 = 0
            tl4.n0 r3 = (tl4.n0) r3
            r3.i(r2, r6)
        L81:
            r8.E(r9, r9)
            ul4.u r9 = ul4.u.h()
            r9.D(r0, r1, r4)
            goto Ld6
        L8c:
            ul4.u r0 = ul4.u.h()
            ul4.e r0 = r0.l()
            ul4.u r1 = ul4.u.h()
            android.widget.PopupWindow r1 = r1.f374121r
            if (r1 == 0) goto La4
            boolean r1 = r1.isShowing()
            if (r1 == 0) goto La4
            r1 = r2
            goto La5
        La4:
            r1 = r3
        La5:
            if (r1 == 0) goto Lb8
            int r1 = r0.a()
            if (r1 != r2) goto Lb8
            int r1 = r0.f374081a
            int r6 = r8.P
            if (r1 != r6) goto Lb8
            int r0 = r0.f374082b
            if (r0 != r9) goto Lb8
            r3 = r2
        Lb8:
            r8.E(r9, r9)
            ul4.u r9 = ul4.u.h()
            boolean r0 = ul4.u.M
            if (r0 != 0) goto Lc7
            r9.getClass()
            goto Ld6
        Lc7:
            r9.n()
            r9.p()
            r9.I(r2, r4)
            r9.A(r2)
            r9.C(r3)
        Ld6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText.A(int):void");
    }

    public synchronized void B() {
        this.f177925x = false;
    }

    public final void C() {
        c cVar = this.S;
        if (cVar == null) {
            this.S = new c();
            return;
        }
        cVar.f374064a = 0;
        cVar.f374065b = -1.0f;
        cVar.f374066c = -1.0f;
        cVar.f374067d = -1.0f;
        cVar.f374068e = -1.0f;
        cVar.f374069f = -1;
        cVar.f374070g = -1.0f;
        cVar.f374071h = -1.0f;
        cVar.f374072i = -1.0f;
        cVar.f374073j = -1.0f;
        cVar.f374074k = -1;
    }

    public final void D() {
        e4 e4Var = this.R;
        if (e4Var == null) {
            this.R = new e4(new e0(this), false);
        } else {
            e4Var.d();
        }
    }

    public final void E(int i16, int i17) {
        int i18 = this.D;
        if (i18 == 2) {
            u.h().y(this.P, getOffsetForButton(), this.P, getOffsetForButton());
        } else {
            if (i18 == 1) {
                u.h().y(this.P, getOffsetForButton(), this.P, getOffsetForButton());
                return;
            }
            u uVarH = u.h();
            int i19 = this.P;
            uVarH.y(i19, i16, i19, i17);
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public n[] getCurrentEditorCursorNumberSpan() {
        t paragraphsInSelection = getParagraphsInSelection();
        return (n[]) getText().getSpans(paragraphsInSelection.f365717d, paragraphsInSelection.f365718e, n.class);
    }

    public String getCurrentEditorCursorParagraphStr() {
        t paragraphsInSelection = getParagraphsInSelection();
        return getText().subSequence(paragraphsInSelection.f365717d, paragraphsInSelection.f365718e).toString().trim();
    }

    public int getEditTextType() {
        return this.D;
    }

    public ArrayList<o> getParagraphs() {
        return getRTLayout().f365656e;
    }

    public t getParagraphsInSelection() {
        i0 rTLayout = getRTLayout();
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
        ArrayList arrayList = rTLayout.f365656e;
        int i17 = rTLayout.f365655d;
        int i18 = (i17 == 0 || iA < 0) ? 0 : iA < i17 ? ((o) arrayList.get(iA)).f365717d : ((o) arrayList.get(i17 - 1)).f365718e - 1;
        if (i17 != 0 && iA2 >= 0) {
            i16 = iA2 < i17 ? ((o) arrayList.get(iA2)).f365718e : ((o) arrayList.get(i17 - 1)).f365718e - 1;
        }
        return new t(i18, i16);
    }

    public int getPosInDataList() {
        return this.P;
    }

    public a getRecyclerHolder() {
        return this.F;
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
        t selection = getSelection();
        if (selection.f365717d < 0 || (i16 = selection.f365718e) < 0 || i16 > text.length()) {
            return null;
        }
        return text.subSequence(selection.f365717d, selection.f365718e).toString();
    }

    public t getSelection() {
        return new t(getSelectionStart(), getSelectionEnd());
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        this.f177926x0 = false;
        this.f177921t = -1;
        this.f177922u = -1;
        super.onFocusChanged(z16, i16, rect);
        d dVar = this.f177920s;
        if (dVar != null) {
            int recyclerItemPosition = getRecyclerItemPosition();
            n0 n0Var = (n0) dVar;
            synchronized (n0Var) {
                if (z16) {
                    n0Var.l();
                }
                NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
                noteEditorUI.getClass();
                noteEditorUI.f7(this, z16, recyclerItemPosition);
            }
        }
        if (!z16 || this.f177926x0) {
            return;
        }
        onSelectionChanged(getSelectionStart(), getSelectionEnd());
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i16, int i17) {
        synchronized (this) {
            if (this.f177924w) {
                return;
            }
            this.f177926x0 = true;
            if (i16 < 0) {
                return;
            }
            if (this.f177921t != i16 || this.f177922u != i17) {
                this.f177921t = i16;
                this.f177922u = i17;
                super.onSelectionChanged(i16, i17);
                if (!this.G) {
                    this.H = true;
                    w.b(this, new v[0]);
                    this.H = false;
                    setParagraphsAreUp2Date(true);
                }
                d dVar = this.f177920s;
                if (dVar != null) {
                    this.I = true;
                    n0 n0Var = (n0) dVar;
                    if (n0Var.f365683q == 2 && n0Var.f365684r) {
                        NoteEditorUI noteEditorUI = (NoteEditorUI) n0Var.f365674h;
                        noteEditorUI.getClass();
                        noteEditorUI.M = Math.abs(i17 - i16) >= 1;
                        n0Var.n(this);
                    }
                    this.I = false;
                }
            }
            if (!u.M || this.T || !hasFocus() || this.P < 0) {
                return;
            }
            E(i16, i17);
            if (u.h().g(this.P) == 1) {
                u uVarH = u.h();
                if (!u.M) {
                    uVarH.getClass();
                    return;
                }
                uVarH.I(true, 0L);
                uVarH.n();
                uVarH.p();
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
            NoteEditorUI noteEditorUI = (NoteEditorUI) ((n0) this.f177920s).f365674h;
            noteEditorUI.getClass();
            if (!noteEditorUI.f177952r.f4521d) {
                noteEditorUI.e7();
                noteEditorUI.K.postDelayed(new o0(noteEditorUI, noteEditorUI.getContext()), 400L);
            }
            return true;
        }
        boolean z16 = false;
        if (i16 == 16908321 || i16 == 16908320) {
            tl4.u.a();
        } else if (i16 == 16908322) {
            int iC = tl4.u.c(getContext());
            if (iC == 2) {
                tl4.u.a();
            } else if (iC == 3) {
                NoteEditorUI noteEditorUI2 = (NoteEditorUI) ((n0) this.f177920s).f365674h;
                noteEditorUI2.getClass();
                m2.j("MicroMsg.Note.NoteEditorUI", "onNotifyPasteFromWNNoteClipboard %s", Long.valueOf(noteEditorUI2.B));
                ArrayList arrayList = tl4.u.f365720b;
                if (arrayList != null && arrayList.size() > 0) {
                    z16 = true;
                }
                if (z16) {
                    ArrayList arrayListB = tl4.u.b();
                    tl4.d dVar = noteEditorUI2.C1;
                    if (dVar.g(arrayListB)) {
                        noteEditorUI2.j7();
                    } else {
                        noteEditorUI2.C1.u(arrayListB, this, true, true, true, false, false);
                        int recyclerItemPosition = getRecyclerItemPosition();
                        dVar.e(recyclerItemPosition, arrayListB.size() + recyclerItemPosition + 1, true);
                        noteEditorUI2.e7();
                        if (noteEditorUI2.f177961v1) {
                            u.h().c();
                        }
                    }
                }
                return true;
            }
        }
        try {
            boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i16);
            if (i16 == 16908322) {
                this.f177917l1 = 0;
                Editable text = getText();
                try {
                    z(text);
                } catch (IndexOutOfBoundsException e16) {
                    m2.e("noteeditor.WXRTEditText", "!!MMEditText Exception %d", Integer.valueOf(this.f177917l1));
                    if (this.f177917l1 >= 3) {
                        throw e16;
                    }
                    this.f177917l1++;
                    z(new SpannableStringBuilder(TextUtils.concat(" ", text)));
                }
            }
            if (i16 == 16908322 && this.E) {
                d dVar2 = this.f177920s;
                if (dVar2 != null) {
                    ((n0) dVar2).j(false, 0L);
                    ((n0) this.f177920s).i(0, 0L);
                }
                this.E = false;
            }
            return zOnTextContextMenuItem;
        } catch (NullPointerException e17) {
            m2.e("noteeditor.WXRTEditText", "!!MMEditText NullPointerException %s", e17);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00db  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void r() {
        Editable text = getText();
        if (text.getSpans(0, text.length(), getClass()) != null) {
            text.setSpan(this, 0, text.length(), 18);
        }
    }

    @Override // android.view.View
    public boolean requestFocus(int i16, Rect rect) {
        return super.requestFocus(i16, rect);
    }

    public void s(v vVar, Object obj) {
        if (this.I) {
            return;
        }
        Spannable spannableT = this.f177925x ? null : t();
        vVar.a(this, obj);
        synchronized (this) {
            if (this.f177920s != null && !this.f177925x) {
                ((n0) this.f177920s).h(this, spannableT, t(), getSelectionStart(), getSelectionEnd(), getSelectionStart(), getSelectionEnd());
            }
            this.f177916J = true;
        }
    }

    public void setEditTextType(int i16) {
        this.D = i16;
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

    public void setProcessClickListener(b bVar) {
        this.f177923v = bVar;
    }

    public void setRichTextEditing(String str) {
        v();
        if (x8.K0(str)) {
            setText("");
        } else {
            setSpannableText(rl4.a.a(str));
        }
        B();
    }

    @Override // android.widget.EditText
    public void setSelection(int i16) {
        super.setSelection(i16);
    }

    public void setSpannableText(Spanned spanned) {
        v();
        synchronized (this) {
            this.f177924w = true;
        }
        super.setText(spanned, TextView.BufferType.EDITABLE);
        synchronized (this) {
            this.f177924w = false;
        }
        r();
        w.b(this, new v[0]);
        B();
        setContentDescription(xl4.c.k(u(h0.f365651b), getContext()));
    }

    public void setText(String str) {
        v();
        super.setText((CharSequence) str);
        B();
        setContentDescription(xl4.c.k(u(h0.f365651b), getContext()));
    }

    public void setTextWithoutIgnore(String str) {
        super.setText((CharSequence) str);
    }

    public Spannable t() {
        CharSequence text = super.getText();
        if (text == null) {
            text = "";
        }
        return new tl4.a(text);
    }

    public String u(h0 h0Var) {
        return h0Var == h0.f365650a ? getText().toString() : h0Var == h0.f365651b ? rl4.c.b(getText()) : "";
    }

    public synchronized void v() {
        this.f177925x = true;
    }

    public final void w() {
        TextWatcher textWatcher = this.f177928y0;
        removeTextChangedListener(textWatcher);
        addTextChangedListener(textWatcher);
        setMovementMethod(new j());
        this.P = -1;
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(1347529272);
        this.S = new c();
        this.U = new Path();
        this.V = -1;
        this.W = -1;
        this.f177918p0 = -1;
        if (u.M) {
            setHighlightColor(0);
            setCustomSelectionActionModeCallback(new c0(this));
        }
    }

    public void x() {
        d dVar = this.f177920s;
        if (dVar != null) {
            ((n0) dVar).j(true, 50L);
            ((n0) this.f177920s).i(1, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(int r10, boolean r11) {
        /*
            r9 = this;
            sl4.b r0 = r9.f177923v
            if (r0 == 0) goto L17
            zl4.q r0 = (zl4.q) r0
            zl4.r r0 = r0.f446227a
            com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText r0 = r0.f446233f
            if (r0 == 0) goto L10
            r0.y(r10, r11)
            return
        L10:
            java.lang.String r10 = "btnPre"
            kotlin.jvm.internal.o.o(r10)
            r10 = 0
            throw r10
        L17:
            android.text.Editable r0 = r9.getText()
            if (r0 != 0) goto L1e
            return
        L1e:
            android.text.Layout r1 = r9.getLayout()
            if (r1 != 0) goto L25
            return
        L25:
            int r2 = r0.length()
            if (r10 < 0) goto L9a
            if (r10 <= r2) goto L2f
            goto L9a
        L2f:
            r3 = 0
            if (r2 != 0) goto L34
            r10 = r3
            goto L51
        L34:
            if (r10 >= r2) goto L45
            if (r11 != 0) goto L40
            char r11 = r0.charAt(r10)
            r0 = 10
            if (r11 == r0) goto L51
        L40:
            int r11 = r1.getOffsetToRightOf(r10)
            goto L52
        L45:
            if (r10 != r2) goto L51
            if (r11 == 0) goto L51
            int r11 = r1.getOffsetToLeftOf(r10)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L52
        L51:
            r11 = r10
        L52:
            if (r10 < 0) goto L9a
            if (r10 > r2) goto L9a
            if (r11 < 0) goto L9a
            if (r11 <= r2) goto L5b
            goto L9a
        L5b:
            ul4.u r0 = ul4.u.h()
            boolean r1 = ul4.u.M
            r2 = 1
            if (r1 == 0) goto L6a
            boolean r0 = r0.f374104a
            if (r0 == 0) goto L6d
            r0 = r2
            goto L6e
        L6a:
            r0.getClass()
        L6d:
            r0 = r3
        L6e:
            r4 = 50
            if (r0 == 0) goto L90
            r9.requestFocus()
            r9.setIgnoreSelectChangeByMultiSelect(r2)
            r9.setSelection(r10, r11)
            r9.setIgnoreSelectChangeByMultiSelect(r3)
            sl4.d r0 = r9.f177920s
            if (r0 == 0) goto L90
            tl4.n0 r0 = (tl4.n0) r0
            r0.j(r2, r4)
            sl4.d r0 = r9.f177920s
            r6 = 0
            tl4.n0 r0 = (tl4.n0) r0
            r0.i(r2, r6)
        L90:
            r9.E(r10, r11)
            ul4.u r10 = ul4.u.h()
            r10.D(r2, r2, r4)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText.y(int, boolean):void");
    }

    public void z(Spannable spannable) {
        int selectionStart = getSelectionStart();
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }

    public WXRTEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f177921t = -1;
        this.f177922u = -1;
        this.f177924w = false;
        this.B = "";
        this.D = 0;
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
        this.f177918p0 = -1;
        this.f177926x0 = false;
        this.f177928y0 = new d0(this);
        this.f177917l1 = 0;
        this.f177919p1 = -1;
        w();
    }
}
