package e55;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.ParcelableSpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.style.SuggestionSpan;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class e0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public d1 D;
    public boolean E;
    public Drawable G;
    public Drawable H;
    public Drawable I;

    /* renamed from: J */
    public z f218739J;
    public ActionMode.Callback K;
    public ActionMode.Callback L;
    public boolean M;
    public int N;
    public Runnable P;
    public i55.b Q;
    public i55.b R;
    public boolean S;
    public Rect T;
    public final CustomTextView U;
    public final Runnable V;
    public boolean W;
    public final int X;
    public final int Y;
    public f55.g Z;

    /* renamed from: a */
    public w f218740a;

    /* renamed from: a0 */
    public boolean f218741a0;

    /* renamed from: b */
    public b0 f218742b;

    /* renamed from: c */
    public ActionMode f218743c;

    /* renamed from: d */
    public boolean f218744d;

    /* renamed from: e */
    public boolean f218745e;

    /* renamed from: f */
    public y f218746f;

    /* renamed from: i */
    public o f218749i;

    /* renamed from: j */
    public r f218750j;

    /* renamed from: k */
    public s f218751k;

    /* renamed from: l */
    public boolean f218752l;

    /* renamed from: m */
    public boolean f218753m;

    /* renamed from: n */
    public boolean f218754n;

    /* renamed from: o */
    public KeyListener f218755o;

    /* renamed from: q */
    public boolean f218757q;

    /* renamed from: r */
    public boolean f218758r;

    /* renamed from: s */
    public long f218759s;

    /* renamed from: t */
    public boolean f218760t;

    /* renamed from: u */
    public n f218761u;

    /* renamed from: w */
    public boolean f218763w;

    /* renamed from: x */
    public boolean f218764x;

    /* renamed from: y */
    public boolean f218765y;

    /* renamed from: g */
    public final Runnable f218747g = new k(this);

    /* renamed from: h */
    public final ViewTreeObserver.OnDrawListener f218748h = new l(this);

    /* renamed from: p */
    public int f218756p = 0;

    /* renamed from: v */
    public boolean f218762v = true;

    /* renamed from: z */
    public boolean f218766z = true;
    public Drawable F = null;
    public final f0 O = new f0();

    public e0(CustomTextView customTextView) {
        new CursorAnchorInfo.Builder();
        new Matrix();
        this.V = new m(this);
        this.W = false;
        this.f218741a0 = false;
        this.U = customTextView;
        customTextView.setFilters(customTextView.getFilters());
        this.X = (int) TypedValue.applyDimension(1, 45.0f, customTextView.getContext().getResources().getDisplayMetrics());
        this.Y = (int) TypedValue.applyDimension(1, 12.0f, customTextView.getContext().getResources().getDisplayMetrics());
    }

    public static Drawable C(Context context, Drawable drawable, int i16) {
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == 0 || intrinsicHeight == 0) {
            return drawable;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        float f16 = intrinsicWidth;
        float width = f16 / bitmap.getWidth();
        float fA = lk.a(context, i16);
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmap, (int) (((f16 / intrinsicHeight) * fA) / width), (int) (fA / width), true));
    }

    public static int a(e0 e0Var, int i16) {
        int iC;
        i55.b bVarQ = e0Var.q();
        bVarQ.a(i16);
        if (e0Var.q().e(bVarQ.f267141d.following(i16))) {
            i55.b bVarQ2 = e0Var.q();
            bVarQ2.a(i16);
            iC = i16;
            while (iC != -1) {
                if (!bVarQ2.g(iC) && bVarQ2.e(iC)) {
                    break;
                }
                bVarQ2.a(iC);
                iC = bVarQ2.f267141d.following(iC);
            }
        } else {
            iC = e0Var.q().c(i16, true);
        }
        return iC == -1 ? i16 : iC;
    }

    public static int b(e0 e0Var, int i16) {
        int iB;
        i55.b bVarQ = e0Var.q();
        bVarQ.a(i16);
        if (e0Var.q().g(bVarQ.f267141d.preceding(i16))) {
            i55.b bVarQ2 = e0Var.q();
            bVarQ2.a(i16);
            iB = i16;
            while (iB != -1) {
                if (bVarQ2.g(iB) && !bVarQ2.e(iB)) {
                    break;
                }
                bVarQ2.a(iB);
                iB = bVarQ2.f267141d.preceding(iB);
            }
        } else {
            iB = e0Var.q().b(i16, true);
        }
        return iB == -1 ? i16 : iB;
    }

    public void A() {
        if (g()) {
            this.B = false;
            return;
        }
        CustomTextView customTextView = this.U;
        boolean zL = customTextView.L();
        b0 b0VarP = p();
        w wVarK = k();
        if ((b0VarP != null && b0VarP.e()) || (wVarK != null && wVarK.e())) {
            this.B = false;
            return;
        }
        if (zL) {
            r();
            if (t()) {
                if (this.B) {
                    I(false);
                }
            } else if (b0VarP == null || !b0VarP.a()) {
                K();
                I(false);
            } else {
                ActionMode actionMode = this.f218743c;
                if (actionMode != null) {
                    actionMode.invalidateContentRect();
                }
                customTextView.postDelayed(this.V, ViewConfiguration.getDoubleTapTimeout());
                d1 d1VarO = o();
                d1VarO.getClass();
                ActionMode actionMode2 = d1VarO.f218736a.f218743c;
                if (actionMode2 != null) {
                    actionMode2.invalidate();
                }
            }
        } else if (wVarK == null || !wVarK.a()) {
            J();
        } else {
            ActionMode actionMode3 = this.f218743c;
            if (actionMode3 != null) {
                actionMode3.invalidateContentRect();
            }
        }
        this.B = false;
    }

    public boolean B() {
        InputMethodManager inputMethodManagerJ;
        s sVar = this.f218751k;
        if (sVar == null) {
            return false;
        }
        boolean z16 = sVar.f218889f;
        if (!z16 && !sVar.f218888e) {
            return false;
        }
        sVar.f218889f = false;
        sVar.f218888e = false;
        ExtractedTextRequest extractedTextRequest = sVar.f218884a;
        if (extractedTextRequest == null || (inputMethodManagerJ = j()) == null) {
            return false;
        }
        if (sVar.f218890g < 0 && !z16) {
            sVar.f218890g = -2;
        }
        int i16 = sVar.f218890g;
        int i17 = sVar.f218891h;
        int i18 = sVar.f218892i;
        ExtractedText extractedText = sVar.f218885b;
        if (!f(extractedTextRequest, i16, i17, i18, extractedText)) {
            return false;
        }
        inputMethodManagerJ.updateExtractedText(this.U, extractedTextRequest.token, extractedText);
        sVar.f218890g = -1;
        sVar.f218891h = -1;
        sVar.f218892i = 0;
        sVar.f218889f = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean D() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.e0.D():boolean");
    }

    public final boolean E() {
        int selectionEnd;
        boolean z16 = this.f218762v;
        CustomTextView customTextView = this.U;
        if ((z16 && customTextView.U()) && customTextView.isFocused()) {
            int selectionStart = customTextView.getSelectionStart();
            if (selectionStart < 0 || (selectionEnd = customTextView.getSelectionEnd()) < 0) {
                return false;
            }
            if (selectionStart == selectionEnd) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b3 A[EDGE_INSN: B:152:0x01b3->B:133:0x01b3 BREAK  A[LOOP:1: B:127:0x016c->B:132:0x01b0], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.e0.F():void");
    }

    public final void G() {
        o().getClass();
        CustomTextView customTextView = this.U;
        customTextView.getClass();
        ClipData.newPlainText(null, customTextView.e0(customTextView.C.subSequence(customTextView.getSelectionStart(), customTextView.getSelectionEnd())));
        J();
        if (this.f218745e) {
            p().g();
        }
    }

    public void H() {
        Runnable runnable = this.P;
        if (runnable != null) {
            this.U.removeCallbacks(runnable);
        }
        if (g()) {
            return;
        }
        J();
        new c0(this, 1);
        F();
        if (t() || k() == null) {
            return;
        }
        k().show();
    }

    public void I(boolean z16) {
        boolean z17;
        b0 b0VarP;
        boolean z18;
        InputMethodManager inputMethodManagerJ;
        d1 d1VarO = o();
        CustomTextView customTextView = d1VarO.f218737b;
        customTextView.getText();
        e0 e0Var = d1VarO.f218736a;
        if (e0Var.g()) {
            z17 = false;
        } else {
            ActionMode actionMode = e0Var.f218743c;
            if (actionMode == null) {
                CustomTextView customTextView2 = e0Var.U;
                z17 = true;
                if (customTextView2.y() && customTextView2.requestFocus()) {
                    z18 = true;
                } else {
                    m2.s("cmEdit.CMTextView", "TextView does not support text selection. Selection cancelled.", null);
                    z18 = false;
                }
                if (z18 && customTextView2.L()) {
                    new c0(e0Var, 0);
                    e0Var.F();
                    if (!customTextView2.U()) {
                        customTextView2.V();
                    }
                    if ((!e0Var.t()) && customTextView2.U() && !customTextView2.V() && e0Var.f218766z && (inputMethodManagerJ = e0Var.j()) != null) {
                        inputMethodManagerJ.showSoftInput(customTextView2, 0, null);
                    }
                }
            } else if (actionMode != null) {
                actionMode.invalidate();
            }
            z17 = false;
        }
        if (z17 && (b0VarP = e0Var.p()) != null && (customTextView.V() || customTextView.U())) {
            b0VarP.show();
        }
        e0Var.B = false;
    }

    public void J() {
        ActionMode actionMode = this.f218743c;
        if (actionMode != null) {
            actionMode.finish();
        }
        Runnable runnable = this.V;
        CustomTextView customTextView = this.U;
        customTextView.removeCallbacks(runnable);
        if (this.f218741a0) {
            o().getClass();
            this.f218743c = null;
            f55.g gVar = this.Z;
            if (gVar != null) {
                try {
                    m2.j("cmEdit.OperateWindow", "destroy OpWindow@%s", Integer.valueOf(gVar.hashCode()));
                    try {
                        gVar.f226049i.getEditor().n().b(gVar.f226055o);
                        gVar.f226041a.dismiss();
                    } catch (Throwable unused) {
                    }
                    gVar.f226041a.setContentView(null);
                    gVar.f226051k = true;
                } catch (Throwable unused2) {
                }
            }
            this.f218741a0 = false;
            if (!this.A) {
                Selection.setSelection((Spannable) customTextView.getText(), customTextView.getSelectionEnd());
            }
            b0 b0Var = this.f218742b;
            if (b0Var != null) {
                b0Var.c();
            }
            this.C = false;
        }
    }

    public final void K() {
        if (!t()) {
            this.B = true;
        }
        this.A = true;
        J();
        this.A = false;
    }

    public final int c(Drawable drawable, float f16) {
        int intrinsicWidth;
        float fMax = Math.max(0.5f, f16 - 0.5f);
        if (this.T == null) {
            this.T = new Rect();
        }
        if (drawable != null) {
            drawable.getPadding(this.T);
            intrinsicWidth = drawable.getIntrinsicWidth();
        } else {
            this.T.setEmpty();
            intrinsicWidth = 0;
        }
        CustomTextView customTextView = this.U;
        int scrollX = customTextView.getScrollX();
        float f17 = fMax - scrollX;
        int width = (customTextView.getWidth() - customTextView.getCompoundPaddingLeft()) - customTextView.getCompoundPaddingRight();
        float f18 = width;
        return f17 >= f18 - 1.0f ? (width + scrollX) - (intrinsicWidth - this.T.right) : (Math.abs(f17) <= 1.0f || (TextUtils.isEmpty(customTextView.getText()) && ((float) (1048576 - scrollX)) <= f18 + 1.0f && fMax <= 1.0f)) ? scrollX - this.T.left : ((int) fMax) - this.T.left;
    }

    public void d() {
        if (this.f218750j == null) {
            this.f218750j = new r();
        }
    }

    public final void e() {
        CustomTextView customTextView = this.U;
        if (customTextView.u0() || !customTextView.L()) {
            return;
        }
        Selection.setSelection((Spannable) customTextView.getText(), customTextView.length(), customTextView.length());
    }

    public final boolean f(ExtractedTextRequest extractedTextRequest, int i16, int i17, int i18, ExtractedText extractedText) {
        CustomTextView customTextView;
        CharSequence text;
        if (extractedTextRequest == null || extractedText == null || (text = (customTextView = this.U).getText()) == null) {
            return false;
        }
        if (i16 != -2) {
            int length = text.length();
            if (i16 < 0) {
                extractedText.partialEndOffset = -1;
                extractedText.partialStartOffset = -1;
                i16 = 0;
            } else {
                int i19 = i17 + i18;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    Object[] spans = spanned.getSpans(i16, i19, ParcelableSpan.class);
                    int length2 = spans.length;
                    while (length2 > 0) {
                        length2--;
                        int spanStart = spanned.getSpanStart(spans[length2]);
                        if (spanStart < i16) {
                            i16 = spanStart;
                        }
                        int spanEnd = spanned.getSpanEnd(spans[length2]);
                        if (spanEnd > i19) {
                            i19 = spanEnd;
                        }
                    }
                }
                extractedText.partialStartOffset = i16;
                extractedText.partialEndOffset = i19 - i18;
                if (i16 > length) {
                    i16 = length;
                } else if (i16 < 0) {
                    i16 = 0;
                }
                if (i19 <= length) {
                    length = i19 < 0 ? 0 : i19;
                }
            }
            if ((extractedTextRequest.flags & 1) != 0) {
                extractedText.text = text.subSequence(i16, length);
            } else {
                extractedText.text = TextUtils.substring(text, i16, length);
            }
        } else {
            extractedText.partialStartOffset = 0;
            extractedText.partialEndOffset = 0;
            extractedText.text = "";
        }
        extractedText.flags = 0;
        if (MetaKeyKeyListener.getMetaState(text, 2048) != 0) {
            extractedText.flags |= 2;
        }
        if (customTextView.f198226x1) {
            extractedText.flags |= 1;
        }
        extractedText.startOffset = 0;
        extractedText.selectionStart = customTextView.getSelectionStart();
        extractedText.selectionEnd = customTextView.getSelectionEnd();
        if (Build.VERSION.SDK_INT >= 28) {
            extractedText.hint = customTextView.getHint();
        }
        return true;
    }

    public final boolean g() {
        this.U.getClass();
        InputMethodManager inputMethodManagerJ = j();
        return inputMethodManagerJ != null && inputMethodManagerJ.isFullscreenMode();
    }

    public void h(s sVar) {
        InputMethodManager inputMethodManagerJ;
        int i16;
        int composingSpanEnd;
        CustomTextView customTextView = this.U;
        customTextView.getClass();
        if (sVar.f218889f || sVar.f218888e) {
            customTextView.v0();
            B();
        } else if (sVar.f218887d) {
            int selectionEnd = customTextView.getSelectionEnd();
            customTextView.N(selectionEnd, selectionEnd, selectionEnd);
        }
        s sVar2 = this.f218751k;
        if (sVar2 != null && sVar2.f218886c <= 0 && (inputMethodManagerJ = j()) != null) {
            int selectionStart = customTextView.getSelectionStart();
            int selectionEnd2 = customTextView.getSelectionEnd();
            if (customTextView.getText() instanceof Spannable) {
                Spannable spannable = (Spannable) customTextView.getText();
                int composingSpanStart = BaseInputConnection.getComposingSpanStart(spannable);
                composingSpanEnd = BaseInputConnection.getComposingSpanEnd(spannable);
                i16 = composingSpanStart;
            } else {
                i16 = -1;
                composingSpanEnd = -1;
            }
            inputMethodManagerJ.updateSelection(this.U, selectionStart, selectionEnd2, i16, composingSpanEnd);
        }
        if (t()) {
            return;
        }
        p pVarP = customTextView.L() ? p() : k();
        if (pVarP == null || pVarP.a() || pVarP.e()) {
            return;
        }
        pVarP.show();
    }

    public int i(Layout layout, int i16, float f16) {
        CustomTextView customTextView = this.U;
        int I = customTextView.I(f16);
        if (layout == null || i16 > layout.getLineCount() || layout.getLineCount() <= 0 || i16 < 0 || Math.abs(I - i16) >= 2) {
            return I;
        }
        int lineBottom = layout.getLineBottom(i16) - layout.getLineTop(i16);
        int iMax = Math.max(0, Math.max(this.Y, Math.min(this.X, ((int) ((layout.getLineBottom(I) - layout.getLineTop(I)) * 0.5f)) + lineBottom)) - lineBottom);
        float fX0 = customTextView.x0();
        return (I <= i16 || f16 < ((float) (layout.getLineBottom(i16) + iMax)) + fX0) ? (I >= i16 || f16 > ((float) (layout.getLineTop(i16) - iMax)) + fX0) ? i16 : I : I;
    }

    public final InputMethodManager j() {
        return (InputMethodManager) this.U.getContext().getSystemService(InputMethodManager.class);
    }

    public w k() {
        if (!this.f218744d) {
            return null;
        }
        if (this.f218740a == null) {
            this.f218740a = new w(this);
            this.U.getViewTreeObserver().addOnTouchModeChangeListener(this.f218740a);
        }
        return this.f218740a;
    }

    public final int l(int i16, boolean z16) {
        Layout layout = this.U.getLayout();
        return layout == null ? i16 : z16 == layout.isRtlCharAt(i16) ? layout.getOffsetToLeftOf(i16) : layout.getOffsetToRightOf(i16);
    }

    public final long m(int i16, int i17) {
        CustomTextView customTextView = this.U;
        Layout layout = customTextView.getLayout();
        if (layout == null) {
            return h55.b.a(-1, -1);
        }
        CharSequence text = customTextView.getText();
        int lineForOffset = layout.getLineForOffset(i16);
        while (lineForOffset > 0 && text.charAt(layout.getLineEnd(lineForOffset - 1) - 1) != '\n') {
            lineForOffset--;
        }
        int lineForOffset2 = layout.getLineForOffset(i17);
        while (lineForOffset2 < layout.getLineCount() - 1 && text.charAt(layout.getLineEnd(lineForOffset2) - 1) != '\n') {
            lineForOffset2++;
        }
        return h55.b.a(layout.getLineStart(lineForOffset), layout.getLineEnd(lineForOffset2));
    }

    public final z n() {
        if (this.f218739J == null) {
            this.f218739J = new z(this, null);
        }
        return this.f218739J;
    }

    public final d1 o() {
        if (this.D == null) {
            this.D = new d1(this);
        }
        return this.D;
    }

    public b0 p() {
        if (!this.f218745e) {
            return null;
        }
        if (this.f218742b == null) {
            this.f218742b = new b0(this);
            this.U.getViewTreeObserver().addOnTouchModeChangeListener(this.f218742b);
        }
        return this.f218742b;
    }

    public final i55.b q() {
        i55.b bVar = this.R;
        CustomTextView customTextView = this.U;
        if (bVar == null) {
            this.R = new i55.b(customTextView.getTextServicesLocale());
            this.S = true;
        }
        if (this.S) {
            CharSequence text = customTextView.getText();
            this.R.i(text, 0, text.length());
            this.S = false;
        }
        return this.R;
    }

    public void r() {
        u uVar;
        w wVar = this.f218740a;
        if (wVar == null || (uVar = wVar.f218901d) == null) {
            return;
        }
        uVar.i();
    }

    public void s() {
        ActionMode actionMode;
        u uVar;
        b0 b0Var = this.f218742b;
        if (b0Var != null) {
            a0 a0Var = b0Var.f218700d;
            if (a0Var != null) {
                a0Var.invalidate();
            }
            a0 a0Var2 = b0Var.f218701e;
            if (a0Var2 != null) {
                a0Var2.invalidate();
            }
        }
        w wVar = this.f218740a;
        if (wVar != null && (uVar = wVar.f218901d) != null) {
            uVar.invalidate();
        }
        if (t() || (actionMode = this.f218743c) == null) {
            return;
        }
        actionMode.invalidate();
    }

    public boolean t() {
        return this.f218743c == null && !this.f218741a0;
    }

    public final boolean u() {
        CustomTextView customTextView = this.U;
        for (SuggestionSpan suggestionSpan : (SuggestionSpan[]) ((Spannable) customTextView.getText()).getSpans(customTextView.getSelectionStart(), customTextView.getSelectionEnd(), SuggestionSpan.class)) {
            if ((suggestionSpan.getFlags() & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean v(float f16, float f17) {
        CustomTextView customTextView = this.U;
        Layout layout = customTextView.getLayout();
        if (layout == null) {
            return false;
        }
        int I = customTextView.I(f17);
        float fB = customTextView.B(f16);
        return fB >= layout.getLineLeft(I) && fB <= layout.getLineRight(I);
    }

    public void w(boolean z16) {
        w wVarK;
        u uVar;
        b0 b0VarP;
        a0 a0Var;
        Drawable drawable = this.I;
        CustomTextView customTextView = this.U;
        if (drawable == null || z16) {
            Drawable textSelectHandle = customTextView.getTextSelectHandle();
            this.I = textSelectHandle;
            if (textSelectHandle != null) {
                Drawable drawableC = C(customTextView.getContext(), this.I, 23);
                this.I = drawableC;
                drawableC.setTint(customTextView.f198192c2);
            }
            if (this.f218744d && (uVar = (wVarK = k()).f218901d) != null) {
                Drawable drawable2 = wVarK.f218902e.I;
                uVar.f218855e = drawable2;
                uVar.f218856f = drawable2;
                uVar.p(true);
            }
        }
        if (this.G == null || this.H == null || z16) {
            this.G = customTextView.getTextSelectHandleLeft();
            Drawable drawableC2 = C(customTextView.getContext(), this.G, 21);
            this.G = drawableC2;
            drawableC2.setTint(customTextView.f198192c2);
            this.H = customTextView.getTextSelectHandleRight();
            Drawable drawableC3 = C(customTextView.getContext(), this.H, 21);
            this.H = drawableC3;
            drawableC3.setTint(customTextView.f198192c2);
            if (!this.f218745e || (a0Var = (b0VarP = p()).f218700d) == null) {
                return;
            }
            e0 e0Var = b0VarP.f218710q;
            Drawable drawable3 = e0Var.G;
            Drawable drawable4 = e0Var.H;
            a0Var.f218855e = drawable3;
            a0Var.f218856f = drawable4;
            a0Var.p(true);
            a0 a0Var2 = b0VarP.f218701e;
            Drawable drawable5 = e0Var.H;
            Drawable drawable6 = e0Var.G;
            a0Var2.f218855e = drawable5;
            a0Var2.f218856f = drawable6;
            a0Var2.p(true);
        }
    }

    public void x() {
        boolean zE = E();
        CustomTextView customTextView = this.U;
        if (!zE) {
            n nVar = this.f218761u;
            if (nVar != null) {
                customTextView.removeCallbacks(nVar);
                return;
            }
            return;
        }
        this.f218759s = SystemClock.uptimeMillis();
        if (this.f218761u == null) {
            this.f218761u = new n(this, null);
        }
        customTextView.removeCallbacks(this.f218761u);
        customTextView.postDelayed(this.f218761u, 500L);
    }

    public final boolean y() {
        CustomTextView customTextView = this.U;
        if (customTextView.H instanceof PasswordTransformationMethod) {
            return true;
        }
        int inputType = customTextView.getInputType();
        int i16 = inputType & 15;
        int i17 = inputType & 4080;
        return i16 == 2 || i16 == 3 || i16 == 4 || i17 == 16 || i17 == 32 || i17 == 208 || i17 == 176;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z() {
        /*
            r5 = this;
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r0 = r5.U
            android.view.View r1 = r0.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r2 = r1 instanceof android.view.WindowManager.LayoutParams
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1e
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            int r1 = r1.type
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r1 < r2) goto L1c
            r2 = 1999(0x7cf, float:2.801E-42)
            if (r1 <= r2) goto L1e
        L1c:
            r1 = r3
            goto L1f
        L1e:
            r1 = r4
        L1f:
            if (r1 == 0) goto L29
            android.text.Layout r1 = r0.getLayout()
            if (r1 == 0) goto L29
            r1 = r3
            goto L2a
        L29:
            r1 = r4
        L2a:
            if (r1 == 0) goto L3d
            boolean r2 = r5.f218762v
            if (r2 == 0) goto L38
            boolean r2 = r0.U()
            if (r2 == 0) goto L38
            r2 = r3
            goto L39
        L38:
            r2 = r4
        L39:
            if (r2 == 0) goto L3d
            r2 = r3
            goto L3e
        L3d:
            r2 = r4
        L3e:
            r5.f218744d = r2
            if (r1 == 0) goto L49
            boolean r0 = r0.u0()
            if (r0 == 0) goto L49
            goto L4a
        L49:
            r3 = r4
        L4a:
            r5.f218745e = r3
            boolean r0 = r5.f218744d
            r1 = 0
            if (r0 != 0) goto L74
            r5.r()
            e55.w r0 = r5.f218740a
            if (r0 == 0) goto L74
            e55.e0 r2 = r0.f218902e
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r2 = r2.U
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnTouchModeChangeListener(r0)
            e55.u r0 = r0.f218901d
            if (r0 == 0) goto L72
            java.lang.Runnable r2 = r0.Q
            if (r2 == 0) goto L72
            e55.e0 r0 = r0.T
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r0 = r0.U
            r0.removeCallbacks(r2)
        L72:
            r5.f218740a = r1
        L74:
            boolean r0 = r5.f218745e
            if (r0 != 0) goto L8c
            r5.J()
            e55.b0 r0 = r5.f218742b
            if (r0 == 0) goto L8c
            e55.e0 r2 = r0.f218710q
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r2 = r2.U
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnTouchModeChangeListener(r0)
            r5.f218742b = r1
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e55.e0.z():void");
    }
}
