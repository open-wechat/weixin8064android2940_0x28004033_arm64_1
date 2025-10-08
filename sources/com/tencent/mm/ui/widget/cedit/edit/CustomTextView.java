package com.tencent.mm.ui.widget.cedit.edit;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.BoringLayout;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.ParcelableSpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.DateKeyListener;
import android.text.method.DateTimeKeyListener;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TimeKeyListener;
import android.text.method.TransformationMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ParagraphStyle;
import android.text.style.SuggestionSpan;
import android.text.style.URLSpan;
import android.text.style.UpdateAppearance;
import android.text.util.Linkify;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.view.textservice.TextServicesManager;
import android.widget.RemoteViews;
import android.widget.Scroller;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cedit.move.ArrowKeyMovementMethod;
import com.tencent.mm.ui.widget.cedit.move.LinkMovementMethod;
import com.tencent.mm.ui.widget.cedit.util.ParcelableParcel;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import d55.i;
import e55.a0;
import e55.b;
import e55.b0;
import e55.c;
import e55.d;
import e55.e0;
import e55.f;
import e55.g;
import e55.h;
import e55.j;
import e55.n;
import e55.r;
import e55.s;
import e55.w;
import e55.z;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import k55.u;
import org.xmlpull.v1.XmlPullParserException;

@RemoteViews.RemoteView
/* loaded from: classes12.dex */
public class CustomTextView extends View implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: h2 */
    public static final float[] f198182h2 = new float[2];

    /* renamed from: i2 */
    public static final RectF f198183i2 = new RectF();

    /* renamed from: j2 */
    public static final InputFilter[] f198184j2 = new InputFilter[0];

    /* renamed from: k2 */
    public static final Spanned f198185k2 = new SpannedString("");

    /* renamed from: l2 */
    public static final int[] f198186l2 = {R.attr.state_multiline};

    /* renamed from: m2 */
    public static final SparseIntArray f198187m2;

    /* renamed from: n2 */
    public static final BoringLayout.Metrics f198188n2;
    public CharSequence A;
    public int A1;
    public Spannable B;
    public Rect B1;
    public CharSequence C;
    public long C1;
    public TextView.BufferType D;
    public Scroller D1;
    public CharSequence E;
    public BoringLayout.Metrics E1;
    public Layout F;
    public BoringLayout.Metrics F1;
    public g55.a G;
    public BoringLayout G1;
    public TransformationMethod H;
    public BoringLayout H1;
    public f I;
    public TextDirectionHeuristic I1;

    /* renamed from: J */
    public ArrayList f198189J;
    public InputFilter[] J1;
    public TextPaint K;
    public UserHandle K1;
    public boolean L;
    public int L1;
    public Layout M;
    public Path M1;
    public boolean N;
    public Paint N1;
    public boolean O1;
    public int P;
    public int P1;
    public boolean Q;
    public Drawable Q1;
    public boolean R;
    public int R1;
    public boolean S;
    public Drawable S1;
    public int T;
    public int T1;
    public boolean U;
    public Drawable U1;
    public int V;
    public int V1;
    public boolean W;
    public Drawable W1;
    public int X1;
    public boolean Y1;
    public e0 Z1;

    /* renamed from: a2 */
    public TextView f198190a2;

    /* renamed from: b2 */
    public final TextWatcher f198191b2;

    /* renamed from: c2 */
    public int f198192c2;

    /* renamed from: d */
    public ColorStateList f198193d;

    /* renamed from: d2 */
    public boolean f198194d2;

    /* renamed from: e */
    public ColorStateList f198195e;

    /* renamed from: e2 */
    public u f198196e2;

    /* renamed from: f */
    public ColorStateList f198197f;

    /* renamed from: f2 */
    public final Set f198198f2;

    /* renamed from: g */
    public int f198199g;

    /* renamed from: g2 */
    public final Set f198200g2;

    /* renamed from: h */
    public int f198201h;

    /* renamed from: i */
    public boolean f198202i;

    /* renamed from: l1 */
    public int f198203l1;

    /* renamed from: m */
    public Editable.Factory f198204m;

    /* renamed from: n */
    public Spannable.Factory f198205n;

    /* renamed from: o */
    public float f198206o;

    /* renamed from: p */
    public float f198207p;

    /* renamed from: p0 */
    public float f198208p0;

    /* renamed from: p1 */
    public int f198209p1;

    /* renamed from: q */
    public float f198210q;

    /* renamed from: q1 */
    public int f198211q1;

    /* renamed from: r */
    public int f198212r;

    /* renamed from: r1 */
    public int f198213r1;

    /* renamed from: s */
    public boolean f198214s;

    /* renamed from: s1 */
    public int f198215s1;

    /* renamed from: t */
    public boolean f198216t;

    /* renamed from: t1 */
    public int f198217t1;

    /* renamed from: u */
    public TextClassifier f198218u;

    /* renamed from: u1 */
    public int f198219u1;

    /* renamed from: v */
    public TextClassifier f198220v;

    /* renamed from: v1 */
    public int f198221v1;

    /* renamed from: w */
    public TextClassificationContext f198222w;

    /* renamed from: w1 */
    public int f198223w1;

    /* renamed from: x */
    public boolean f198224x;

    /* renamed from: x0 */
    public float f198225x0;

    /* renamed from: x1 */
    public boolean f198226x1;

    /* renamed from: y */
    public TextUtils.TruncateAt f198227y;

    /* renamed from: y0 */
    public int f198228y0;

    /* renamed from: y1 */
    public int f198229y1;

    /* renamed from: z */
    public g f198230z;

    /* renamed from: z1 */
    public boolean f198231z1;

    static {
        b bVar = new b();
        f198187m2 = bVar;
        bVar.put(5, 5);
        bVar.put(4, 4);
        bVar.put(6, 6);
        bVar.put(7, 7);
        bVar.put(1, 1);
        try {
            bVar.put(89, 89);
        } catch (Throwable unused) {
        }
        SparseIntArray sparseIntArray = f198187m2;
        sparseIntArray.put(2, 2);
        sparseIntArray.put(68, 68);
        sparseIntArray.put(3, 3);
        sparseIntArray.put(88, 88);
        sparseIntArray.put(65, 65);
        sparseIntArray.put(34, 34);
        sparseIntArray.put(35, 35);
        sparseIntArray.put(36, 36);
        sparseIntArray.put(37, 37);
        sparseIntArray.put(69, 69);
        sparseIntArray.put(84, 84);
        sparseIntArray.put(70, 70);
        sparseIntArray.put(71, 71);
        sparseIntArray.put(83, 83);
        f198188n2 = new BoringLayout.Metrics();
    }

    public CustomTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.tencent.mm.R.style.k0);
    }

    public static int D(Layout layout) {
        int lineCount = layout.getLineCount();
        CharSequence text = layout.getText();
        for (int i16 = 0; i16 < lineCount - 1; i16++) {
            if (text.charAt(layout.getLineEnd(i16) - 1) != '\n') {
                return -1;
            }
        }
        float fMax = 0.0f;
        for (int i17 = 0; i17 < lineCount; i17++) {
            fMax = Math.max(fMax, layout.getLineWidth(i17));
        }
        return (int) Math.ceil(fMax);
    }

    public static boolean R(int i16) {
        int i17 = i16 & 4095;
        return i17 == 129 || i17 == 225 || i17 == 18;
    }

    private Locale getCustomLocaleForKeyListenerOrNull() {
        LocaleList imeHintLocales;
        if (this.R && (imeHintLocales = getImeHintLocales()) != null) {
            return imeHintLocales.get(0);
        }
        return null;
    }

    private int getDesiredHeight() {
        return Math.max(H(this.M, true), H(this.F, this.f198227y != null));
    }

    private InputMethodManager getInputMethodManager() {
        return (InputMethodManager) getContext().getSystemService(InputMethodManager.class);
    }

    private Layout.Alignment getLayoutAlignment() {
        switch (getTextAlignment()) {
            case 1:
                int i16 = this.T & 8388615;
                if (i16 == 1) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i16 == 3) {
                    m2.j("cmEdit.CMTextView", "getTextAlignment() Gravity.LEFT", null);
                    return null;
                }
                if (i16 == 5) {
                    m2.j("cmEdit.CMTextView", "getTextAlignment() Gravity.RIGHT", null);
                    return null;
                }
                if (i16 != 8388611 && i16 == 8388613) {
                    return Layout.Alignment.ALIGN_OPPOSITE;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
                return Layout.Alignment.ALIGN_NORMAL;
            case 3:
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 4:
                return Layout.Alignment.ALIGN_CENTER;
            case 5:
                m2.j("cmEdit.CMTextView", "getTextAlignment() TEXT_ALIGNMENT_VIEW_START", null);
                return null;
            case 6:
                m2.j("cmEdit.CMTextView", "getTextAlignment() TEXT_ALIGNMENT_VIEW_END", null);
                return null;
            default:
                return Layout.Alignment.ALIGN_NORMAL;
        }
    }

    private Path getUpdatedHighlightPath() {
        Paint paint = this.N1;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (this.G != null && ((isFocused() || isPressed()) && selectionStart >= 0)) {
            if (selectionStart != selectionEnd) {
                if (this.O1) {
                    if (this.M1 == null) {
                        this.M1 = new Path();
                    }
                    this.M1.reset();
                    this.M.getSelectionPath(selectionStart, selectionEnd, this.M1);
                    this.O1 = false;
                }
                paint.setColor(this.L1);
                paint.setStyle(Paint.Style.FILL);
                return this.M1;
            }
            e0 e0Var = this.Z1;
            if (e0Var != null) {
                boolean z16 = true;
                if (!(e0Var.f218762v && e0Var.U.U()) || (!e0Var.f218760t && (SystemClock.uptimeMillis() - e0Var.f218759s) % 1000 >= 500)) {
                    z16 = false;
                }
                if (z16) {
                    if (this.O1) {
                        if (this.M1 == null) {
                            this.M1 = new Path();
                        }
                        this.M1.reset();
                        this.M.getCursorPath(selectionStart, this.M1, this.A);
                        e0 e0Var2 = this.Z1;
                        Drawable drawable = e0Var2.F;
                        CustomTextView customTextView = e0Var2.U;
                        if (drawable == null) {
                            e0Var2.F = customTextView.getTextCursorDrawable();
                        }
                        if (e0Var2.F != null) {
                            Layout layout = customTextView.getLayout();
                            int selectionStart2 = customTextView.getSelectionStart();
                            int lineForOffset = layout.getLineForOffset(selectionStart2);
                            int lineTop = layout.getLineTop(lineForOffset);
                            int lineBottom = layout.getLineBottom(lineForOffset);
                            float primaryHorizontal = layout.getPrimaryHorizontal(selectionStart2);
                            if (e0Var2.F == null) {
                                e0Var2.F = customTextView.getTextCursorDrawable();
                            }
                            int iC = e0Var2.c(e0Var2.F, primaryHorizontal);
                            int intrinsicWidth = e0Var2.F.getIntrinsicWidth();
                            Drawable drawable2 = e0Var2.F;
                            Rect rect = e0Var2.T;
                            drawable2.setBounds(iC, lineTop - rect.top, intrinsicWidth + iC, lineBottom + rect.bottom);
                        }
                        this.O1 = false;
                    }
                    paint.setColor(this.f198199g);
                    paint.setStyle(Paint.Style.STROKE);
                    return this.M1;
                }
            }
        }
        return null;
    }

    private void setHintInternal(CharSequence charSequence) {
        this.E = TextUtils.stringOrSpannedString(charSequence);
        if (this.M != null) {
            z();
        }
        if (this.A.length() == 0) {
            invalidate();
        }
        if (this.Z1 != null) {
            this.A.length();
        }
    }

    private void setInputTypeSingleLine(boolean z16) {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            int i16 = e0Var.f218756p;
            if ((i16 & 15) == 1) {
                if (z16) {
                    e0Var.f218756p = (-131073) & i16;
                } else {
                    e0Var.f218756p = 131072 | i16;
                }
            }
        }
    }

    private void setKeyListenerOnly(KeyListener keyListener) {
        if (this.Z1 == null && keyListener == null) {
            return;
        }
        C();
        e0 e0Var = this.Z1;
        if (e0Var.f218755o != keyListener) {
            e0Var.f218755o = keyListener;
            if (keyListener != null) {
                CharSequence charSequence = this.A;
                if (!(charSequence instanceof Editable)) {
                    setText(charSequence);
                }
            }
            j0((Editable) this.A, this.J1);
        }
    }

    private void setTextInternal(CharSequence charSequence) {
        this.A = charSequence;
        this.B = charSequence instanceof Spannable ? (Spannable) charSequence : null;
    }

    public final void A() {
        boolean z16 = false;
        if (this.M != null) {
            if (getLayoutParams().width == -2) {
                invalidate();
                z16 = true;
            }
            if (getLayoutParams().height != -2 ? !(getLayoutParams().height != -1 || this.f198229y1 < 0 || getDesiredHeight() == this.f198229y1) : getDesiredHeight() != getHeight()) {
                z16 = true;
            }
        }
        if (z16) {
            requestLayout();
        }
    }

    public float B(float f16) {
        return Math.min((getWidth() - getTotalPaddingRight()) - 1, Math.max(0.0f, f16 - getTotalPaddingLeft())) + getScrollX();
    }

    public final void C() {
        if (this.Z1 == null) {
            this.Z1 = new e0(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int E(int r8, android.view.KeyEvent r9, android.view.KeyEvent r10) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.E(int, android.view.KeyEvent, android.view.KeyEvent):int");
    }

    public void F() {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.f218765y = false;
            s sVar = e0Var.f218751k;
            if (sVar != null) {
                int i16 = sVar.f218886c - 1;
                sVar.f218886c = i16;
                if (i16 == 0) {
                    e0Var.h(sVar);
                }
            }
        }
    }

    public final void G() {
        e0 e0Var;
        if (this.G == null && ((e0Var = this.Z1) == null || e0Var.f218755o == null)) {
            setClickable(false);
            setLongClickable(false);
        } else {
            setFocusable(true);
            setClickable(true);
            setLongClickable(true);
        }
    }

    public final int H(Layout layout, boolean z16) {
        int i16;
        if (layout == null) {
            return 0;
        }
        int height = layout.getHeight();
        g gVar = this.f198230z;
        if (gVar != null) {
            height = Math.max(Math.max(height, gVar.f218792q), gVar.f218793r);
        }
        int lineCount = layout.getLineCount();
        int compoundPaddingTop = getCompoundPaddingTop() + getCompoundPaddingBottom();
        int iMax = height + compoundPaddingTop;
        if (this.f198203l1 != 1) {
            iMax = Math.min(iMax, this.f198228y0);
        } else if (z16 && lineCount > (i16 = this.f198228y0) && ((layout instanceof DynamicLayout) || (layout instanceof BoringLayout))) {
            int lineTop = layout.getLineTop(i16);
            if (gVar != null) {
                lineTop = Math.max(Math.max(lineTop, gVar.f218792q), gVar.f218793r);
            }
            iMax = lineTop + compoundPaddingTop;
            lineCount = this.f198228y0;
        }
        if (this.f198211q1 != 1) {
            iMax = Math.max(iMax, this.f198209p1);
        } else if (lineCount < this.f198209p1) {
            iMax += getLineHeight() * (this.f198209p1 - lineCount);
        }
        return Math.max(iMax, getSuggestedMinimumHeight());
    }

    public int I(float f16) {
        return getLayout().getLineForVertical((int) (Math.min((getHeight() - getTotalPaddingBottom()) - 1, Math.max(0.0f, f16 - getTotalPaddingTop())) + getScrollY()));
    }

    public int J(float f16, float f17) {
        if (getLayout() == null) {
            return -1;
        }
        return getLayout().getOffsetForHorizontal(I(f17), B(f16));
    }

    public int K(boolean z16) {
        int extendedPaddingTop;
        int extendedPaddingBottom;
        Layout layout;
        int i16 = this.T & 112;
        Layout layout2 = this.M;
        if (!z16 && this.A.length() == 0 && (layout = this.F) != null) {
            layout2 = layout;
        }
        if (i16 != 48) {
            if (layout2 == this.F) {
                extendedPaddingTop = getCompoundPaddingTop();
                extendedPaddingBottom = getCompoundPaddingBottom();
            } else {
                extendedPaddingTop = getExtendedPaddingTop();
                extendedPaddingBottom = getExtendedPaddingBottom();
            }
            int measuredHeight = getMeasuredHeight() - (extendedPaddingTop + extendedPaddingBottom);
            int height = layout2.getHeight();
            if (height < measuredHeight) {
                int i17 = measuredHeight - height;
                return i16 == 80 ? i17 : i17 >> 1;
            }
        }
        return 0;
    }

    public boolean L() {
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        return selectionStart >= 0 && selectionEnd > 0 && selectionStart != selectionEnd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1060:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:1077:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:1083:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:1090:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:1109:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:1111:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:1130:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:1174:0x0900  */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:1199:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:1206:0x099d  */
    /* JADX WARN: Removed duplicated region for block: B:1214:0x09af  */
    /* JADX WARN: Removed duplicated region for block: B:1216:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:1219:0x09b8  */
    /* JADX WARN: Removed duplicated region for block: B:1221:0x09bf  */
    /* JADX WARN: Removed duplicated region for block: B:1223:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:1225:0x09cd  */
    /* JADX WARN: Removed duplicated region for block: B:1228:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:1230:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:1234:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:1237:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:1242:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:1244:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:1246:0x0a2b  */
    /* JADX WARN: Removed duplicated region for block: B:1249:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:1268:0x0a72  */
    /* JADX WARN: Removed duplicated region for block: B:1269:0x0a81  */
    /* JADX WARN: Removed duplicated region for block: B:1272:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:1278:0x0a9d  */
    /* JADX WARN: Removed duplicated region for block: B:1281:0x0aab  */
    /* JADX WARN: Removed duplicated region for block: B:1284:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:1287:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:1290:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:1293:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:1327:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(android.content.Context r63, android.util.AttributeSet r64, int r65, int r66) throws android.content.res.Resources.NotFoundException, java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 2765
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.M(android.content.Context, android.util.AttributeSet, int, int):void");
    }

    public final void N(int i16, int i17, int i18) {
        Drawable drawable;
        if (i16 >= 0 || i17 >= 0 || i18 >= 0) {
            int iMin = Math.min(Math.min(i16, i17), i18);
            int iMax = Math.max(Math.max(i16, i17), i18);
            Layout layout = this.M;
            if (layout == null) {
                invalidate();
                return;
            }
            int lineForOffset = layout.getLineForOffset(iMin);
            int lineTop = this.M.getLineTop(lineForOffset);
            if (lineForOffset > 0) {
                lineTop -= this.M.getLineDescent(lineForOffset - 1);
            }
            int lineBottom = this.M.getLineBottom(iMin == iMax ? lineForOffset : this.M.getLineForOffset(iMax));
            e0 e0Var = this.Z1;
            if (e0Var != null && (drawable = e0Var.F) != null) {
                Rect bounds = drawable.getBounds();
                lineTop = Math.min(lineTop, bounds.top);
                lineBottom = Math.max(lineBottom, bounds.bottom);
            }
            int compoundPaddingLeft = getCompoundPaddingLeft();
            int extendedPaddingTop = getExtendedPaddingTop() + K(true);
            invalidate(getScrollX() + compoundPaddingLeft, lineTop + extendedPaddingTop, getScrollY() + (getWidth() - getCompoundPaddingRight()), extendedPaddingTop + lineBottom);
        }
    }

    public void O() {
        if (this.O1) {
            int selectionEnd = getSelectionEnd();
            N(selectionEnd, selectionEnd, selectionEnd);
            return;
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int extendedPaddingTop = getExtendedPaddingTop() + K(true);
        Drawable drawable = this.Z1.F;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            invalidate(bounds.left + compoundPaddingLeft, bounds.top + extendedPaddingTop, bounds.right + compoundPaddingLeft, bounds.bottom + extendedPaddingTop);
            return;
        }
        RectF rectF = f198183i2;
        synchronized (rectF) {
            float fCeil = (float) Math.ceil(this.K.getStrokeWidth());
            if (fCeil < 1.0f) {
                fCeil = 1.0f;
            }
            float f16 = fCeil / 2.0f;
            this.M1.computeBounds(rectF, false);
            float f17 = compoundPaddingLeft;
            float f18 = extendedPaddingTop;
            invalidate((int) Math.floor((rectF.left + f17) - f16), (int) Math.floor((rectF.top + f18) - f16), (int) Math.ceil(f17 + rectF.right + f16), (int) Math.ceil(f18 + rectF.bottom + f16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean P(android.view.MotionEvent r6, boolean r7) {
        /*
            r5 = this;
            int r0 = r5.X1
            r1 = 0
            r2 = 1
            r3 = -1
            if (r0 != r3) goto L10
            int r0 = r6.getPointerId(r1)
            r5.X1 = r0
            r5.Y1 = r7
            goto L1c
        L10:
            int r4 = r6.getPointerId(r1)
            if (r0 == r4) goto L1c
            boolean r0 = r5.Y1
            if (r0 == 0) goto L1d
            if (r7 == 0) goto L1d
        L1c:
            r1 = r2
        L1d:
            int r7 = r6.getActionMasked()
            if (r7 == r2) goto L2a
            int r6 = r6.getActionMasked()
            r7 = 3
            if (r6 != r7) goto L2c
        L2a:
            r5.X1 = r3
        L2c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.P(android.view.MotionEvent, boolean):boolean");
    }

    public boolean Q() {
        String str;
        return getReuseItems().size() > 0 && (str = Build.BRAND) != null && getReuseBrands().contains(str.toLowerCase());
    }

    public boolean S(float f16, float f17) {
        float[] fArr = f198182h2;
        synchronized (fArr) {
            fArr[0] = f16;
            fArr[1] = f17;
            View view = this;
            while (view != null) {
                if (view != this) {
                    fArr[0] = fArr[0] - view.getScrollX();
                    fArr[1] = fArr[1] - view.getScrollY();
                }
                float f18 = fArr[0];
                if (f18 >= 0.0f && fArr[1] >= 0.0f && f18 <= view.getWidth() && fArr[1] <= view.getHeight()) {
                    if (!view.getMatrix().isIdentity()) {
                        view.getMatrix().mapPoints(fArr);
                    }
                    fArr[0] = fArr[0] + view.getLeft();
                    fArr[1] = fArr[1] + view.getTop();
                    Object parent = view.getParent();
                    view = parent instanceof View ? (View) parent : null;
                }
                return false;
            }
            return true;
        }
    }

    public boolean T() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return false;
        }
        int i16 = e0Var.f218756p;
        if ((i16 & 15) != 1 || (524288 & i16) > 0) {
            return false;
        }
        int i17 = i16 & 4080;
        return i17 == 0 || i17 == 48 || i17 == 80 || i17 == 64 || i17 == 160;
    }

    public boolean U() {
        return (this.A instanceof Editable) && onCheckIsTextEditor() && isEnabled();
    }

    public boolean V() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return false;
        }
        return e0Var.f218764x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0142  */
    /* JADX WARN: Type inference failed for: r13v2, types: [android.text.Layout] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void W(int r34, int r35, android.text.BoringLayout.Metrics r36, android.text.BoringLayout.Metrics r37, int r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.W(int, int, android.text.BoringLayout$Metrics, android.text.BoringLayout$Metrics, int, boolean):void");
    }

    public void X() {
        Layout layout = this.M;
        if ((layout instanceof BoringLayout) && this.G1 == null) {
            this.G1 = (BoringLayout) layout;
        }
        Layout layout2 = this.F;
        if ((layout2 instanceof BoringLayout) && this.H1 == null) {
            this.H1 = (BoringLayout) layout2;
        }
        this.F1 = null;
        this.E1 = null;
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.z();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Y(int i16) throws NoSuchMethodException, SecurityException {
        Object objInvoke;
        e0 e0Var = this.Z1;
        r rVar = e0Var == null ? null : e0Var.f218750j;
        if (rVar != null) {
            h hVar = rVar.f218880f;
            if (hVar != null) {
                if (this instanceof d55.g ? ((i) hVar).f208222a.a((d55.g) this, i16, null) : false) {
                    return;
                }
            }
            if (i16 == 5) {
                View viewFocusSearch = focusSearch(2);
                if (viewFocusSearch != null && !viewFocusSearch.requestFocus(2)) {
                    throw new IllegalStateException("focus search returned a view that wasn't able to take focus!");
                }
                return;
            }
            if (i16 == 7) {
                View viewFocusSearch2 = focusSearch(1);
                if (viewFocusSearch2 != null && !viewFocusSearch2.requestFocus(1)) {
                    throw new IllegalStateException("focus search returned a view that wasn't able to take focus!");
                }
                return;
            }
            if (i16 == 6) {
                InputMethodManager inputMethodManager = getInputMethodManager();
                if (inputMethodManager == null || !inputMethodManager.isActive(this)) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                return;
            }
        }
        Class<?>[] clsArr = new Class[0];
        Method declaredMethod = null;
        for (Class<?> superclass = getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                declaredMethod = superclass.getDeclaredMethod("getViewRootImpl", clsArr);
            } catch (Throwable unused) {
            }
        }
        if (declaredMethod == null) {
            new Throwable("MB getViewRootImpl");
        }
        Object[] objArr = new Object[0];
        try {
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(this, objArr);
        } catch (Throwable unused2) {
            objInvoke = null;
        }
        if (objInvoke != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            Class<?>[] clsArr2 = {KeyEvent.class};
            Method declaredMethod2 = null;
            for (Class<?> superclass2 = objInvoke.getClass(); superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                try {
                    declaredMethod2 = superclass2.getDeclaredMethod("dispatchKeyFromIme", clsArr2);
                } catch (Throwable unused3) {
                }
            }
            if (declaredMethod2 == null) {
                new Throwable("MB dispatchKeyFromIme");
            }
            Method method = declaredMethod2;
            Object[] objArr2 = {new KeyEvent(jUptimeMillis, jUptimeMillis, 0, 66, 0, 0, -1, 0, 22)};
            try {
                method.setAccessible(true);
                method.invoke(objInvoke, objArr2);
            } catch (Throwable unused4) {
            }
            Class<?>[] clsArr3 = {KeyEvent.class};
            Method declaredMethod3 = null;
            for (Class<?> superclass3 = objInvoke.getClass(); superclass3 != Object.class; superclass3 = superclass3.getSuperclass()) {
                try {
                    declaredMethod3 = superclass3.getDeclaredMethod("dispatchKeyFromIme", clsArr3);
                } catch (Throwable unused5) {
                }
            }
            if (declaredMethod3 == null) {
                new Throwable("MB dispatchKeyFromIme");
            }
            Method method2 = declaredMethod3;
            Object[] objArr3 = {new KeyEvent(SystemClock.uptimeMillis(), jUptimeMillis, 1, 66, 0, 0, -1, 0, 22)};
            try {
                method2.setAccessible(true);
                method2.invoke(objInvoke, objArr3);
            } catch (Throwable unused6) {
            }
        }
    }

    public boolean Z(String str, Bundle bundle) {
        return false;
    }

    public void a0(int i16, int i17) {
        sendAccessibilityEvent(8192);
    }

    @Override // android.view.View
    public void addExtraDataToAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        RectF characterBounds;
        CustomTextView customTextView = this;
        if (bundle == null || !str.equals("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            return;
        }
        int i16 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i17 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i17 <= 0 || i16 < 0 || i16 >= customTextView.A.length()) {
            m2.e("cmEdit.CMTextView", "Invalid arguments for accessibility character locations", null);
            return;
        }
        RectF[] rectFArr = new RectF[i17];
        CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();
        int i18 = i16 + i17;
        float compoundPaddingLeft = getCompoundPaddingLeft() - getScrollX();
        float fX0 = x0();
        int lineForOffset = customTextView.M.getLineForOffset(i16);
        int lineForOffset2 = customTextView.M.getLineForOffset(i18 - 1);
        int i19 = lineForOffset;
        while (i19 <= lineForOffset2) {
            int lineStart = customTextView.M.getLineStart(i19);
            int lineEnd = customTextView.M.getLineEnd(i19);
            int iMax = Math.max(lineStart, i16);
            int iMin = Math.min(lineEnd, i18);
            boolean z16 = customTextView.M.getParagraphDirection(i19) == 1;
            float[] fArr = new float[iMin - iMax];
            customTextView.M.getPaint().getTextWidths(customTextView.C, iMax, iMin, fArr);
            float lineTop = customTextView.M.getLineTop(i19);
            float lineBottom = customTextView.M.getLineBottom(i19);
            int i26 = i18;
            int i27 = iMax;
            while (i27 < iMin) {
                float f16 = fArr[i27 - iMax];
                float[] fArr2 = fArr;
                boolean zIsRtlCharAt = customTextView.M.isRtlCharAt(i27);
                int i28 = iMin;
                float primaryHorizontal = customTextView.M.getPrimaryHorizontal(i27);
                int i29 = iMax;
                float secondaryHorizontal = customTextView.M.getSecondaryHorizontal(i27);
                if (!z16) {
                    if (zIsRtlCharAt) {
                        secondaryHorizontal = primaryHorizontal - f16;
                    } else {
                        primaryHorizontal = secondaryHorizontal + f16;
                    }
                    float f17 = secondaryHorizontal;
                    secondaryHorizontal = primaryHorizontal;
                    primaryHorizontal = f17;
                } else if (zIsRtlCharAt) {
                    primaryHorizontal = secondaryHorizontal - f16;
                } else {
                    secondaryHorizontal = f16 + primaryHorizontal;
                }
                float f18 = primaryHorizontal + compoundPaddingLeft;
                float f19 = secondaryHorizontal + compoundPaddingLeft;
                int i36 = i19;
                float f26 = lineTop + fX0;
                float f27 = lineTop;
                float f28 = lineBottom + fX0;
                boolean zS = customTextView.S(f18, f26);
                boolean zS2 = customTextView.S(f19, f28);
                int i37 = (zS || zS2) ? 1 : 0;
                if (!zS || !zS2) {
                    i37 |= 2;
                }
                if (zIsRtlCharAt) {
                    i37 |= 4;
                }
                builder.addCharacterBounds(i27, f18, f26, f19, f28, i37);
                i27++;
                customTextView = this;
                fX0 = fX0;
                i19 = i36;
                fArr = fArr2;
                iMin = i28;
                iMax = i29;
                lineTop = f27;
                lineBottom = lineBottom;
                lineForOffset2 = lineForOffset2;
            }
            i19++;
            customTextView = this;
            i18 = i26;
        }
        CursorAnchorInfo cursorAnchorInfoBuild = builder.setMatrix(null).build();
        for (int i38 = 0; i38 < i17; i38++) {
            int i39 = i16 + i38;
            if ((cursorAnchorInfoBuild.getCharacterBoundsFlags(i39) & 1) == 1 && (characterBounds = cursorAnchorInfoBuild.getCharacterBounds(i39)) != null) {
                rectFArr[i38] = characterBounds;
            }
        }
        accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
    }

    public final void append(CharSequence charSequence) {
        int length = charSequence.length();
        CharSequence charSequence2 = this.A;
        if (!(charSequence2 instanceof Editable)) {
            m0(charSequence2, TextView.BufferType.EDITABLE);
        }
        ((Editable) this.A).append(charSequence, 0, length);
        int i16 = this.V;
        if (i16 == 0 || !Linkify.addLinks(this.B, i16) || !this.W || u0()) {
            return;
        }
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // android.view.View
    public void autofill(AutofillValue autofillValue) {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 26 || (autofillValue.isText() && U())) {
            n0(i16 >= 26 ? autofillValue.getTextValue() : null, this.D, true, 0);
            CharSequence text = getText();
            if (text instanceof Spannable) {
                Selection.setSelection((Spannable) text, text.length());
                return;
            }
            return;
        }
        m2.s("cmEdit.CMTextView", autofillValue + " could not be autofilled into " + this, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x011d A[FALL_THROUGH, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b0(int r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.b0(int):boolean");
    }

    public final void c0() {
        if (this.f198214s) {
            return;
        }
        getViewTreeObserver().addOnPreDrawListener(this);
        this.f198214s = true;
    }

    @Override // android.view.View
    public void cancelLongPress() {
        super.cancelLongPress();
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.f218758r = true;
        }
    }

    public void clearComposingText() {
        if (this.A instanceof Spannable) {
            BaseInputConnection.removeComposingSpans(this.B);
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        Layout layout = this.M;
        return layout != null ? (this.f198226x1 && (this.T & 7) == 3) ? (int) layout.getLineWidth(0) : layout.getWidth() : super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        Scroller scroller = this.D1;
        if (scroller == null || !scroller.computeScrollOffset()) {
            return;
        }
        postInvalidate();
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return (getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom();
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        Layout layout = this.M;
        return layout != null ? layout.getHeight() : super.computeVerticalScrollRange();
    }

    public final void d0(int i16, int i17, Class cls) {
        CharSequence charSequence = this.A;
        if (charSequence instanceof Editable) {
            Editable editable = (Editable) charSequence;
            Object[] spans = editable.getSpans(i16, i17, cls);
            int length = spans.length;
            for (int i18 = 0; i18 < length; i18++) {
                int spanStart = editable.getSpanStart(spans[i18]);
                if (editable.getSpanEnd(spans[i18]) == i16 || spanStart == i17) {
                    return;
                }
                editable.removeSpan(spans[i18]);
            }
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f16, float f17) {
        super.drawableHotspotChanged(f16, f17);
        g gVar = this.f198230z;
        if (gVar != null) {
            for (Drawable drawable : gVar.f218777b) {
                if (drawable != null) {
                    drawable.setHotspot(f16, f17);
                }
            }
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        super.drawableStateChanged();
        ColorStateList colorStateList3 = this.f198193d;
        if ((colorStateList3 != null && colorStateList3.isStateful()) || (((colorStateList = this.f198195e) != null && colorStateList.isStateful()) || ((colorStateList2 = this.f198197f) != null && colorStateList2.isStateful()))) {
            w0();
        }
        if (this.f198230z != null) {
            int[] drawableState = getDrawableState();
            for (Drawable drawable : this.f198230z.f218777b) {
                if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
                    invalidateDrawable(drawable);
                }
            }
        }
    }

    public CharSequence e0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spannable spannableNewSpannable = charSequence instanceof Spannable ? (Spannable) charSequence : this.f198205n.newSpannable(charSequence);
        SuggestionSpan[] suggestionSpanArr = (SuggestionSpan[]) spannableNewSpannable.getSpans(0, charSequence.length(), SuggestionSpan.class);
        if (suggestionSpanArr.length == 0) {
            return charSequence;
        }
        for (SuggestionSpan suggestionSpan : suggestionSpanArr) {
            spannableNewSpannable.removeSpan(suggestionSpan);
        }
        return spannableNewSpannable;
    }

    public final void f0(Typeface typeface, int i16, int i17) {
        if (i17 < 0) {
            o0(typeface, i16);
        } else {
            Math.min(1000, i17);
            o0(typeface, i16);
        }
    }

    @Override // android.view.View
    public void findViewsWithText(ArrayList arrayList, CharSequence charSequence, int i16) {
        super.findViewsWithText(arrayList, charSequence, i16);
        if (arrayList.contains(this) || (i16 & 1) == 0 || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.A)) {
            return;
        }
        if (this.A.toString().toLowerCase().contains(charSequence.toString().toLowerCase())) {
            arrayList.add(this);
        }
    }

    @Override // android.view.View
    public View focusSearch(int i16) {
        try {
            return super.focusSearch(i16);
        } catch (Throwable th6) {
            m2.e("cmEdit.CMTextView", "focusSearch err", th6);
            return null;
        }
    }

    public ViewParent g() {
        return getParent();
    }

    public boolean g0() {
        e0 e0Var = this.Z1;
        if (e0Var != null && e0Var != null) {
            e0Var.U.removeCallbacks(e0Var.V);
            f55.g gVar = e0Var.Z;
            if (gVar != null) {
                try {
                    gVar.f226049i.getEditor().n().b(gVar.f226055o);
                    gVar.f226041a.dismiss();
                } catch (Throwable unused) {
                }
            }
            ActionMode actionMode = e0Var.f218743c;
            if (actionMode != null) {
                actionMode.hide(500);
            }
        }
        int length = this.A.length();
        Selection.setSelection(this.B, 0, length);
        return length > 0;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return CustomTextView.class.getName();
    }

    public int getAccessibilitySelectionEnd() {
        return getSelectionEnd();
    }

    public int getAccessibilitySelectionStart() {
        return getSelectionStart();
    }

    public TextView getAdaptText() {
        return this.f198190a2;
    }

    @Override // android.view.View
    public int getAutofillType() {
        return U() ? 1 : 0;
    }

    @Override // android.view.View
    public AutofillValue getAutofillValue() {
        if (!U()) {
            return null;
        }
        CharSequence charSequenceB = h55.b.b(getText());
        if (Build.VERSION.SDK_INT >= 26) {
            return AutofillValue.forText(charSequenceB);
        }
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.M == null ? super.getBaseline() : getBaselineOffset() + this.M.getLineBaseline(0);
    }

    public int getBaselineOffset() {
        return getExtendedPaddingTop() + ((this.T & 112) != 48 ? K(true) : 0);
    }

    @Override // android.view.View
    public int getBottomPaddingOffset() {
        return (int) Math.max(0.0f, this.f198210q + this.f198206o);
    }

    public int getCompoundDrawablePadding() {
        g gVar = this.f198230z;
        if (gVar != null) {
            return gVar.f218794s;
        }
        return 0;
    }

    public BlendMode getCompoundDrawableTintBlendMode() {
        g gVar = this.f198230z;
        if (gVar != null) {
            return gVar.f218779d;
        }
        return null;
    }

    public ColorStateList getCompoundDrawableTintList() {
        g gVar = this.f198230z;
        if (gVar != null) {
            return gVar.f218778c;
        }
        return null;
    }

    public PorterDuff.Mode getCompoundDrawableTintMode() {
        return null;
    }

    public Drawable[] getCompoundDrawables() {
        g gVar = this.f198230z;
        return gVar != null ? (Drawable[]) gVar.f218777b.clone() : new Drawable[]{null, null, null, null};
    }

    public Drawable[] getCompoundDrawablesRelative() {
        g gVar = this.f198230z;
        if (gVar == null) {
            return new Drawable[]{null, null, null, null};
        }
        Drawable[] drawableArr = gVar.f218777b;
        return new Drawable[]{gVar.f218782g, drawableArr[1], gVar.f218783h, drawableArr[3]};
    }

    public int getCompoundPaddingBottom() {
        g gVar = this.f198230z;
        return (gVar == null || gVar.f218777b[3] == null) ? getPaddingBottom() : getPaddingBottom() + gVar.f218794s + gVar.f218787l;
    }

    public int getCompoundPaddingEnd() {
        return getLayoutDirection() != 1 ? getCompoundPaddingRight() : getCompoundPaddingLeft();
    }

    public int getCompoundPaddingLeft() {
        g gVar = this.f198230z;
        return (gVar == null || gVar.f218777b[0] == null) ? getPaddingLeft() : getPaddingLeft() + gVar.f218794s + gVar.f218788m;
    }

    public int getCompoundPaddingRight() {
        g gVar = this.f198230z;
        return (gVar == null || gVar.f218777b[2] == null) ? getPaddingRight() : getPaddingRight() + gVar.f218794s + gVar.f218789n;
    }

    public int getCompoundPaddingStart() {
        return getLayoutDirection() != 1 ? getCompoundPaddingLeft() : getCompoundPaddingRight();
    }

    public int getCompoundPaddingTop() {
        g gVar = this.f198230z;
        return (gVar == null || gVar.f218777b[1] == null) ? getPaddingTop() : getPaddingTop() + gVar.f218794s + gVar.f218786k;
    }

    public final int getCurrentHintTextColor() {
        return this.f198195e != null ? this.f198201h : this.f198199g;
    }

    public final int getCurrentTextColor() {
        return this.f198199g;
    }

    public ActionMode.Callback getCustomInsertionActionModeCallback() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return null;
        }
        return e0Var.L;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return null;
        }
        return e0Var.K;
    }

    public boolean getDefaultEditable() {
        return false;
    }

    public g55.a getDefaultMovementMethod() {
        return null;
    }

    public Editable getEditableText() {
        CharSequence charSequence = this.A;
        if (charSequence instanceof Editable) {
            return (Editable) charSequence;
        }
        return null;
    }

    public e0 getEditor() {
        return this.Z1;
    }

    @ViewDebug.ExportedProperty
    public TextUtils.TruncateAt getEllipsize() {
        return this.f198227y;
    }

    public int getExtendedPaddingBottom() {
        if (this.f198203l1 != 1) {
            return getCompoundPaddingBottom();
        }
        if (this.M == null) {
            s();
        }
        if (this.M.getLineCount() <= this.f198228y0) {
            return getCompoundPaddingBottom();
        }
        int compoundPaddingTop = getCompoundPaddingTop();
        int compoundPaddingBottom = getCompoundPaddingBottom();
        int height = (getHeight() - compoundPaddingTop) - compoundPaddingBottom;
        int lineTop = this.M.getLineTop(this.f198228y0);
        if (lineTop >= height) {
            return compoundPaddingBottom;
        }
        int i16 = this.T & 112;
        return i16 == 48 ? (compoundPaddingBottom + height) - lineTop : i16 == 80 ? compoundPaddingBottom : compoundPaddingBottom + ((height - lineTop) / 2);
    }

    public int getExtendedPaddingTop() {
        int i16;
        if (this.f198203l1 != 1) {
            return getCompoundPaddingTop();
        }
        if (this.M == null) {
            s();
        }
        if (this.M.getLineCount() <= this.f198228y0) {
            return getCompoundPaddingTop();
        }
        int compoundPaddingTop = getCompoundPaddingTop();
        int height = (getHeight() - compoundPaddingTop) - getCompoundPaddingBottom();
        int lineTop = this.M.getLineTop(this.f198228y0);
        return (lineTop < height && (i16 = this.T & 112) != 48) ? i16 == 80 ? (compoundPaddingTop + height) - lineTop : compoundPaddingTop + ((height - lineTop) / 2) : compoundPaddingTop;
    }

    public InputFilter[] getFilters() {
        return this.J1;
    }

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.M == null) {
            super.getFocusedRect(rect);
            return;
        }
        int selectionEnd = getSelectionEnd();
        if (selectionEnd < 0) {
            super.getFocusedRect(rect);
            return;
        }
        int selectionStart = getSelectionStart();
        if (selectionStart < 0 || selectionStart >= selectionEnd) {
            int lineForOffset = this.M.getLineForOffset(selectionEnd);
            rect.top = this.M.getLineTop(lineForOffset);
            rect.bottom = this.M.getLineBottom(lineForOffset);
            int primaryHorizontal = ((int) this.M.getPrimaryHorizontal(selectionEnd)) - 2;
            rect.left = primaryHorizontal;
            rect.right = primaryHorizontal + 4;
        } else {
            int lineForOffset2 = this.M.getLineForOffset(selectionStart);
            int lineForOffset3 = this.M.getLineForOffset(selectionEnd);
            rect.top = this.M.getLineTop(lineForOffset2);
            rect.bottom = this.M.getLineBottom(lineForOffset3);
            if (lineForOffset2 == lineForOffset3) {
                rect.left = (int) this.M.getPrimaryHorizontal(selectionStart);
                rect.right = (int) this.M.getPrimaryHorizontal(selectionEnd);
            } else {
                if (this.O1) {
                    if (this.M1 == null) {
                        this.M1 = new Path();
                    }
                    this.M1.reset();
                    this.M.getSelectionPath(selectionStart, selectionEnd, this.M1);
                    this.O1 = false;
                }
                RectF rectF = f198183i2;
                synchronized (rectF) {
                    this.M1.computeBounds(rectF, true);
                    rect.left = ((int) rectF.left) - 1;
                    rect.right = ((int) rectF.right) + 1;
                }
            }
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int extendedPaddingTop = getExtendedPaddingTop();
        if ((this.T & 112) != 48) {
            extendedPaddingTop += K(false);
        }
        rect.offset(compoundPaddingLeft, extendedPaddingTop);
        rect.bottom += getExtendedPaddingBottom();
    }

    public String getFontFeatureSettings() {
        return this.K.getFontFeatureSettings();
    }

    public String getFontVariationSettings() {
        return Build.VERSION.SDK_INT >= 26 ? this.K.getFontVariationSettings() : "";
    }

    public boolean getFreezesText() {
        return this.f198202i;
    }

    public int getGravity() {
        return this.T;
    }

    public int getHighlightColor() {
        return this.L1;
    }

    @ViewDebug.CapturedViewProperty
    public CharSequence getHint() {
        return this.E;
    }

    public final ColorStateList getHintTextColors() {
        return this.f198195e;
    }

    public int getHorizontalOffsetForDrawables() {
        return 0;
    }

    public boolean getHorizontallyScrolling() {
        return this.U;
    }

    public int getImeActionId() {
        r rVar;
        e0 e0Var = this.Z1;
        if (e0Var == null || (rVar = e0Var.f218750j) == null) {
            return 0;
        }
        return rVar.f218878d;
    }

    public CharSequence getImeActionLabel() {
        r rVar;
        e0 e0Var = this.Z1;
        if (e0Var == null || (rVar = e0Var.f218750j) == null) {
            return null;
        }
        return rVar.f218877c;
    }

    public LocaleList getImeHintLocales() {
        r rVar;
        e0 e0Var = this.Z1;
        if (e0Var == null || (rVar = e0Var.f218750j) == null) {
            return null;
        }
        return rVar.f218882h;
    }

    public int getImeOptions() {
        r rVar;
        e0 e0Var = this.Z1;
        if (e0Var == null || (rVar = e0Var.f218750j) == null) {
            return 0;
        }
        return rVar.f218875a;
    }

    public boolean getIncludeFontPadding() {
        return this.f198231z1;
    }

    public Bundle getInputExtras(boolean z16) {
        if (this.Z1 == null && !z16) {
            return null;
        }
        C();
        e0 e0Var = this.Z1;
        if (e0Var.f218750j == null) {
            if (!z16) {
                return null;
            }
            e0Var.d();
        }
        r rVar = this.Z1.f218750j;
        if (rVar.f218879e == null) {
            if (!z16) {
                return null;
            }
            rVar.f218879e = new Bundle();
        }
        return this.Z1.f218750j.f218879e;
    }

    public int getInputType() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return 0;
        }
        return e0Var.f218756p;
    }

    public CharSequence getIterableTextForAccessibility() {
        return this.A;
    }

    public final KeyListener getKeyListener() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return null;
        }
        return e0Var.f218755o;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public final Layout getLayout() {
        return this.M;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (getLineCount() != 1) {
            return super.getLeftFadingEdgeStrength();
        }
        float lineLeft = getLayout().getLineLeft(0);
        if (lineLeft > getScrollX()) {
            return 0.0f;
        }
        float scrollX = getScrollX();
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        if (horizontalFadingEdgeLength == 0) {
            return 0.0f;
        }
        float fAbs = Math.abs(scrollX - lineLeft);
        float f16 = horizontalFadingEdgeLength;
        if (fAbs > f16) {
            return 1.0f;
        }
        return fAbs / f16;
    }

    @Override // android.view.View
    public int getLeftPaddingOffset() {
        return (getCompoundPaddingLeft() - getPaddingLeft()) + ((int) Math.min(0.0f, this.f198207p - this.f198206o));
    }

    public float getLetterSpacing() {
        return this.K.getLetterSpacing();
    }

    public int getLineCount() {
        Layout layout = this.M;
        if (layout != null) {
            return layout.getLineCount();
        }
        return 0;
    }

    public int getLineHeight() {
        return (int) ((((long) (((this.K.getFontMetricsInt(null) * this.f198208p0) + this.f198225x0) * 1.6777216E7f)) + 8388608) >> 24);
    }

    public float getLineSpacingExtra() {
        return this.f198225x0;
    }

    public float getLineSpacingMultiplier() {
        return this.f198208p0;
    }

    public final ColorStateList getLinkTextColors() {
        return this.f198197f;
    }

    public final boolean getLinksClickable() {
        return this.W;
    }

    public int getMaxEms() {
        if (this.f198219u1 == 1) {
            return this.f198217t1;
        }
        return -1;
    }

    public int getMaxHeight() {
        if (this.f198203l1 == 2) {
            return this.f198228y0;
        }
        return -1;
    }

    public int getMaxLines() {
        if (this.f198203l1 == 1) {
            return this.f198228y0;
        }
        return -1;
    }

    public int getMaxWidth() {
        if (this.f198219u1 == 2) {
            return this.f198217t1;
        }
        return -1;
    }

    public u getMenuCallback() {
        return this.f198196e2;
    }

    public int getMinEms() {
        if (this.f198223w1 == 1) {
            return this.f198221v1;
        }
        return -1;
    }

    public int getMinHeight() {
        if (this.f198211q1 == 2) {
            return this.f198209p1;
        }
        return -1;
    }

    public int getMinLines() {
        if (this.f198211q1 == 1) {
            return this.f198209p1;
        }
        return -1;
    }

    public int getMinWidth() {
        if (this.f198223w1 == 2) {
            return this.f198221v1;
        }
        return -1;
    }

    public final g55.a getMovementMethod() {
        return this.G;
    }

    public TextPaint getPaint() {
        return this.K;
    }

    public int getPaintFlags() {
        return this.K.getFlags();
    }

    public String getPrivateImeOptions() {
        r rVar;
        e0 e0Var = this.Z1;
        if (e0Var == null || (rVar = e0Var.f218750j) == null) {
            return null;
        }
        return rVar.f218876b;
    }

    public Set<String> getReuseBrands() {
        return this.f198200g2;
    }

    public Set<String> getReuseItems() {
        return this.f198198f2;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength;
        if (getLineCount() != 1) {
            return super.getRightFadingEdgeStrength();
        }
        float scrollX = getScrollX() + ((getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight());
        float lineRight = getLayout().getLineRight(0);
        if (lineRight < scrollX || (horizontalFadingEdgeLength = getHorizontalFadingEdgeLength()) == 0) {
            return 0.0f;
        }
        float fAbs = Math.abs(scrollX - lineRight);
        float f16 = horizontalFadingEdgeLength;
        if (fAbs > f16) {
            return 1.0f;
        }
        return fAbs / f16;
    }

    @Override // android.view.View
    public int getRightPaddingOffset() {
        return (-(getCompoundPaddingRight() - getPaddingRight())) + ((int) Math.max(0.0f, this.f198207p + this.f198206o));
    }

    @ViewDebug.ExportedProperty(category = MimeTypes.BASE_TYPE_TEXT)
    public float getScaledTextSize() {
        return this.K.getTextSize() / this.K.density;
    }

    public String getSelectedText() {
        if (!L()) {
            return null;
        }
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        CharSequence charSequence = this.A;
        return String.valueOf(selectionStart > selectionEnd ? charSequence.subSequence(selectionEnd, selectionStart) : charSequence.subSequence(selectionStart, selectionEnd));
    }

    @ViewDebug.ExportedProperty(category = MimeTypes.BASE_TYPE_TEXT)
    public int getSelectionEnd() {
        return Selection.getSelectionEnd(getText());
    }

    @ViewDebug.ExportedProperty(category = MimeTypes.BASE_TYPE_TEXT)
    public int getSelectionStart() {
        return Selection.getSelectionStart(getText());
    }

    public int getShadowColor() {
        return this.f198212r;
    }

    public float getShadowDx() {
        return this.f198207p;
    }

    public float getShadowDy() {
        return this.f198210q;
    }

    public float getShadowRadius() {
        return this.f198206o;
    }

    public final boolean getShowSoftInputOnFocus() {
        e0 e0Var = this.Z1;
        return e0Var == null || e0Var.f218766z;
    }

    public Locale getSpellCheckerLocale() {
        AsyncTask.execute(new d(this));
        return null;
    }

    @ViewDebug.CapturedViewProperty
    public CharSequence getText() {
        return this.A;
    }

    public TextClassificationContext getTextClassificationContext() {
        return this.f198222w;
    }

    public final TextClassificationManager getTextClassificationManagerForUser() {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        getContext().getPackageName();
        return (TextClassificationManager) (this.K1 == null ? getContext().getSystemService(TextClassificationManager.class) : null);
    }

    public TextClassifier getTextClassificationSession() {
        TextClassifier textClassifier;
        if (Build.VERSION.SDK_INT >= 28 && ((textClassifier = this.f198220v) == null || textClassifier.isDestroyed())) {
            TextClassificationManager textClassificationManagerForUser = getTextClassificationManagerForUser();
            if (textClassificationManagerForUser != null) {
                TextClassificationContext textClassificationContextBuild = new TextClassificationContext.Builder(getContext().getPackageName(), U() ? "edittext" : V() ? "textview" : "nosel-textview").build();
                this.f198222w = textClassificationContextBuild;
                if (this.f198218u == null) {
                    this.f198220v = textClassificationManagerForUser.createTextClassificationSession(textClassificationContextBuild);
                }
            } else {
                this.f198220v = TextClassifier.NO_OP;
            }
        }
        return this.f198220v;
    }

    public TextClassifier getTextClassifier() {
        if (this.f198218u == null) {
            TextClassificationManager textClassificationManagerForUser = getTextClassificationManagerForUser();
            if (textClassificationManagerForUser != null && Build.VERSION.SDK_INT >= 26) {
                return textClassificationManagerForUser.getTextClassifier();
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return TextClassifier.NO_OP;
            }
        }
        return this.f198218u;
    }

    public final ColorStateList getTextColors() {
        return this.f198193d;
    }

    public Drawable getTextCursorDrawable() {
        if (this.Q1 == null && this.P1 != 0) {
            this.Q1 = getContext().getDrawable(this.P1);
        }
        return this.Q1;
    }

    public TextDirectionHeuristic getTextDirectionHeuristic() {
        if (this.H instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        e0 e0Var = this.Z1;
        if (e0Var != null && (e0Var.f218756p & 15) == 3) {
            byte directionality = Character.getDirectionality((Build.VERSION.SDK_INT >= 28 ? DecimalFormatSymbols.getInstance(getTextLocale()).getDigitStrings()[0] : null).codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z16 = getLayoutDirection() == 1;
        switch (getTextDirection()) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z16) {
                    break;
                } else {
                    break;
                }
        }
        return TextDirectionHeuristics.LTR;
    }

    public Locale getTextLocale() {
        return this.K.getTextLocale();
    }

    public LocaleList getTextLocales() {
        return this.K.getTextLocales();
    }

    public float getTextScaleX() {
        return this.K.getTextScaleX();
    }

    public Drawable getTextSelectHandle() {
        if (this.W1 == null && this.V1 != 0) {
            this.W1 = getContext().getDrawable(com.tencent.mm.R.drawable.bt4);
        }
        return this.W1;
    }

    public Drawable getTextSelectHandleLeft() {
        if (this.S1 == null && this.R1 != 0) {
            this.S1 = getContext().getDrawable(com.tencent.mm.R.drawable.bt3);
        }
        return this.S1;
    }

    public Drawable getTextSelectHandleRight() {
        if (this.U1 == null && this.T1 != 0) {
            this.U1 = getContext().getDrawable(com.tencent.mm.R.drawable.bt5);
        }
        return this.U1;
    }

    public Locale getTextServicesLocale() {
        AsyncTask.execute(new d(this));
        return Locale.getDefault();
    }

    public final TextServicesManager getTextServicesManagerForUser() {
        return (TextServicesManager) (this.K1 == null ? getContext().getSystemService(TextServicesManager.class) : null);
    }

    @ViewDebug.ExportedProperty(category = MimeTypes.BASE_TYPE_TEXT)
    public float getTextSize() {
        return this.K.getTextSize();
    }

    public int getTextSizeUnit() {
        return this.P;
    }

    @Override // android.view.View
    public int getTopPaddingOffset() {
        return (int) Math.min(0.0f, this.f198210q - this.f198206o);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getTotalPaddingBottom() {
        /*
            r5 = this;
            int r0 = r5.getExtendedPaddingBottom()
            int r1 = r5.T
            r1 = r1 & 112(0x70, float:1.57E-43)
            android.text.Layout r2 = r5.M
            r3 = 80
            if (r1 == r3) goto L38
            android.text.Layout r3 = r5.F
            if (r2 != r3) goto L1b
            int r3 = r5.getCompoundPaddingTop()
            int r4 = r5.getCompoundPaddingBottom()
            goto L23
        L1b:
            int r3 = r5.getExtendedPaddingTop()
            int r4 = r5.getExtendedPaddingBottom()
        L23:
            int r3 = r3 + r4
            int r4 = r5.getMeasuredHeight()
            int r4 = r4 - r3
            int r2 = r2.getHeight()
            if (r2 >= r4) goto L38
            int r4 = r4 - r2
            r2 = 48
            if (r1 != r2) goto L35
            goto L39
        L35:
            int r4 = r4 >> 1
            goto L39
        L38:
            r4 = 0
        L39:
            int r0 = r0 + r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.getTotalPaddingBottom():int");
    }

    public int getTotalPaddingEnd() {
        return getCompoundPaddingEnd();
    }

    public int getTotalPaddingLeft() {
        return getCompoundPaddingLeft();
    }

    public int getTotalPaddingRight() {
        return getCompoundPaddingRight();
    }

    public int getTotalPaddingStart() {
        return getCompoundPaddingStart();
    }

    public int getTotalPaddingTop() {
        return getExtendedPaddingTop() + K(true);
    }

    public final TransformationMethod getTransformationMethod() {
        return this.H;
    }

    public CharSequence getTransformed() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.K.getTypeface();
    }

    @ViewDebug.ExportedProperty(category = MimeTypes.BASE_TYPE_TEXT, mapping = {@ViewDebug.IntToString(from = 0, to = "NORMAL"), @ViewDebug.IntToString(from = 1, to = "BOLD"), @ViewDebug.IntToString(from = 2, to = "ITALIC"), @ViewDebug.IntToString(from = 3, to = "BOLD_ITALIC")})
    public int getTypefaceStyle() {
        Typeface typeface = this.K.getTypeface();
        if (typeface != null) {
            return typeface.getStyle();
        }
        return 0;
    }

    public URLSpan[] getUrls() {
        CharSequence charSequence = this.A;
        return charSequence instanceof Spanned ? (URLSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), URLSpan.class) : new URLSpan[0];
    }

    public i55.b getWordIterator() {
        e0 e0Var = this.Z1;
        if (e0Var == null) {
            return null;
        }
        if (e0Var.Q == null) {
            e0Var.Q = new i55.b(e0Var.U.getTextServicesLocale());
        }
        return e0Var.Q;
    }

    public void h() {
        requestLayout();
    }

    public final void h0(CharSequence charSequence, int i16, int i17, int i18) {
        Class<?> cls;
        ArrayList arrayList = this.f198189J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                ((TextWatcher) arrayList.get(i19)).beforeTextChanged(charSequence, i16, i17, i18);
            }
        }
        try {
            cls = Class.forName("android.text.style.SpellCheckSpan");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            d0(i16, i16 + i17, cls);
        }
        d0(i16, i17 + i16, SuggestionSpan.class);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return ((getBackground() == null || getBackground().getCurrent() == null) && this.B == null && !L() && !isHorizontalFadingEdgeEnabled() && this.f198212r == 0) ? false : true;
    }

    public int i() {
        return getWidth();
    }

    public void i0(CharSequence charSequence, int i16, int i17, int i18) {
        ArrayList arrayList = this.f198189J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i19 = 0; i19 < size; i19++) {
                ((TextWatcher) arrayList.get(i19)).onTextChanged(charSequence, i16, i17, i18);
            }
        }
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.o().getClass();
            e0Var.S = true;
            e0Var.r();
            b0 b0Var = e0Var.f218742b;
            if (b0Var != null) {
                b0Var.g();
            }
            e0Var.J();
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        int bottom;
        int compoundPaddingTop;
        int i16;
        boolean z16 = false;
        if (verifyDrawable(drawable)) {
            Rect bounds = drawable.getBounds();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            g gVar = this.f198230z;
            if (gVar != null) {
                Drawable[] drawableArr = gVar.f218777b;
                if (drawable == drawableArr[0]) {
                    compoundPaddingTop = getCompoundPaddingTop();
                    int bottom2 = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - compoundPaddingTop;
                    scrollX += getPaddingLeft();
                    i16 = (bottom2 - gVar.f218792q) / 2;
                } else if (drawable == drawableArr[2]) {
                    compoundPaddingTop = getCompoundPaddingTop();
                    int bottom3 = ((getBottom() - getTop()) - getCompoundPaddingBottom()) - compoundPaddingTop;
                    scrollX += ((getRight() - getLeft()) - getPaddingRight()) - gVar.f218789n;
                    i16 = (bottom3 - gVar.f218793r) / 2;
                } else {
                    if (drawable == drawableArr[1]) {
                        int compoundPaddingLeft = getCompoundPaddingLeft();
                        scrollX += compoundPaddingLeft + (((((getRight() - getLeft()) - getCompoundPaddingRight()) - compoundPaddingLeft) - gVar.f218790o) / 2);
                        bottom = getPaddingTop();
                    } else if (drawable == drawableArr[3]) {
                        int compoundPaddingLeft2 = getCompoundPaddingLeft();
                        scrollX += compoundPaddingLeft2 + (((((getRight() - getLeft()) - getCompoundPaddingRight()) - compoundPaddingLeft2) - gVar.f218791p) / 2);
                        bottom = ((getBottom() - getTop()) - getPaddingBottom()) - gVar.f218787l;
                    }
                    scrollY += bottom;
                    z16 = true;
                }
                bottom = compoundPaddingTop + i16;
                scrollY += bottom;
                z16 = true;
            }
            if (z16) {
                invalidate(bounds.left + scrollX, bounds.top + scrollY, bounds.right + scrollX, bounds.bottom + scrollY);
            }
        }
        if (z16) {
            return;
        }
        super.invalidateDrawable(drawable);
    }

    @Override // android.view.View
    public boolean isPaddingOffsetRequired() {
        return (this.f198206o == 0.0f && this.f198230z == null) ? false : true;
    }

    public boolean j() {
        return requestFocus();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    public final void j0(Editable editable, InputFilter[] inputFilterArr) {
        ?? r06;
        e0 e0Var = this.Z1;
        if (e0Var == null || (r06 = e0Var.f218755o instanceof InputFilter) <= 0) {
            editable.setFilters(inputFilterArr);
            return;
        }
        InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + (r06 == true ? 1 : 0)];
        System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, inputFilterArr.length);
        if (r06 != 0) {
            inputFilterArr2[inputFilterArr.length + 0] = (InputFilter) this.Z1.f218755o;
        }
        editable.setFilters(inputFilterArr2);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        g gVar = this.f198230z;
        if (gVar != null) {
            for (Drawable drawable : gVar.f218777b) {
                if (drawable != null) {
                    drawable.jumpToCurrentState();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k0(int r8, boolean r9) {
        /*
            r7 = this;
            r0 = r8 & 15
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L2b
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r8
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            r0 = r8 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L15
            android.text.method.TextKeyListener$Capitalize r0 = android.text.method.TextKeyListener.Capitalize.CHARACTERS
            goto L25
        L15:
            r0 = r8 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L1c
            android.text.method.TextKeyListener$Capitalize r0 = android.text.method.TextKeyListener.Capitalize.WORDS
            goto L25
        L1c:
            r0 = r8 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L23
            android.text.method.TextKeyListener$Capitalize r0 = android.text.method.TextKeyListener.Capitalize.SENTENCES
            goto L25
        L23:
            android.text.method.TextKeyListener$Capitalize r0 = android.text.method.TextKeyListener.Capitalize.NONE
        L25:
            android.text.method.TextKeyListener r0 = android.text.method.TextKeyListener.getInstance(r2, r0)
            goto La1
        L2b:
            r3 = 2
            r4 = 26
            r5 = 0
            if (r0 != r3) goto L5f
            java.util.Locale r0 = r7.getCustomLocaleForKeyListenerOrNull()
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L4b
            r4 = r8 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L3f
            r4 = r2
            goto L40
        L3f:
            r4 = r1
        L40:
            r5 = r8 & 8192(0x2000, float:1.148E-41)
            if (r5 == 0) goto L45
            goto L46
        L45:
            r2 = r1
        L46:
            android.text.method.DigitsKeyListener r2 = android.text.method.DigitsKeyListener.getInstance(r0, r4, r2)
            goto L4c
        L4b:
            r2 = r5
        L4c:
            if (r0 == 0) goto L5d
            int r0 = r2.getInputType()
            r4 = r0 & 15
            if (r4 == r3) goto L5d
            r8 = r8 & 16
            if (r8 == 0) goto L5c
            r0 = r0 | 128(0x80, float:1.8E-43)
        L5c:
            r8 = r0
        L5d:
            r0 = r2
            goto La1
        L5f:
            r2 = 4
            if (r0 != r2) goto L95
            java.util.Locale r0 = r7.getCustomLocaleForKeyListenerOrNull()
            r2 = r8 & 4080(0xff0, float:5.717E-42)
            r3 = 16
            if (r2 == r3) goto L82
            r3 = 32
            if (r2 == r3) goto L79
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r4) goto L8b
            android.text.method.DateTimeKeyListener r0 = android.text.method.DateTimeKeyListener.getInstance(r0)
            goto L8c
        L79:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r4) goto L8b
            android.text.method.TimeKeyListener r0 = android.text.method.TimeKeyListener.getInstance(r0)
            goto L8c
        L82:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r4) goto L8b
            android.text.method.DateKeyListener r0 = android.text.method.DateKeyListener.getInstance(r0)
            goto L8c
        L8b:
            r0 = r5
        L8c:
            boolean r2 = r7.R
            if (r2 == 0) goto La1
            int r8 = r0.getInputType()
            goto La1
        L95:
            r2 = 3
            if (r0 != r2) goto L9d
            android.text.method.DialerKeyListener r0 = android.text.method.DialerKeyListener.getInstance()
            goto La1
        L9d:
            android.text.method.TextKeyListener r0 = android.text.method.TextKeyListener.getInstance()
        La1:
            r7.setRawInputType(r8)
            r7.Q = r1
            if (r9 == 0) goto Lb0
            r7.C()
            e55.e0 r8 = r7.Z1
            r8.f218755o = r0
            goto Lb3
        Lb0:
            r7.setKeyListenerOnly(r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.k0(int, boolean):void");
    }

    public final void l0(float f16, boolean z16) {
        if (f16 != this.K.getTextSize()) {
            this.K.setTextSize(f16);
            if (!z16 || this.M == null) {
                return;
            }
            X();
            requestLayout();
            invalidate();
        }
    }

    public int length() {
        return this.A.length();
    }

    public void m0(CharSequence charSequence, TextView.BufferType bufferType) {
        n0(charSequence, bufferType, true, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n0(java.lang.CharSequence r12, android.widget.TextView.BufferType r13, boolean r14, int r15) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.n0(java.lang.CharSequence, android.widget.TextView$BufferType, boolean, int):void");
    }

    public Context o() {
        return getContext();
    }

    public void o0(Typeface typeface, int i16) {
        if (i16 <= 0) {
            this.K.setFakeBoldText(false);
            this.K.setTextSkewX(0.0f);
            setTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i16) : Typeface.create(typeface, i16);
            setTypeface(typefaceDefaultFromStyle);
            int i17 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i16;
            this.K.setFakeBoldText((i17 & 1) != 0);
            this.K.setTextSkewX((i17 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            CustomTextView customTextView = e0Var.U;
            ViewTreeObserver viewTreeObserver = customTextView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                w wVar = e0Var.f218740a;
                if (wVar != null) {
                    viewTreeObserver.addOnTouchModeChangeListener(wVar);
                }
                b0 b0Var = e0Var.f218742b;
                if (b0Var != null) {
                    b0Var.g();
                    viewTreeObserver.addOnTouchModeChangeListener(e0Var.f218742b);
                }
                viewTreeObserver.addOnDrawListener(e0Var.f218748h);
            }
            if (customTextView.L()) {
                e0Var.A();
            }
            n nVar = e0Var.f218761u;
            if (nVar != null) {
                nVar.f218841d = false;
                e0Var.x();
            }
        }
        if (this.f198216t) {
            getViewTreeObserver().addOnPreDrawListener(this);
            this.f198216t = false;
        }
        post(new c(this));
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        e0 e0Var = this.Z1;
        return (e0Var == null || e0Var.f218756p == 0) ? false : true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.N) {
            return;
        }
        this.K.setTextLocales(LocaleList.getDefault());
        if (this.M != null) {
            X();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i16) {
        int[] iArrOnCreateDrawableState;
        if (this.f198226x1) {
            iArrOnCreateDrawableState = super.onCreateDrawableState(i16);
        } else {
            iArrOnCreateDrawableState = super.onCreateDrawableState(i16 + 1);
            View.mergeDrawableStates(iArrOnCreateDrawableState, f198186l2);
        }
        if (V()) {
            int length = iArrOnCreateDrawableState.length;
            for (int i17 = 0; i17 < length; i17++) {
                if (iArrOnCreateDrawableState[i17] == 16842919) {
                    int[] iArr = new int[length - 1];
                    System.arraycopy(iArrOnCreateDrawableState, 0, iArr, 0, i17);
                    System.arraycopy(iArrOnCreateDrawableState, i17 + 1, iArr, i17, (length - i17) - 1);
                    return iArr;
                }
            }
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (onCheckIsTextEditor() && isEnabled()) {
            e0 e0Var = this.Z1;
            if (e0Var.f218751k == null) {
                e0Var.f218751k = new s();
            }
            editorInfo.inputType = getInputType();
            r rVar = this.Z1.f218750j;
            if (rVar != null) {
                editorInfo.imeOptions = rVar.f218875a;
                editorInfo.privateImeOptions = rVar.f218876b;
                editorInfo.actionLabel = rVar.f218877c;
                editorInfo.actionId = rVar.f218878d;
                editorInfo.extras = rVar.f218879e;
                editorInfo.hintLocales = rVar.f218882h;
            } else {
                editorInfo.imeOptions = 0;
                editorInfo.hintLocales = null;
            }
            int i16 = editorInfo.imeOptions;
            if ((i16 & 255) == 0) {
                if ((134217728 & i16) != 0) {
                    editorInfo.imeOptions = i16 | 5;
                } else {
                    editorInfo.imeOptions = i16 | 6;
                }
                if (!q0()) {
                    editorInfo.imeOptions |= 1073741824;
                }
            }
            if ((editorInfo.inputType & 131087) == 131073) {
                editorInfo.imeOptions |= 1073741824;
            }
            editorInfo.hintText = this.E;
            if (this.A instanceof Editable) {
                j jVar = new j(this);
                editorInfo.initialSelStart = getSelectionStart();
                editorInfo.initialSelEnd = getSelectionEnd();
                editorInfo.initialCapsMode = jVar.getCursorCapsMode(getInputType());
                return jVar;
            }
        }
        return null;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Runnable runnable;
        super.onDetachedFromWindow();
        if (this.f198214s) {
            getViewTreeObserver().removeOnPreDrawListener(this);
            this.f198216t = true;
        }
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            n nVar = e0Var.f218761u;
            if (nVar != null && !nVar.f218841d) {
                nVar.f218842e.U.removeCallbacks(nVar);
                nVar.f218841d = true;
            }
            w wVar = e0Var.f218740a;
            if (wVar != null) {
                wVar.f218902e.U.getViewTreeObserver().removeOnTouchModeChangeListener(wVar);
                e55.u uVar = wVar.f218901d;
                if (uVar != null && (runnable = uVar.Q) != null) {
                    uVar.T.U.removeCallbacks(runnable);
                }
            }
            b0 b0Var = e0Var.f218742b;
            if (b0Var != null) {
                b0Var.f218710q.U.getViewTreeObserver().removeOnTouchModeChangeListener(b0Var);
            }
            Runnable runnable2 = e0Var.P;
            CustomTextView customTextView = e0Var.U;
            if (runnable2 != null) {
                customTextView.removeCallbacks(runnable2);
            }
            customTextView.removeCallbacks(e0Var.V);
            ViewTreeObserver viewTreeObserver = customTextView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(e0Var.f218748h);
            }
            e0Var.r();
            e0Var.K();
        }
    }

    @Override // android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        int action = dragEvent.getAction();
        if (action == 1) {
            e0 e0Var = this.Z1;
            return e0Var != null && e0Var.f218744d;
        }
        if (action == 2) {
            if (this.A instanceof Spannable) {
                Selection.setSelection(this.B, J(dragEvent.getX(), dragEvent.getY()));
            }
            return true;
        }
        if (action != 3) {
            if (action != 5) {
                return true;
            }
            requestFocus();
            return true;
        }
        e0 e0Var2 = this.Z1;
        if (e0Var2 != null) {
            e0Var2.getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CustomTextView customTextView = e0Var2.U;
            customTextView.t();
            try {
                int iJ = customTextView.J(dragEvent.getX(), dragEvent.getY());
                dragEvent.getLocalState();
                customTextView.getText().length();
                Selection.setSelection((Spannable) customTextView.getText(), iJ);
                ((Editable) customTextView.A).replace(iJ, iJ, spannableStringBuilder);
            } finally {
                customTextView.F();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0271  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z16, int i16, Rect rect) {
        Spannable spannable;
        int length;
        if (isTemporarilyDetached()) {
            super.onFocusChanged(z16, i16, rect);
            return;
        }
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.f218759s = SystemClock.uptimeMillis();
            s sVar = e0Var.f218751k;
            if (sVar != null && sVar.f218886c != 0) {
                sVar.f218886c = 0;
                e0Var.h(sVar);
            }
            CustomTextView customTextView = e0Var.U;
            if (z16) {
                int selectionStart = customTextView.getSelectionStart();
                int selectionEnd = customTextView.getSelectionEnd();
                e0Var.M = e0Var.f218752l && customTextView.L() && !(e0Var.f218763w && selectionStart == 0 && selectionEnd == customTextView.getText().length());
                if (!e0Var.f218752l || selectionStart < 0 || selectionEnd < 0) {
                    b0 b0Var = e0Var.f218742b;
                    if (b0Var == null || (length = b0Var.f218702f) < 0) {
                        length = -1;
                    } else if (length > customTextView.getText().length()) {
                        length = customTextView.getText().length();
                    }
                    if (length >= 0) {
                        Selection.setSelection((Spannable) customTextView.getText(), length);
                    }
                    g55.a movementMethod = customTextView.getMovementMethod();
                    if (movementMethod != null) {
                        movementMethod.onTakeFocus(customTextView, (Spannable) customTextView.getText(), i16);
                    }
                    if (e0Var.f218753m && selectionStart >= 0 && selectionEnd >= 0) {
                        Selection.setSelection((Spannable) customTextView.getText(), selectionStart, selectionEnd);
                    }
                    if (e0Var.f218763w) {
                        customTextView.g0();
                    }
                    e0Var.f218754n = true;
                }
                e0Var.f218752l = false;
                e0Var.f218753m = false;
                e0Var.x();
            } else {
                customTextView.getClass();
                e0Var.r();
                if (customTextView.isTemporarilyDetached()) {
                    e0Var.K();
                } else {
                    e0Var.J();
                }
                b0 b0Var2 = e0Var.f218742b;
                if (b0Var2 != null) {
                    b0Var2.g();
                }
                e0Var.e();
            }
        }
        if (z16 && (spannable = this.B) != null) {
            MetaKeyKeyListener.resetMetaState(spannable);
        }
        TransformationMethod transformationMethod = this.H;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(this, this.A, z16, i16, rect);
        }
        super.onFocusChanged(z16, i16, rect);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        g55.a aVar = this.G;
        if (aVar != null && (this.A instanceof Spannable) && this.M != null) {
            try {
                if (aVar.onGenericMotionEvent(this, this.B, motionEvent)) {
                    return true;
                }
            } catch (AbstractMethodError unused) {
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (E(i16, keyEvent, null) == 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i16, int i17, KeyEvent keyEvent) {
        KeyEvent keyEventChangeAction = KeyEvent.changeAction(keyEvent, 0);
        int iE = E(i16, keyEventChangeAction, keyEvent);
        if (iE == 0) {
            return super.onKeyMultiple(i16, i17, keyEvent);
        }
        if (iE == -1) {
            return true;
        }
        int i18 = i17 - 1;
        KeyEvent keyEventChangeAction2 = KeyEvent.changeAction(keyEvent, 1);
        if (iE == 1) {
            this.Z1.f218755o.onKeyUp(this, (Editable) this.A, i16, keyEventChangeAction2);
            while (true) {
                i18--;
                if (i18 <= 0) {
                    break;
                }
                this.Z1.f218755o.onKeyDown(this, (Editable) this.A, i16, keyEventChangeAction);
                this.Z1.f218755o.onKeyUp(this, (Editable) this.A, i16, keyEventChangeAction2);
            }
        } else if (iE == 2) {
            this.G.onKeyUp(this, this.B, i16, keyEventChangeAction2);
            while (true) {
                i18--;
                if (i18 <= 0) {
                    break;
                }
                this.G.onKeyDown(this, this.B, i16, keyEventChangeAction);
                this.G.onKeyUp(this, this.B, i16, keyEventChangeAction2);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0048 A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onKeyPreIme(int r3, android.view.KeyEvent r4) {
        /*
            r2 = this;
            r0 = 4
            if (r3 != r0) goto L49
            e55.e0 r0 = r2.Z1
            r1 = 1
            if (r0 == 0) goto L45
            boolean r0 = r0.t()
            if (r0 == 0) goto Lf
            goto L45
        Lf:
            int r0 = r4.getAction()
            if (r0 != 0) goto L26
            int r0 = r4.getRepeatCount()
            if (r0 != 0) goto L26
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L24
            r0.startTracking(r4, r2)
        L24:
            r0 = r1
            goto L46
        L26:
            int r0 = r4.getAction()
            if (r0 != r1) goto L45
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L35
            r0.handleUpEvent(r4)
        L35:
            boolean r0 = r4.isTracking()
            if (r0 == 0) goto L45
            boolean r0 = r4.isCanceled()
            if (r0 != 0) goto L45
            r2.s0()
            goto L24
        L45:
            r0 = 0
        L46:
            if (r0 == 0) goto L49
            return r1
        L49:
            boolean r3 = super.onKeyPreIme(r3, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.onKeyPreIme(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public boolean onKeyShortcut(int i16, KeyEvent keyEvent) {
        if (keyEvent.hasModifiers(4096)) {
            if (i16 != 29) {
                if (i16 != 31) {
                    if (i16 != 50) {
                        if (i16 == 52 && w()) {
                            return b0(R.id.cut);
                        }
                    } else if (x()) {
                        return b0(R.id.paste);
                    }
                } else if (v()) {
                    return b0(R.id.copy);
                }
            } else if (y()) {
                return b0(R.id.selectAll);
            }
        } else if (keyEvent.hasModifiers(4097) && i16 == 50 && x()) {
            return b0(R.id.pasteAsPlainText);
        }
        return super.onKeyShortcut(i16, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        InputMethodManager inputMethodManager;
        r rVar;
        h hVar;
        KeyListener keyListener;
        if (!isEnabled()) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (!KeyEvent.isModifierKey(i16)) {
            this.f198224x = false;
        }
        if (i16 == 23) {
            if (keyEvent.hasNoModifiers() && !hasOnClickListeners() && this.G != null && (this.A instanceof Editable) && this.M != null && onCheckIsTextEditor()) {
                InputMethodManager inputMethodManager2 = getInputMethodManager();
                if (inputMethodManager2 != null) {
                    inputMethodManager2.viewClicked(this);
                }
                if (inputMethodManager2 != null && getShowSoftInputOnFocus()) {
                    inputMethodManager2.showSoftInput(this, 0);
                }
            }
            return super.onKeyUp(i16, keyEvent);
        }
        if ((i16 != 66 && i16 != 160) || !keyEvent.hasNoModifiers()) {
            e0 e0Var = this.Z1;
            if (e0Var != null && (keyListener = e0Var.f218755o) != null && keyListener.onKeyUp(this, (Editable) this.A, i16, keyEvent)) {
                return true;
            }
            g55.a aVar = this.G;
            if (aVar == null || this.M == null || !aVar.onKeyUp(this, this.B, i16, keyEvent)) {
                return super.onKeyUp(i16, keyEvent);
            }
            return true;
        }
        e0 e0Var2 = this.Z1;
        if (e0Var2 != null && (rVar = e0Var2.f218750j) != null && (hVar = rVar.f218880f) != null && rVar.f218881g) {
            rVar.f218881g = false;
            if (this instanceof d55.g ? ((i) hVar).f208222a.a((d55.g) this, 0, keyEvent) : false) {
                return true;
            }
        }
        if (((keyEvent.getFlags() & 16) != 0 || q0()) && !hasOnClickListeners()) {
            View viewFocusSearch = focusSearch(130);
            if (viewFocusSearch != null) {
                if (!viewFocusSearch.requestFocus(130)) {
                    throw new IllegalStateException("focus search returned a view that wasn't able to take focus!");
                }
                super.onKeyUp(i16, keyEvent);
                return true;
            }
            if ((keyEvent.getFlags() & 16) != 0 && (inputMethodManager = getInputMethodManager()) != null && inputMethodManager.isActive(this)) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.A1;
        if (i26 >= 0) {
            this.A1 = -1;
            u(Math.min(i26, this.A.length()));
        }
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        BoringLayout.Metrics metricsIsBoring;
        boolean z16;
        int iMax;
        int i18;
        BoringLayout.Metrics metrics;
        int iMin;
        BoringLayout.Metrics metrics2;
        BoringLayout.Metrics metricsIsBoring2;
        int mode = View.MeasureSpec.getMode(i16);
        int mode2 = View.MeasureSpec.getMode(i17);
        int size = View.MeasureSpec.getSize(i16);
        int size2 = View.MeasureSpec.getSize(i17);
        BoringLayout.Metrics metrics3 = f198188n2;
        if (this.I1 == null) {
            this.I1 = getTextDirectionHeuristic();
        }
        if (mode == 1073741824) {
            iMin = size;
            metrics = metrics3;
            metrics2 = metrics;
            z16 = false;
            i18 = -1;
        } else {
            Layout layout = this.M;
            int iD = (layout == null || this.f198227y != null) ? -1 : D(layout);
            if (iD < 0) {
                metricsIsBoring = BoringLayout.isBoring(this.C, this.K, this.E1);
                if (metricsIsBoring != null) {
                    this.E1 = metricsIsBoring;
                }
                z16 = false;
            } else {
                metricsIsBoring = metrics3;
                z16 = true;
            }
            if (metricsIsBoring == null || metricsIsBoring == metrics3) {
                if (iD < 0) {
                    CharSequence charSequence = this.C;
                    iD = (int) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.K));
                }
                iMax = iD;
            } else {
                iMax = metricsIsBoring.width;
            }
            g gVar = this.f198230z;
            if (gVar != null) {
                iMax = Math.max(Math.max(iMax, gVar.f218790o), gVar.f218791p);
            }
            if (this.E != null) {
                Layout layout2 = this.F;
                int iD2 = (layout2 == null || this.f198227y != null) ? -1 : D(layout2);
                if (iD2 < 0) {
                    metricsIsBoring2 = BoringLayout.isBoring(this.E, this.K, this.F1);
                    if (metricsIsBoring2 != null) {
                        this.F1 = metricsIsBoring2;
                    }
                } else {
                    metricsIsBoring2 = metrics3;
                }
                if (metricsIsBoring2 != null && metricsIsBoring2 != metrics3) {
                    iD2 = metricsIsBoring2.width;
                }
                metrics3 = metricsIsBoring2;
                if (iD2 > iMax) {
                    iMax = iD2;
                }
            }
            int compoundPaddingLeft = iMax + getCompoundPaddingLeft() + getCompoundPaddingRight();
            int iMin2 = this.f198219u1 == 1 ? Math.min(compoundPaddingLeft, this.f198217t1 * getLineHeight()) : Math.min(compoundPaddingLeft, this.f198217t1);
            int iMax2 = Math.max(this.f198223w1 == 1 ? Math.max(iMin2, this.f198221v1 * getLineHeight()) : Math.max(iMin2, this.f198221v1), getSuggestedMinimumWidth());
            if (mode == Integer.MIN_VALUE) {
                iMin = Math.min(size, iMax2);
                i18 = iD;
                metrics = metricsIsBoring;
            } else {
                i18 = iD;
                metrics = metricsIsBoring;
                iMin = iMax2;
            }
            metrics2 = metrics3;
        }
        int compoundPaddingLeft2 = (iMin - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        int i19 = this.U ? 1048576 : compoundPaddingLeft2;
        Layout layout3 = this.F;
        int width = layout3 == null ? i19 : layout3.getWidth();
        Layout layout4 = this.M;
        if (layout4 == null) {
            W(i19, i19, metrics, metrics2, (iMin - getCompoundPaddingLeft()) - getCompoundPaddingRight(), false);
        } else {
            boolean z17 = (layout4.getWidth() == i19 && width == i19 && this.M.getEllipsizedWidth() == (iMin - getCompoundPaddingLeft()) - getCompoundPaddingRight()) ? false : true;
            boolean z18 = this.E == null && this.f198227y == null && i19 > this.M.getWidth() && ((this.M instanceof BoringLayout) || (z16 && i18 >= 0 && i18 <= i19));
            boolean z19 = (this.f198203l1 == this.f198215s1 && this.f198228y0 == this.f198213r1) ? false : true;
            if (z17 || z19) {
                if (z19 || !z18) {
                    W(i19, i19, metrics, metrics2, (iMin - getCompoundPaddingLeft()) - getCompoundPaddingRight(), false);
                } else {
                    this.M.increaseWidthTo(i19);
                }
            }
        }
        if (mode2 == 1073741824) {
            this.f198229y1 = -1;
        } else {
            int desiredHeight = getDesiredHeight();
            this.f198229y1 = desiredHeight;
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(desiredHeight, size2) : desiredHeight;
        }
        int compoundPaddingTop = (size2 - getCompoundPaddingTop()) - getCompoundPaddingBottom();
        if (this.f198203l1 == 1) {
            int lineCount = this.M.getLineCount();
            int i26 = this.f198228y0;
            if (lineCount > i26) {
                compoundPaddingTop = Math.min(compoundPaddingTop, this.M.getLineTop(i26));
            }
        }
        if (this.G != null || this.M.getWidth() > compoundPaddingLeft2 || this.M.getHeight() > compoundPaddingTop) {
            c0();
        } else {
            scrollTo(0, 0);
        }
        setMeasuredDimension(iMin, size2);
    }

    public boolean onPreDraw() {
        int iFloor;
        b0 b0Var;
        if (this.M == null) {
            s();
        }
        if (this.G != null) {
            int selectionEnd = getSelectionEnd();
            e0 e0Var = this.Z1;
            if (e0Var != null && (b0Var = e0Var.f218742b) != null) {
                a0 a0Var = b0Var.f218700d;
                if (a0Var != null && a0Var.f218862o) {
                    selectionEnd = getSelectionStart();
                }
            }
            if (selectionEnd < 0 && (this.T & 112) == 80) {
                selectionEnd = this.A.length();
            }
            if (selectionEnd >= 0) {
                u(selectionEnd);
            }
        } else {
            Layout layout = TextUtils.isEmpty(this.A) && !TextUtils.isEmpty(this.E) ? this.F : this.M;
            int lineCount = (this.T & 112) == 80 ? layout.getLineCount() - 1 : 0;
            Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(lineCount);
            int paragraphDirection = layout.getParagraphDirection(lineCount);
            int right = ((getRight() - getLeft()) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            int bottom = ((getBottom() - getTop()) - getExtendedPaddingTop()) - getExtendedPaddingBottom();
            int height = layout.getHeight();
            if (paragraphAlignment != Layout.Alignment.ALIGN_NORMAL) {
                Layout.Alignment alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
                iFloor = (int) Math.floor(layout.getLineLeft(lineCount));
                int iCeil = (int) Math.ceil(layout.getLineRight(lineCount));
                if (iCeil - iFloor < right) {
                    iCeil = (iCeil + iFloor) / 2;
                    right /= 2;
                } else if (paragraphDirection < 0) {
                }
                iFloor = iCeil - right;
            } else {
                iFloor = (int) Math.floor(layout.getLineLeft(lineCount));
            }
            int i16 = (height >= bottom && (this.T & 112) == 80) ? height - bottom : 0;
            if (iFloor != getScrollX() || i16 != getScrollY()) {
                scrollTo(iFloor, i16);
            }
        }
        e0 e0Var2 = this.Z1;
        if (e0Var2 != null && e0Var2.M) {
            e0Var2.A();
            this.Z1.M = false;
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        this.f198214s = false;
        this.f198216t = false;
        return true;
    }

    @Override // android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i16) {
        if (this.B != null && this.W) {
            int iJ = J(motionEvent.getX(i16), motionEvent.getY(i16));
            if (((ClickableSpan[]) this.B.getSpans(iJ, iJ, ClickableSpan.class)).length > 0) {
                return PointerIcon.getSystemIcon(getContext(), 1002);
            }
        }
        return (V() || U()) ? PointerIcon.getSystemIcon(getContext(), 1008) : super.onResolvePointerIcon(motionEvent, i16);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i16;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        CharSequence charSequence = savedState.f198234f;
        if (charSequence != null) {
            setText(charSequence);
        }
        if (savedState.f198232d >= 0 && savedState.f198233e >= 0 && this.B != null) {
            int length = this.A.length();
            int i17 = savedState.f198232d;
            if (i17 > length || (i16 = savedState.f198233e) > length) {
                m2.e("cmEdit.CMTextView", "Saved cursor position " + savedState.f198232d + "/" + savedState.f198233e + " out of range for " + (savedState.f198234f != null ? "(restored) " : "") + "text " + ((Object) this.A), null);
            } else {
                Selection.setSelection(this.B, i17, i16);
                if (savedState.f198235g) {
                    C();
                    this.Z1.f218752l = true;
                }
            }
        }
        ParcelableParcel parcelableParcel = savedState.f198237i;
        if (parcelableParcel != null) {
            C();
            this.Z1.getClass();
            parcelableParcel.f198238d.setDataPosition(0);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i16) {
        super.onRtlPropertiesChanged(i16);
        TextDirectionHeuristic textDirectionHeuristic = getTextDirectionHeuristic();
        if (this.I1 != textDirectionHeuristic) {
            this.I1 = textDirectionHeuristic;
            if (this.M != null) {
                z();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x006d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Parcelable onSaveInstanceState() {
        /*
            r10 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            boolean r1 = r10.getFreezesText()
            java.lang.CharSequence r2 = r10.A
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1c
            int r2 = r10.getSelectionStart()
            int r5 = r10.getSelectionEnd()
            if (r2 >= 0) goto L1a
            if (r5 < 0) goto L1e
        L1a:
            r6 = r3
            goto L1f
        L1c:
            r2 = -1
            r5 = r2
        L1e:
            r6 = r4
        L1f:
            if (r1 != 0) goto L25
            if (r6 == 0) goto L24
            goto L25
        L24:
            return r0
        L25:
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView$SavedState r7 = new com.tencent.mm.ui.widget.cedit.edit.CustomTextView$SavedState
            r7.<init>(r0)
            if (r1 == 0) goto L6b
            java.lang.CharSequence r0 = r10.A
            boolean r1 = r0 instanceof android.text.Spanned
            if (r1 == 0) goto L65
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            java.lang.CharSequence r1 = r10.A
            r0.<init>(r1)
            e55.e0 r1 = r10.Z1
            if (r1 == 0) goto L62
            int r1 = r0.length()
            java.lang.Class<android.text.style.SuggestionSpan> r8 = android.text.style.SuggestionSpan.class
            java.lang.Object[] r1 = r0.getSpans(r4, r1, r8)
            android.text.style.SuggestionSpan[] r1 = (android.text.style.SuggestionSpan[]) r1
        L49:
            int r8 = r1.length
            if (r4 >= r8) goto L62
            r8 = r1[r4]
            int r8 = r8.getFlags()
            r9 = r8 & 1
            if (r9 == 0) goto L5f
            r8 = r8 & 2
            if (r8 == 0) goto L5f
            r8 = r1[r4]
            r0.removeSpan(r8)
        L5f:
            int r4 = r4 + 1
            goto L49
        L62:
            r7.f198234f = r0
            goto L6b
        L65:
            java.lang.String r0 = r0.toString()
            r7.f198234f = r0
        L6b:
            if (r6 == 0) goto L71
            r7.f198232d = r2
            r7.f198233e = r5
        L71:
            boolean r0 = r10.isFocused()
            if (r0 == 0) goto L7d
            if (r2 < 0) goto L7d
            if (r5 < 0) goto L7d
            r7.f198235g = r3
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.onSaveInstanceState():android.os.Parcelable");
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i16) {
        n nVar;
        super.onScreenStateChanged(i16);
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            if (i16 != 0) {
                if (i16 == 1 && (nVar = e0Var.f218761u) != null) {
                    nVar.f218841d = false;
                    e0Var.x();
                    return;
                }
                return;
            }
            n nVar2 = e0Var.f218761u;
            if (nVar2 == null || nVar2.f218841d) {
                return;
            }
            nVar2.f218842e.U.removeCallbacks(nVar2);
            nVar2.f218841d = true;
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i16, int i17, int i18, int i19) {
        super.onScrollChanged(i16, i17, i18, i19);
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            z zVar = e0Var.f218739J;
            if (zVar != null) {
                zVar.f218924o = true;
            }
            ActionMode actionMode = e0Var.f218743c;
            if (actionMode != null) {
                actionMode.invalidateContentRect();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:346:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0357  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 1213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        Spannable spannable;
        g55.a aVar = this.G;
        if (aVar == null || (spannable = this.B) == null || this.M == null || !aVar.onTrackballEvent(this, spannable, motionEvent)) {
            return super.onTrackballEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i16) {
        super.onVisibilityChanged(view, i16);
        e0 e0Var = this.Z1;
        if (e0Var == null || i16 == 0) {
            return;
        }
        e0Var.r();
        s0();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            if (z16) {
                n nVar = e0Var.f218761u;
                if (nVar != null) {
                    nVar.f218841d = false;
                    e0Var.x();
                }
                if (!e0Var.U.L() || e0Var.g()) {
                    return;
                }
                e0Var.A();
                return;
            }
            n nVar2 = e0Var.f218761u;
            if (nVar2 != null && !nVar2.f218841d) {
                nVar2.f218842e.U.removeCallbacks(nVar2);
                nVar2.f218841d = true;
            }
            r rVar = e0Var.f218750j;
            if (rVar != null) {
                rVar.f218881g = false;
            }
            e0Var.r();
            e0Var.K();
            s sVar = e0Var.f218751k;
            if (sVar != null && sVar.f218886c != 0) {
                sVar.f218886c = 0;
                e0Var.h(sVar);
            }
            e0Var.e();
        }
    }

    public final void p0(Typeface typeface, String str, int i16, int i17, int i18) {
        if (typeface == null && str != null) {
            f0(Typeface.create(str, 0), i17, i18);
            return;
        }
        if (typeface != null) {
            f0(typeface, i17, i18);
            return;
        }
        if (i16 == 1) {
            f0(Typeface.SANS_SERIF, i17, i18);
            return;
        }
        if (i16 == 2) {
            f0(Typeface.SERIF, i17, i18);
        } else if (i16 != 3) {
            f0(null, i17, i18);
        } else {
            f0(Typeface.MONOSPACE, i17, i18);
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i16, Bundle bundle) {
        boolean zShowSoftInput;
        int length;
        if (i16 == 16) {
            if (!isEnabled()) {
                return false;
            }
            if (isClickable() || isLongClickable()) {
                if (isFocusable() && !isFocused()) {
                    requestFocus();
                }
                performClick();
                zShowSoftInput = true;
            } else {
                zShowSoftInput = false;
            }
            if (this.G != null || onCheckIsTextEditor()) {
                CharSequence charSequence = this.A;
                if ((charSequence != null && (charSequence instanceof Spannable)) && this.M != null && ((U() || V()) && isFocused())) {
                    InputMethodManager inputMethodManager = getInputMethodManager();
                    if (inputMethodManager != null) {
                        inputMethodManager.viewClicked(this);
                    }
                    if (!V() && this.Z1.f218766z && inputMethodManager != null) {
                        zShowSoftInput |= inputMethodManager.showSoftInput(this, 0);
                    }
                }
            }
            return zShowSoftInput;
        }
        if (i16 != 32) {
            if (i16 == 256 || i16 == 512) {
                CharSequence charSequence2 = this.A;
                if (!(charSequence2 instanceof Spannable)) {
                    m0(charSequence2, TextView.BufferType.SPANNABLE);
                }
                return super.performAccessibilityAction(i16, bundle);
            }
            if (i16 != 16384) {
                if (i16 != 32768) {
                    if (i16 == 65536) {
                        return isFocused() && w() && b0(R.id.cut);
                    }
                    if (i16 == 131072) {
                        CharSequence charSequence3 = this.A;
                        if (!(charSequence3 instanceof Spannable)) {
                            m0(charSequence3, TextView.BufferType.SPANNABLE);
                        }
                        CharSequence iterableTextForAccessibility = getIterableTextForAccessibility();
                        if (iterableTextForAccessibility == null) {
                            return false;
                        }
                        int i17 = bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1;
                        int i18 = bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1;
                        if (getSelectionStart() != i17 || getSelectionEnd() != i18) {
                            if (i17 == i18 && i18 == -1) {
                                Selection.removeSelection((Spannable) iterableTextForAccessibility);
                                return true;
                            }
                            if (i17 >= 0 && i17 <= i18 && i18 <= iterableTextForAccessibility.length()) {
                                Selection.setSelection((Spannable) iterableTextForAccessibility, i17, i18);
                                e0 e0Var = this.Z1;
                                if (e0Var != null) {
                                    e0Var.I(false);
                                }
                                return true;
                            }
                        }
                        return false;
                    }
                    if (i16 == 2097152) {
                        if (!isEnabled() || this.D != TextView.BufferType.EDITABLE) {
                            return false;
                        }
                        setText(bundle != null ? bundle.getCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null);
                        CharSequence charSequence4 = this.A;
                        if (charSequence4 != null && (length = charSequence4.length()) > 0) {
                            Selection.setSelection(this.B, length);
                        }
                        return true;
                    }
                }
            } else if (isFocused() && v() && b0(R.id.copy)) {
                return true;
            }
            return isFocused() && x() && b0(R.id.paste);
        }
        if (isLongClickable()) {
            if (!isEnabled() || this.D != TextView.BufferType.EDITABLE) {
                return performLongClick();
            }
            this.Z1.E = true;
            try {
                return performLongClick();
            } finally {
                this.Z1.E = false;
            }
        }
        return super.performAccessibilityAction(i16, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0080  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean performLongClick() {
        /*
            r9 = this;
            boolean r0 = super.performLongClick()
            e55.e0 r1 = r9.Z1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lb0
            boolean r4 = r1.E
            if (r4 == 0) goto L20
            if (r0 != 0) goto L1d
            boolean r4 = r1.t()
            if (r4 != 0) goto L1a
            r1.J()
            goto L1d
        L1a:
            r1.H()
        L1d:
            r5 = r2
            goto L94
        L20:
            com.tencent.mm.ui.widget.cedit.edit.CustomTextView r4 = r1.U
            if (r0 != 0) goto L50
            e55.f0 r5 = r1.O
            float r6 = r5.f218769a
            float r7 = r5.f218770b
            boolean r6 = r1.v(r6, r7)
            if (r6 != 0) goto L50
            boolean r6 = r1.f218744d
            if (r6 == 0) goto L50
            float r6 = r5.f218769a
            float r5 = r5.f218770b
            int r5 = r4.J(r6, r5)
            java.lang.CharSequence r6 = r4.getText()
            android.text.Spannable r6 = (android.text.Spannable) r6
            android.text.Selection.setSelection(r6, r5)
            e55.w r5 = r1.k()
            r5.show()
            r1.W = r2
            r5 = r2
            goto L51
        L50:
            r5 = r0
        L51:
            if (r5 != 0) goto L8e
            boolean r6 = r1.t()
            if (r6 != 0) goto L8e
            int r5 = r4.getSelectionStart()
            int r6 = r4.getSelectionEnd()
            if (r5 != r6) goto L64
            goto L80
        L64:
            if (r5 <= r6) goto L72
            java.lang.CharSequence r4 = r4.getText()
            android.text.Spannable r4 = (android.text.Spannable) r4
            android.text.Selection.setSelection(r4, r6, r5)
            r8 = r6
            r6 = r5
            r5 = r8
        L72:
            e55.b0 r4 = r1.p()
            int r7 = r4.f218702f
            int r4 = r4.f218703g
            if (r7 < r5) goto L80
            if (r4 >= r6) goto L80
            r4 = r2
            goto L81
        L80:
            r4 = r3
        L81:
            if (r4 == 0) goto L87
            r1.G()
            goto L8d
        L87:
            r1.J()
            r1.D()
        L8d:
            r5 = r2
        L8e:
            if (r5 != 0) goto L94
            boolean r5 = r1.D()
        L94:
            r1 = r0 | r5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "editor performLongClick handled ="
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            java.lang.String r6 = "cmEdit.CMTextView"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r5)
            e55.e0 r4 = r9.Z1
            r4.getClass()
            goto Lb1
        Lb0:
            r1 = r0
        Lb1:
            if (r1 == 0) goto Lbe
            if (r0 != 0) goto Lb8
            r9.performHapticFeedback(r3)
        Lb8:
            e55.e0 r0 = r9.Z1
            if (r0 == 0) goto Lbe
            r0.f218757q = r2
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.performLongClick():boolean");
    }

    public final void q() {
        g gVar = this.f198230z;
        if (gVar == null) {
            return;
        }
        boolean z16 = gVar.f218780e;
        if (z16 || gVar.f218781f) {
            ColorStateList colorStateList = gVar.f218778c;
            BlendMode blendMode = gVar.f218779d;
            boolean z17 = gVar.f218781f;
            int[] drawableState = getDrawableState();
            for (Drawable drawable : this.f198230z.f218777b) {
                if (drawable != null) {
                    this.f198230z.getClass();
                    drawable.mutate();
                    if (z16) {
                        drawable.setTintList(colorStateList);
                    }
                    if (drawable.isStateful()) {
                        drawable.setState(drawableState);
                    }
                }
            }
        }
    }

    public final boolean q0() {
        int i16;
        if (getKeyListener() == null) {
            return false;
        }
        if (this.f198226x1) {
            return true;
        }
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            int i17 = e0Var.f218756p;
            if ((i17 & 15) == 1 && ((i16 = i17 & 4080) == 32 || i16 == 48)) {
                return true;
            }
        }
        return false;
    }

    public final void r(boolean z16, boolean z17, boolean z18) {
        this.f198226x1 = z16;
        if (z16) {
            setLines(1);
            setHorizontallyScrolling(true);
            if (z17) {
                setTransformationMethod(SingleLineTransformationMethod.getInstance());
                return;
            }
            return;
        }
        if (z18) {
            setMaxLines(Integer.MAX_VALUE);
        }
        setHorizontallyScrolling(false);
        if (z17) {
            setTransformationMethod(null);
        }
    }

    public void r0(Spanned spanned, Object obj, int i16, int i17, int i18, int i19) {
        boolean z16;
        int selectionEnd;
        e0 e0Var = this.Z1;
        s sVar = e0Var == null ? null : e0Var.f218751k;
        int selectionStart = -1;
        if (obj == Selection.SELECTION_END) {
            if (i16 >= 0 || i17 >= 0) {
                N(Selection.getSelectionStart(spanned), i16, i17);
                A();
                c0();
                e0 e0Var2 = this.Z1;
                if (e0Var2 != null) {
                    e0Var2.x();
                }
            }
            selectionEnd = i17;
            z16 = true;
        } else {
            z16 = false;
            selectionEnd = -1;
        }
        if (obj == Selection.SELECTION_START) {
            if (i16 >= 0 || i17 >= 0) {
                N(Selection.getSelectionEnd(spanned), i16, i17);
            }
            selectionStart = i17;
            z16 = true;
        }
        if (z16) {
            this.O1 = true;
            if (this.Z1 != null && !isFocused()) {
                this.Z1.f218753m = true;
            }
            if ((spanned.getSpanFlags(obj) & 512) == 0) {
                if (selectionStart < 0) {
                    selectionStart = Selection.getSelectionStart(spanned);
                }
                if (selectionEnd < 0) {
                    selectionEnd = Selection.getSelectionEnd(spanned);
                }
                e0 e0Var3 = this.Z1;
                if (e0Var3 != null) {
                    e0Var3.A();
                    if (!L() && this.Z1.t() && hasTransientState()) {
                        setHasTransientState(false);
                    }
                }
                a0(selectionStart, selectionEnd);
            }
        }
        if ((obj instanceof UpdateAppearance) || (obj instanceof ParagraphStyle) || (obj instanceof CharacterStyle)) {
            if (sVar == null || sVar.f218886c == 0) {
                invalidate();
                this.O1 = true;
                A();
            } else {
                sVar.f218889f = true;
            }
            e0 e0Var4 = this.Z1;
            if (e0Var4 != null) {
                e0Var4.s();
            }
        }
        if (MetaKeyKeyListener.isMetaTracker(spanned, obj)) {
            this.O1 = true;
            if (sVar != null && MetaKeyKeyListener.isSelectingMetaTracker(spanned, obj)) {
                sVar.f218888e = true;
            }
            if (Selection.getSelectionStart(spanned) >= 0) {
                if (sVar == null || sVar.f218886c == 0) {
                    int selectionEnd2 = getSelectionEnd();
                    N(selectionEnd2, selectionEnd2, selectionEnd2);
                } else {
                    sVar.f218887d = true;
                }
            }
        }
        if (!(obj instanceof ParcelableSpan) || sVar == null || sVar.f218884a == null) {
            return;
        }
        if (sVar.f218886c == 0) {
            sVar.f218889f = true;
            return;
        }
        if (i16 >= 0) {
            if (sVar.f218890g > i16) {
                sVar.f218890g = i16;
            }
            if (sVar.f218890g > i18) {
                sVar.f218890g = i18;
            }
        }
        if (i17 >= 0) {
            if (sVar.f218890g > i17) {
                sVar.f218890g = i17;
            }
            if (sVar.f218890g > i19) {
                sVar.f218890g = i19;
            }
        }
    }

    public final void s() {
        int right = ((getRight() - getLeft()) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        if (right < 1) {
            right = 0;
        }
        int i16 = right;
        int i17 = this.U ? 1048576 : i16;
        BoringLayout.Metrics metrics = f198188n2;
        W(i17, i16, metrics, metrics, i16, false);
    }

    public void s0() {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.J();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 4096) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAdaptText(TextView textView) {
        this.f198190a2 = textView;
        textView.addTextChangedListener(this.f198191b2);
    }

    public void setAllCaps(boolean z16) {
        if (z16) {
            return;
        }
        setTransformationMethod(null);
    }

    public final void setAutoLinkMask(int i16) {
        this.V = i16;
    }

    public void setBreakStrategy(int i16) {
        if (this.M != null) {
            X();
            requestLayout();
            invalidate();
        }
    }

    public void setCompoundDrawablePadding(int i16) {
        g gVar = this.f198230z;
        if (i16 != 0) {
            if (gVar == null) {
                gVar = new g(getContext());
                this.f198230z = gVar;
            }
            gVar.f218794s = i16;
        } else if (gVar != null) {
            gVar.f218794s = i16;
        }
        invalidate();
        requestLayout();
    }

    public void setCompoundDrawableTintBlendMode(BlendMode blendMode) {
        if (this.f198230z == null) {
            this.f198230z = new g(getContext());
        }
        g gVar = this.f198230z;
        gVar.f218779d = blendMode;
        gVar.f218781f = true;
        q();
    }

    public void setCompoundDrawableTintList(ColorStateList colorStateList) {
        if (this.f198230z == null) {
            this.f198230z = new g(getContext());
        }
        g gVar = this.f198230z;
        gVar.f218778c = colorStateList;
        gVar.f218780e = true;
        q();
    }

    public void setCompoundDrawableTintMode(PorterDuff.Mode mode) {
    }

    public void setCursorVisible(boolean z16) {
        if (z16 && this.Z1 == null) {
            return;
        }
        C();
        e0 e0Var = this.Z1;
        if (e0Var.f218762v != z16) {
            e0Var.f218762v = z16;
            invalidate();
            this.Z1.x();
            this.Z1.z();
        }
    }

    public void setCustomInsertionActionModeCallback(ActionMode.Callback callback) {
        C();
        this.Z1.L = callback;
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        C();
        this.Z1.K = callback;
    }

    public final void setEditableFactory(Editable.Factory factory) {
        this.f198204m = factory;
        setText(this.A);
    }

    public void setElegantTextHeight(boolean z16) {
        if (z16 != this.K.isElegantTextHeight()) {
            this.K.setElegantTextHeight(z16);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f198227y != truncateAt) {
            this.f198227y = truncateAt;
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setEms(int i16) {
        this.f198221v1 = i16;
        this.f198217t1 = i16;
        this.f198223w1 = 1;
        this.f198219u1 = 1;
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z16) {
        InputMethodManager inputMethodManager;
        InputMethodManager inputMethodManager2;
        if (z16 == isEnabled()) {
            return;
        }
        if (!z16 && (inputMethodManager2 = getInputMethodManager()) != null && inputMethodManager2.isActive(this)) {
            inputMethodManager2.hideSoftInputFromWindow(getWindowToken(), 0);
        }
        super.setEnabled(z16);
        if (z16 && (inputMethodManager = getInputMethodManager()) != null) {
            inputMethodManager.restartInput(this);
        }
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.z();
            this.Z1.x();
        }
    }

    public void setError(CharSequence charSequence) {
        if (charSequence == null) {
            C();
        } else {
            C();
        }
    }

    public void setExtractedText(ExtractedText extractedText) {
        Class<?> superclass;
        int i16;
        Editable editableText = getEditableText();
        CharSequence charSequence = extractedText.text;
        if (charSequence != null) {
            if (editableText == null) {
                m0(charSequence, TextView.BufferType.EDITABLE);
            } else {
                int length = editableText.length();
                if (extractedText.partialStartOffset >= 0) {
                    length = editableText.length();
                    int i17 = extractedText.partialStartOffset;
                    if (i17 > length) {
                        i17 = length;
                    }
                    int i18 = extractedText.partialEndOffset;
                    i16 = i17;
                    if (i18 <= length) {
                        length = i18;
                    }
                } else {
                    i16 = 0;
                }
                Object[] spans = editableText.getSpans(i16, length, ParcelableSpan.class);
                int length2 = spans.length;
                while (length2 > 0) {
                    length2--;
                    editableText.removeSpan(spans[length2]);
                }
                if (TextUtils.equals(editableText.subSequence(i16, length), extractedText.text)) {
                    CharSequence charSequence2 = extractedText.text;
                    if (charSequence2 instanceof Spanned) {
                        TextUtils.copySpansFrom((Spanned) charSequence2, 0, length - i16, Object.class, editableText, i16);
                    }
                } else {
                    editableText.replace(i16, length, extractedText.text);
                }
            }
        }
        Spannable spannable = (Spannable) getText();
        int length3 = spannable.length();
        int i19 = extractedText.selectionStart;
        if (i19 < 0) {
            i19 = 0;
        } else if (i19 > length3) {
            i19 = length3;
        }
        int i26 = extractedText.selectionEnd;
        if (i26 < 0) {
            length3 = 0;
        } else if (i26 <= length3) {
            length3 = i26;
        }
        Selection.setSelection(spannable, i19, length3);
        if ((extractedText.flags & 2) != 0) {
            Class<?>[] clsArr = {Spannable.class};
            try {
                superclass = Class.forName(MetaKeyKeyListener.class.getName());
            } catch (Throwable unused) {
                superclass = null;
            }
            Method declaredMethod = null;
            while (superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod("startSelecting", clsArr);
                } catch (Throwable unused2) {
                }
                superclass = superclass.getSuperclass();
            }
            Object[] objArr = {this, spannable};
            try {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, objArr);
            } catch (Throwable unused3) {
            }
        } else {
            h55.c.b(this, spannable);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            setHintInternal(extractedText.hint);
        }
    }

    public void setExtracting(ExtractedTextRequest extractedTextRequest) {
        e0 e0Var = this.Z1;
        s sVar = e0Var.f218751k;
        if (sVar != null) {
            sVar.f218884a = extractedTextRequest;
        }
        e0Var.r();
        s0();
        b0 b0Var = this.Z1.f218742b;
        if (b0Var != null) {
            b0Var.g();
        }
    }

    public void setFallbackLineSpacing(boolean z16) {
        if (this.S != z16) {
            this.S = z16;
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        if (inputFilterArr == null) {
            throw new IllegalArgumentException();
        }
        this.J1 = inputFilterArr;
        CharSequence charSequence = this.A;
        if (charSequence instanceof Editable) {
            j0((Editable) charSequence, inputFilterArr);
        }
    }

    public void setFirstBaselineToTopHeight(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int i17 = getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i16 > Math.abs(i17)) {
            setPadding(getPaddingLeft(), i16 - (-i17), getPaddingRight(), getPaddingBottom());
        }
    }

    public void setFontFeatureSettings(String str) {
        if (str != this.K.getFontFeatureSettings()) {
            this.K.setFontFeatureSettings(str);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setFreezesText(boolean z16) {
        this.f198202i = z16;
    }

    public void setGravity(int i16) {
        if ((i16 & 8388615) == 0) {
            i16 |= 8388611;
        }
        if ((i16 & 112) == 0) {
            i16 |= 48;
        }
        int i17 = i16 & 8388615;
        int i18 = this.T;
        boolean z16 = i17 != (8388615 & i18);
        if (i16 != i18) {
            invalidate();
        }
        this.T = i16;
        Layout layout = this.M;
        if (layout == null || !z16) {
            return;
        }
        int width = layout.getWidth();
        Layout layout2 = this.F;
        int width2 = layout2 != null ? layout2.getWidth() : 0;
        BoringLayout.Metrics metrics = f198188n2;
        W(width, width2, metrics, metrics, ((getRight() - getLeft()) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), true);
    }

    public void setHandleColorRes(int i16) {
        this.f198192c2 = i16;
    }

    public void setHeight(int i16) {
        this.f198209p1 = i16;
        this.f198228y0 = i16;
        this.f198211q1 = 2;
        this.f198203l1 = 2;
        requestLayout();
        invalidate();
    }

    public void setHighlightColor(int i16) {
        if (this.L1 != i16) {
            this.L1 = i16;
            invalidate();
        }
    }

    public final void setHint(CharSequence charSequence) {
        setHintInternal(charSequence);
        if (this.Z1 != null) {
            InputMethodManager inputMethodManager = getInputMethodManager();
            if (inputMethodManager != null && inputMethodManager.isActive(this)) {
                this.Z1.B();
            }
        }
    }

    public final void setHintTextColor(int i16) {
        this.f198195e = ColorStateList.valueOf(i16);
        w0();
    }

    public void setHorizontallyScrolling(boolean z16) {
        if (this.U != z16) {
            this.U = z16;
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setImeHintLocales(LocaleList localeList) {
        e0 e0Var;
        C();
        this.Z1.d();
        this.Z1.f218750j.f218882h = localeList;
        if (this.R) {
            int i16 = Build.VERSION.SDK_INT;
            Locale locale = localeList == null ? null : localeList.get(0);
            if (this.Q || (e0Var = this.Z1) == null) {
                return;
            }
            KeyListener dateTimeKeyListener = e0Var.f218755o;
            if (!(dateTimeKeyListener instanceof DigitsKeyListener)) {
                if (dateTimeKeyListener instanceof DateKeyListener) {
                    if (i16 >= 26) {
                        dateTimeKeyListener = DateKeyListener.getInstance(locale);
                    }
                } else if (dateTimeKeyListener instanceof TimeKeyListener) {
                    if (i16 >= 26) {
                        dateTimeKeyListener = TimeKeyListener.getInstance(locale);
                    }
                } else {
                    if (!(dateTimeKeyListener instanceof DateTimeKeyListener)) {
                        return;
                    }
                    if (i16 >= 26) {
                        dateTimeKeyListener = DateTimeKeyListener.getInstance(locale);
                    }
                }
            }
            boolean zR = R(this.Z1.f218756p);
            setKeyListenerOnly(dateTimeKeyListener);
            try {
                e0 e0Var2 = this.Z1;
                e0Var2.f218756p = e0Var2.f218755o.getInputType();
            } catch (IncompatibleClassChangeError unused) {
                this.Z1.f218756p = 1;
            }
            setInputTypeSingleLine(this.f198226x1);
            if (zR) {
                e0 e0Var3 = this.Z1;
                int i17 = e0Var3.f218756p;
                int i18 = i17 & 15;
                if (i18 == 1) {
                    e0Var3.f218756p = i17 | 128;
                } else if (i18 == 2) {
                    e0Var3.f218756p = i17 | 16;
                }
            }
        }
    }

    public void setImeOptions(int i16) {
        C();
        this.Z1.d();
        this.Z1.f218750j.f218875a = i16;
    }

    public void setIncludeFontPadding(boolean z16) {
        if (this.f198231z1 != z16) {
            this.f198231z1 = z16;
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setInputExtras(int i16) throws XmlPullParserException, Resources.NotFoundException, IOException {
        C();
        XmlResourceParser xml = getResources().getXml(i16);
        this.Z1.d();
        this.Z1.f218750j.f218879e = new Bundle();
        getResources().parseBundleExtras(xml, this.Z1.f218750j.f218879e);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setInputType(int r11) {
        /*
            r10 = this;
            int r0 = r10.getInputType()
            boolean r0 = R(r0)
            int r1 = r10.getInputType()
            r1 = r1 & 4095(0xfff, float:5.738E-42)
            r2 = 145(0x91, float:2.03E-43)
            r6 = 0
            r7 = 1
            if (r1 != r2) goto L16
            r1 = r7
            goto L17
        L16:
            r1 = r6
        L17:
            r10.k0(r11, r6)
            boolean r8 = R(r11)
            r3 = r11 & 4095(0xfff, float:5.738E-42)
            if (r3 != r2) goto L24
            r2 = r7
            goto L25
        L24:
            r2 = r6
        L25:
            if (r8 == 0) goto L38
            android.text.method.PasswordTransformationMethod r0 = android.text.method.PasswordTransformationMethod.getInstance()
            r10.setTransformationMethod(r0)
            r1 = 0
            r2 = 0
            r3 = 3
            r4 = 0
            r5 = -1
            r0 = r10
            r0.p0(r1, r2, r3, r4, r5)
            goto L66
        L38:
            if (r2 == 0) goto L4f
            android.text.method.TransformationMethod r0 = r10.H
            android.text.method.PasswordTransformationMethod r1 = android.text.method.PasswordTransformationMethod.getInstance()
            if (r0 != r1) goto L44
            r9 = r7
            goto L45
        L44:
            r9 = r6
        L45:
            r1 = 0
            r2 = 0
            r3 = 3
            r4 = 0
            r5 = -1
            r0 = r10
            r0.p0(r1, r2, r3, r4, r5)
            goto L67
        L4f:
            if (r0 != 0) goto L53
            if (r1 == 0) goto L66
        L53:
            r1 = 0
            r2 = 0
            r3 = -1
            r4 = 0
            r5 = -1
            r0 = r10
            r0.p0(r1, r2, r3, r4, r5)
            android.text.method.TransformationMethod r0 = r10.H
            android.text.method.PasswordTransformationMethod r1 = android.text.method.PasswordTransformationMethod.getInstance()
            if (r0 != r1) goto L66
            r9 = r7
            goto L67
        L66:
            r9 = r6
        L67:
            r0 = 131087(0x2000f, float:1.83692E-40)
            r0 = r0 & r11
            r1 = 131073(0x20001, float:1.83672E-40)
            if (r0 != r1) goto L71
            r6 = r7
        L71:
            r0 = r6 ^ 1
            boolean r1 = r10.f198226x1
            if (r1 != r0) goto L79
            if (r9 == 0) goto L7e
        L79:
            r1 = r8 ^ 1
            r10.r(r0, r1, r7)
        L7e:
            boolean r0 = r10.T()
            if (r0 != 0) goto L8d
            java.lang.CharSequence r0 = r10.A
            java.lang.CharSequence r0 = r10.e0(r0)
            r10.setTextInternal(r0)
        L8d:
            android.view.inputmethod.InputMethodManager r0 = r10.getInputMethodManager()
            if (r0 == 0) goto L96
            r0.restartInput(r10)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.setInputType(int):void");
    }

    public void setKeyListener(KeyListener keyListener) {
        this.Q = true;
        setKeyListenerOnly(keyListener);
        G();
        if (keyListener != null) {
            C();
            try {
                e0 e0Var = this.Z1;
                e0Var.f218756p = e0Var.f218755o.getInputType();
            } catch (IncompatibleClassChangeError unused) {
                this.Z1.f218756p = 1;
            }
            setInputTypeSingleLine(this.f198226x1);
        } else {
            e0 e0Var2 = this.Z1;
            if (e0Var2 != null) {
                e0Var2.f218756p = 0;
            }
        }
        InputMethodManager inputMethodManager = getInputMethodManager();
        if (inputMethodManager != null) {
            inputMethodManager.restartInput(this);
        }
    }

    public void setLastBaselineToBottomHeight(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = getPaint().getFontMetricsInt();
        int i17 = getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i16 > Math.abs(i17)) {
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), i16 - i17);
        }
    }

    public void setLetterSpacing(float f16) {
        if (f16 != this.K.getLetterSpacing()) {
            this.K.setLetterSpacing(f16);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setLineHeight(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i16 != fontMetricsInt) {
            float f16 = i16 - fontMetricsInt;
            if (this.f198225x0 == f16 && this.f198208p0 == 1.0f) {
                return;
            }
            this.f198225x0 = f16;
            this.f198208p0 = 1.0f;
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setLines(int i16) {
        this.f198209p1 = i16;
        this.f198228y0 = i16;
        this.f198211q1 = 1;
        this.f198203l1 = 1;
        requestLayout();
        invalidate();
    }

    public final void setLinkTextColor(int i16) {
        this.f198197f = ColorStateList.valueOf(i16);
        w0();
    }

    public final void setLinksClickable(boolean z16) {
        this.W = z16;
    }

    public void setMaxEms(int i16) {
        this.f198217t1 = i16;
        this.f198219u1 = 1;
        requestLayout();
        invalidate();
    }

    public void setMaxHeight(int i16) {
        this.f198228y0 = i16;
        this.f198203l1 = 2;
        requestLayout();
        invalidate();
    }

    public void setMaxLines(int i16) {
        this.f198228y0 = i16;
        this.f198203l1 = 1;
        requestLayout();
        invalidate();
    }

    public void setMaxWidth(int i16) {
        this.f198217t1 = i16;
        this.f198219u1 = 2;
        requestLayout();
        invalidate();
    }

    public void setMenuCallback(u uVar) {
        this.f198196e2 = uVar;
    }

    public void setMinEms(int i16) {
        this.f198221v1 = i16;
        this.f198223w1 = 1;
        requestLayout();
        invalidate();
    }

    public void setMinHeight(int i16) {
        this.f198209p1 = i16;
        this.f198211q1 = 2;
        requestLayout();
        invalidate();
    }

    public void setMinLines(int i16) {
        this.f198209p1 = i16;
        this.f198211q1 = 1;
        requestLayout();
        invalidate();
    }

    public void setMinWidth(int i16) {
        this.f198221v1 = i16;
        this.f198223w1 = 2;
        requestLayout();
        invalidate();
    }

    public final void setMovementMethod(g55.a aVar) {
        if (this.G != aVar) {
            this.G = aVar;
            if (aVar != null && this.B == null) {
                setText(this.A);
            }
            G();
            e0 e0Var = this.Z1;
            if (e0Var != null) {
                e0Var.z();
            }
        }
    }

    public void setOnEditorActionListener(h hVar) {
        C();
        this.Z1.d();
        this.Z1.f218750j.f218880f = hVar;
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        if (i16 != getPaddingLeft() || i18 != getPaddingRight() || i17 != getPaddingTop() || i19 != getPaddingBottom()) {
            X();
        }
        super.setPadding(i16, i17, i18, i19);
        invalidate();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i16, int i17, int i18, int i19) {
        if (i16 != getPaddingStart() || i18 != getPaddingEnd() || i17 != getPaddingTop() || i19 != getPaddingBottom()) {
            X();
        }
        super.setPaddingRelative(i16, i17, i18, i19);
        invalidate();
    }

    public void setPaintFlags(int i16) {
        if (this.K.getFlags() != i16) {
            this.K.setFlags(i16);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setPrivateImeOptions(String str) {
        C();
        this.Z1.d();
        this.Z1.f218750j.f218876b = str;
    }

    public void setRawInputType(int i16) {
        if (i16 == 0 && this.Z1 == null) {
            return;
        }
        C();
        this.Z1.f218756p = i16;
    }

    public void setReuseBrands(List<String> list) {
        if (list != null) {
            Set set = this.f198200g2;
            ((HashSet) set).clear();
            set.addAll(list);
        }
    }

    public void setReuseItems(List<String> list) {
        if (list != null) {
            Set set = this.f198198f2;
            ((HashSet) set).clear();
            set.addAll(list);
        }
    }

    public void setScroller(Scroller scroller) {
        this.D1 = scroller;
    }

    public void setSelectAllOnFocus(boolean z16) {
        C();
        this.Z1.f218763w = z16;
        if (z16) {
            CharSequence charSequence = this.A;
            if (charSequence instanceof Spannable) {
                return;
            }
            m0(charSequence, TextView.BufferType.SPANNABLE);
        }
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        isSelected();
        super.setSelected(z16);
    }

    public final void setShowSoftInputOnFocus(boolean z16) {
        C();
        this.Z1.f218766z = z16;
    }

    public void setSingleLine(boolean z16) {
        setInputTypeSingleLine(z16);
        r(z16, true, true);
    }

    public final void setSpannableFactory(Spannable.Factory factory) {
        this.f198205n = factory;
        setText(this.A);
    }

    public final void setText(CharSequence charSequence) {
        m0(charSequence, this.D);
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        this.f198218u = textClassifier;
    }

    public void setTextColor(int i16) {
        this.f198193d = ColorStateList.valueOf(i16);
        w0();
    }

    public void setTextCursorDrawable(Drawable drawable) {
        this.Q1 = drawable;
        this.P1 = 0;
        e0 e0Var = this.Z1;
        if (e0Var == null || e0Var.F != null) {
            return;
        }
        e0Var.F = e0Var.U.getTextCursorDrawable();
    }

    public void setTextIsSelectable(boolean z16) {
        if (z16 || this.Z1 != null) {
            C();
            e0 e0Var = this.Z1;
            if (e0Var.f218764x == z16) {
                return;
            }
            e0Var.f218764x = z16;
            setFocusableInTouchMode(z16);
            if (Build.VERSION.SDK_INT >= 26) {
                setFocusable(16);
            } else {
                setFocusable(z16);
            }
            setClickable(z16);
            setLongClickable(z16);
            setMovementMethod(z16 ? ArrowKeyMovementMethod.getInstance() : null);
            m0(this.A, z16 ? TextView.BufferType.SPANNABLE : TextView.BufferType.NORMAL);
            this.Z1.z();
        }
    }

    public final void setTextKeepState(CharSequence charSequence) {
        Spannable spannable;
        TextView.BufferType bufferType = this.D;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        int length = charSequence.length();
        m0(charSequence, bufferType);
        if ((selectionStart >= 0 || selectionEnd >= 0) && (spannable = this.B) != null) {
            Selection.setSelection(spannable, Math.max(0, Math.min(selectionStart, length)), Math.max(0, Math.min(selectionEnd, length)));
        }
    }

    public void setTextLocale(Locale locale) {
        this.N = true;
        this.K.setTextLocale(locale);
        if (this.M != null) {
            X();
            requestLayout();
            invalidate();
        }
    }

    public void setTextLocales(LocaleList localeList) {
        this.N = true;
        this.K.setTextLocales(localeList);
        if (this.M != null) {
            X();
            requestLayout();
            invalidate();
        }
    }

    public final void setTextOperationUser(UserHandle userHandle) {
        if (Objects.equals(this.K1, userHandle)) {
            return;
        }
        if (userHandle != null) {
            Process.myUserHandle().equals(userHandle);
        }
        this.K1 = userHandle;
    }

    public void setTextScaleX(float f16) {
        if (f16 != this.K.getTextScaleX()) {
            this.L = true;
            this.K.setTextScaleX(f16);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setTextSelectHandle(Drawable drawable) {
        if (drawable == null) {
            throw new NullPointerException("The text select handle should not be null.");
        }
        this.W1 = drawable;
        this.V1 = 0;
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.w(true);
        }
    }

    public void setTextSelectHandleLeft(Drawable drawable) {
        if (drawable == null) {
            throw new NullPointerException("The left text select handle should not be null.");
        }
        this.S1 = drawable;
        this.R1 = 0;
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.w(true);
        }
    }

    public void setTextSelectHandleRight(Drawable drawable) {
        if (drawable == null) {
            throw new NullPointerException("The right text select handle should not be null.");
        }
        this.U1 = drawable;
        this.T1 = 0;
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.w(true);
        }
    }

    public void setTextSize(float f16) {
        setTextSize(2, f16);
    }

    public final void setTransformationMethod(TransformationMethod transformationMethod) {
        Spannable spannable;
        TransformationMethod transformationMethod2 = this.H;
        if (transformationMethod == transformationMethod2) {
            return;
        }
        if (transformationMethod2 != null && (spannable = this.B) != null) {
            spannable.removeSpan(transformationMethod2);
        }
        this.H = transformationMethod;
        setText(this.A);
        boolean z16 = this.H instanceof PasswordTransformationMethod;
        this.I1 = getTextDirectionHeuristic();
    }

    public void setTypeface(Typeface typeface) {
        if (this.K.getTypeface() != typeface) {
            this.K.setTypeface(typeface);
            if (this.M != null) {
                X();
                requestLayout();
                invalidate();
            }
        }
    }

    public void setWidth(int i16) {
        this.f198221v1 = i16;
        this.f198217t1 = i16;
        this.f198223w1 = 2;
        this.f198219u1 = 2;
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public boolean showContextMenu() {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.getClass();
        }
        return super.showContextMenu();
    }

    public void t() {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.f218765y = true;
            s sVar = e0Var.f218751k;
            if (sVar != null) {
                int i16 = sVar.f218886c + 1;
                sVar.f218886c = i16;
                if (i16 == 1) {
                    sVar.f218887d = false;
                    sVar.f218892i = 0;
                    boolean z16 = sVar.f218889f;
                    CustomTextView customTextView = e0Var.U;
                    if (z16) {
                        sVar.f218890g = 0;
                        sVar.f218891h = customTextView.getText().length();
                    } else {
                        sVar.f218890g = -1;
                        sVar.f218891h = -1;
                        sVar.f218889f = false;
                    }
                    customTextView.getClass();
                }
            }
        }
    }

    public boolean t0() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:212:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean u(int r18) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.u(int):boolean");
    }

    public boolean u0() {
        g55.a aVar = this.G;
        if (aVar == null || !aVar.canSelectArbitrarily()) {
            return false;
        }
        return U() || (V() && (this.A instanceof Spannable) && isEnabled());
    }

    public boolean v() {
        return !(this.H instanceof PasswordTransformationMethod) && this.A.length() > 0 && L() && this.Z1 != null;
    }

    public void v0() {
        invalidate();
        int selectionStart = getSelectionStart();
        if (selectionStart >= 0 || (this.T & 112) == 80) {
            c0();
        }
        A();
        if (selectionStart >= 0) {
            this.O1 = true;
            e0 e0Var = this.Z1;
            if (e0Var != null) {
                e0Var.x();
            }
            u(selectionStart);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        g gVar;
        boolean zVerifyDrawable = super.verifyDrawable(drawable);
        if (!zVerifyDrawable && (gVar = this.f198230z) != null) {
            for (Drawable drawable2 : gVar.f218777b) {
                if (drawable == drawable2) {
                    return true;
                }
            }
        }
        return zVerifyDrawable;
    }

    public boolean w() {
        e0 e0Var;
        return !(this.H instanceof PasswordTransformationMethod) && this.A.length() > 0 && L() && (this.A instanceof Editable) && (e0Var = this.Z1) != null && e0Var.f218755o != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w0() {
        /*
            r7 = this;
            int[] r0 = r7.getDrawableState()
            android.content.res.ColorStateList r1 = r7.f198193d
            r2 = 0
            int r1 = r1.getColorForState(r0, r2)
            int r3 = r7.f198199g
            r4 = 1
            if (r1 == r3) goto L14
            r7.f198199g = r1
            r1 = r4
            goto L15
        L14:
            r1 = r2
        L15:
            android.content.res.ColorStateList r3 = r7.f198197f
            if (r3 == 0) goto L26
            int r3 = r3.getColorForState(r0, r2)
            android.text.TextPaint r5 = r7.K
            int r6 = r5.linkColor
            if (r3 == r6) goto L26
            r5.linkColor = r3
            r1 = r4
        L26:
            android.content.res.ColorStateList r3 = r7.f198195e
            if (r3 == 0) goto L3d
            int r0 = r3.getColorForState(r0, r2)
            int r2 = r7.f198201h
            if (r0 == r2) goto L3d
            r7.f198201h = r0
            java.lang.CharSequence r0 = r7.A
            int r0 = r0.length()
            if (r0 != 0) goto L3d
            goto L3e
        L3d:
            r4 = r1
        L3e:
            if (r4 == 0) goto L43
            r7.invalidate()
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.widget.cedit.edit.CustomTextView.w0():void");
    }

    public boolean x() {
        e0 e0Var;
        return (this.A instanceof Editable) && (e0Var = this.Z1) != null && e0Var.f218755o != null && getSelectionStart() >= 0 && getSelectionEnd() >= 0;
    }

    public int x0() {
        int extendedPaddingTop = getExtendedPaddingTop() - getScrollY();
        return (this.T & 112) != 48 ? extendedPaddingTop + K(false) : extendedPaddingTop;
    }

    public boolean y() {
        e0 e0Var;
        return (this.A.length() == 0 || (e0Var = this.Z1) == null || !e0Var.f218745e) ? false : true;
    }

    public final void z() {
        Layout layout;
        if ((getLayoutParams().width == -2 && (this.f198219u1 != this.f198223w1 || this.f198217t1 != this.f198221v1)) || ((this.E != null && this.F == null) || ((getRight() - getLeft()) - getCompoundPaddingLeft()) - getCompoundPaddingRight() <= 0)) {
            X();
            requestLayout();
            invalidate();
            return;
        }
        int height = this.M.getHeight();
        int width = this.M.getWidth();
        Layout layout2 = this.F;
        int width2 = layout2 == null ? 0 : layout2.getWidth();
        BoringLayout.Metrics metrics = f198188n2;
        W(width, width2, metrics, metrics, ((getRight() - getLeft()) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), false);
        if (this.f198227y != TextUtils.TruncateAt.MARQUEE) {
            if (getLayoutParams().height != -2 && getLayoutParams().height != -1) {
                invalidate();
                return;
            } else if (this.M.getHeight() == height && ((layout = this.F) == null || layout.getHeight() == height)) {
                invalidate();
                return;
            }
        }
        requestLayout();
        invalidate();
    }

    public CustomTextView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public final void setText(int i16) {
        setText(getContext().getResources().getText(i16));
    }

    public void setTextSize(int i16, float f16) {
        t0();
        Context context = getContext();
        Resources system = context == null ? Resources.getSystem() : context.getResources();
        this.P = i16;
        l0(TypedValue.applyDimension(i16, f16, system.getDisplayMetrics()), true);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: d */
        public int f198232d;

        /* renamed from: e */
        public int f198233e;

        /* renamed from: f */
        public CharSequence f198234f;

        /* renamed from: g */
        public boolean f198235g;

        /* renamed from: h */
        public final CharSequence f198236h;

        /* renamed from: i */
        public final ParcelableParcel f198237i;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.f198232d = -1;
            this.f198233e = -1;
        }

        public String toString() {
            String str = "TextView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " start=" + this.f198232d + " end=" + this.f198233e;
            if (this.f198234f != null) {
                str = str + " text=" + ((Object) this.f198234f);
            }
            return str + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            super.writeToParcel(parcel, i16);
            parcel.writeInt(this.f198232d);
            parcel.writeInt(this.f198233e);
            parcel.writeInt(this.f198235g ? 1 : 0);
            TextUtils.writeToParcel(this.f198234f, parcel, i16);
            CharSequence charSequence = this.f198236h;
            if (charSequence == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                TextUtils.writeToParcel(charSequence, parcel, i16);
            }
            ParcelableParcel parcelableParcel = this.f198237i;
            if (parcelableParcel == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelableParcel.writeToParcel(parcel, i16);
            }
        }

        public SavedState(Parcel parcel, e55.a aVar) {
            super(parcel);
            this.f198232d = -1;
            this.f198233e = -1;
            this.f198232d = parcel.readInt();
            this.f198233e = parcel.readInt();
            this.f198235g = parcel.readInt() != 0;
            this.f198234f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                this.f198236h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            }
            if (parcel.readInt() != 0) {
                this.f198237i = ParcelableParcel.CREATOR.createFromParcel(parcel);
            }
        }
    }

    public CustomTextView(Context context, AttributeSet attributeSet, int i16, int i17) throws Resources.NotFoundException, ClassNotFoundException {
        super(context, attributeSet, i16, i17);
        this.f198204m = Editable.Factory.getInstance();
        this.f198205n = Spannable.Factory.getInstance();
        this.D = TextView.BufferType.NORMAL;
        this.N = false;
        this.P = -1;
        this.Q = false;
        this.T = 8388659;
        this.W = true;
        this.f198208p0 = 1.0f;
        this.f198225x0 = 0.0f;
        this.f198228y0 = Integer.MAX_VALUE;
        this.f198203l1 = 1;
        this.f198209p1 = 0;
        this.f198211q1 = 1;
        this.f198213r1 = Integer.MAX_VALUE;
        this.f198215s1 = 1;
        this.f198217t1 = Integer.MAX_VALUE;
        this.f198219u1 = 2;
        this.f198221v1 = 0;
        this.f198223w1 = 2;
        this.f198229y1 = -1;
        this.f198231z1 = true;
        this.A1 = -1;
        this.J1 = f198184j2;
        this.L1 = 1714664933;
        this.O1 = true;
        this.P1 = R.attr.textCursorDrawable;
        this.R1 = R.attr.textSelectHandleLeft;
        this.T1 = R.attr.textSelectHandleRight;
        this.V1 = R.attr.textSelectHandle;
        this.X1 = -1;
        this.f198191b2 = new e55.a(this);
        this.f198192c2 = getContext().getResources().getColor(com.tencent.mm.R.color.j6);
        this.f198194d2 = false;
        this.f198198f2 = new HashSet();
        this.f198200g2 = new HashSet();
        M(context, attributeSet, i16, i17);
    }

    public final void setHintTextColor(ColorStateList colorStateList) {
        this.f198195e = colorStateList;
        w0();
    }

    public final void setLinkTextColor(ColorStateList colorStateList) {
        this.f198197f = colorStateList;
        w0();
    }

    public void setTextColor(ColorStateList colorStateList) {
        colorStateList.getClass();
        this.f198193d = colorStateList;
        w0();
    }

    @Override // android.view.View
    public boolean showContextMenu(float f16, float f17) {
        e0 e0Var = this.Z1;
        if (e0Var != null) {
            e0Var.getClass();
        }
        return super.showContextMenu(f16, f17);
    }

    public final void setHint(int i16) {
        setHint(getContext().getResources().getText(i16));
    }

    public void setTextCursorDrawable(int i16) {
        setTextCursorDrawable(i16 != 0 ? getContext().getDrawable(i16) : null);
    }

    public void setTextSelectHandle(int i16) {
        if (i16 != 0) {
            setTextSelectHandle(getContext().getDrawable(i16));
            return;
        }
        throw new IllegalArgumentException("The text select handle should be a valid drawable resource id.");
    }

    public void setTextSelectHandleLeft(int i16) {
        if (i16 != 0) {
            setTextSelectHandleLeft(getContext().getDrawable(i16));
            return;
        }
        throw new IllegalArgumentException("The text select left handle should be a valid drawable resource id.");
    }

    public void setTextSelectHandleRight(int i16) {
        if (i16 != 0) {
            setTextSelectHandleRight(getContext().getDrawable(i16));
            return;
        }
        throw new IllegalArgumentException("The text select right handle should be a valid drawable resource id.");
    }
}
