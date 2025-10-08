package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\b\u001d\u0010\u001eB#\b\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u0004\u00a2\u0006\u0004\b\u001d\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\f\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\"\u0010\u0014\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0013\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderRedDotTextView;", "Landroid/widget/FrameLayout;", "", "Lm00/q0;", "", "getHighLightHeight", "Landroid/view/View;", "getView", "d", "I", "getDROP_TITLE", "()I", "DROP_TITLE", "e", "getDROP_ALL", "DROP_ALL", "t", "getDropStat", "setDropStat", "(I)V", "dropStat", "u", "getRowCount", "setRowCount", "rowCount", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "finder-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderRedDotTextView extends FrameLayout implements r75.a0, m00.q0 {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f123625w = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final int DROP_TITLE;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int DROP_ALL;

    /* renamed from: f, reason: collision with root package name */
    public int f123628f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f123629g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f123630h;

    /* renamed from: i, reason: collision with root package name */
    public View f123631i;

    /* renamed from: m, reason: collision with root package name */
    public WeImageView f123632m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f123633n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f123634o;

    /* renamed from: p, reason: collision with root package name */
    public int f123635p;

    /* renamed from: q, reason: collision with root package name */
    public int f123636q;

    /* renamed from: r, reason: collision with root package name */
    public float f123637r;

    /* renamed from: s, reason: collision with root package name */
    public String f123638s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int dropStat;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    public int rowCount;

    /* renamed from: v, reason: collision with root package name */
    public final String f123641v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRedDotTextView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        ((m00.r0) bv4.n0.c(m00.r0.class)).getClass();
        this.DROP_TITLE = 1;
        ((m00.r0) bv4.n0.c(m00.r0.class)).getClass();
        this.DROP_ALL = 2;
        this.f123629g = true;
        this.f123638s = "";
        String string = getResources().getString(R.string.esk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f123641v = string;
        h(context, attributeSet);
    }

    public static void c(FinderRedDotTextView finderRedDotTextView, int i16, TextView textView, int i17, Object obj) {
        if ((i17 & 2) != 0 && (textView = finderRedDotTextView.f123630h) == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        finderRedDotTextView.getClass();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = i16;
        textView.setLayoutParams(layoutParams);
    }

    private final int getHighLightHeight() {
        int dimension = (int) getResources().getDimension(R.dimen.f36506cn);
        TextView textView = this.f123633n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i16 = fontMetricsInt.descent - fontMetricsInt.ascent;
        return (!this.f123634o || dimension <= i16) ? i16 : dimension;
    }

    public final void a() {
        View view = this.f123631i;
        if (view == null) {
            kotlin.jvm.internal.o.o("highLightContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        TextView textView = this.f123630h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        marginLayoutParams.bottomMargin = ((fontMetricsInt.descent - fontMetricsInt.ascent) / 2) - (getHighLightHeight() / 2);
        View view2 = this.f123631i;
        if (view2 != null) {
            view2.setLayoutParams(marginLayoutParams);
        } else {
            kotlin.jvm.internal.o.o("highLightContainer");
            throw null;
        }
    }

    public final void b(int i16, String str, String str2, boolean z16) {
        Object[] objArr;
        int i17;
        Object[] objArr2;
        TextView textView;
        int i18;
        Object[] objArr3;
        String string = str;
        TextView textView2 = this.f123633n;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        float fMeasureText = textView2.getPaint().measureText(str2);
        int iF = f(z16);
        float f16 = i16;
        float f17 = iF;
        int i19 = (int) (((f16 - fMeasureText) - f17) - this.f123628f);
        int i26 = i19 < 0 ? 0 : i19;
        int length = str.length();
        TextView textView3 = this.f123630h;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        StaticLayout staticLayout = new StaticLayout(str, 0, length, textView3.getPaint(), i26, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        this.f123635p = staticLayout.getLineEnd(0);
        TextView textView4 = this.f123633n;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        this.f123637r = textView4.getPaint().measureText(str2) + f(z16) + this.f123628f;
        TextView textView5 = this.f123630h;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        this.f123636q = (int) (this.f123637r / textView5.getPaint().measureText("\u6211"));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "adjustLayout lineWithIconMaxWordCount:" + this.f123635p + " subTitleWidthWordCount:" + this.f123636q + " endGapWidth:" + this.f123628f, null);
        TextView textView6 = this.f123633n;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        int i27 = textView6.getVisibility() == 0 ? (int) (fMeasureText + f17 + this.f123628f) : iF;
        if (staticLayout.getLineCount() == 1) {
            setRowCount(1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "adjustSingleLineTitle:".concat(string), null);
            TextView textView7 = this.f123630h;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("titleTextView");
                throw null;
            }
            textView7.setText(string);
            TextView textView8 = this.f123630h;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("titleTextView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = textView8.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(i27);
            textView8.setLayoutParams(marginLayoutParams);
            a();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "onMultiLineAverageWordLine:".concat(string), null);
        int length2 = str.length();
        TextView textView9 = this.f123630h;
        if (textView9 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        int i28 = i27;
        StaticLayout staticLayout2 = new StaticLayout(str, 0, length2, textView9.getPaint(), i16, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        int lineEnd = staticLayout2.getLineEnd(0);
        int length3 = str.length();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "titleWordCount :" + length3 + " fullLineMaxWordCount:" + lineEnd + " lineWithIconMaxWordCount:" + this.f123635p, null);
        int i29 = lineEnd + this.f123635p;
        if (length3 > i29 || (length3 == i29 && !TextUtils.isEmpty(str2))) {
            e(i16, str, str2);
            return;
        }
        if (staticLayout2.getLineCount() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "onMultiLineAverageWordLine direct padding new line", null);
            d(string, i16, str2);
            return;
        }
        int i36 = ((this.f123636q + length3) + 1) / 2;
        if (i36 > length3) {
            i36 = length3;
        }
        TextView textView10 = this.f123630h;
        if (textView10 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        float fMeasureText2 = textView10.getPaint().measureText(string.subSequence(0, i36).toString());
        TextView textView11 = this.f123630h;
        if (textView11 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        float fMeasureText3 = textView11.getPaint().measureText(string.subSequence(i36, length3).toString()) + this.f123637r;
        if (f16 < (fMeasureText2 < fMeasureText3 ? fMeasureText3 : fMeasureText2)) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotTextView", "drop for content too long!", null);
        }
        float f18 = fMeasureText2 < fMeasureText3 ? fMeasureText3 : fMeasureText2;
        float f19 = i28;
        if (f18 < f19) {
            f18 = f19;
        }
        if (f18 > f16) {
            f18 = f16;
        }
        int i37 = (int) f18;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "averageCount:" + i36 + " firstLineWidth:" + fMeasureText2 + " lastLineWidth:" + fMeasureText3 + " viewWidth:" + i37 + " maxWidth:" + i16, null);
        c(this, i37, null, 2, null);
        if (i37 >= i28 || TextUtils.isEmpty(str)) {
            objArr = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "adjustTextViewWidth: calcSubTitleMaxWidth", null);
            int iF2 = (i37 - (length3 > i36 ? this.f123628f : 0)) - f(this.f123634o);
            TextView textView12 = this.f123633n;
            if (textView12 == null) {
                kotlin.jvm.internal.o.o("highLightTextView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = textView12.getLayoutParams();
            layoutParams2.width = iF2;
            textView12.setLayoutParams(layoutParams2);
            objArr = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "onMultiLineTitle:".concat(string), objArr);
        int length4 = str.length();
        TextView textView13 = this.f123630h;
        if (textView13 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        StaticLayout staticLayout3 = new StaticLayout(str, 0, length4, textView13.getPaint(), i37, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true);
        TextView textView14 = this.f123630h;
        if (textView14 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        int maxLines = textView14.getMaxLines();
        if (staticLayout3.getLineCount() < maxLines) {
            d(string, i37, str2);
            return;
        }
        int lineEnd2 = staticLayout3.getLineEnd(maxLines - 2);
        String string2 = string.subSequence(lineEnd2, str.length()).toString();
        int i38 = i37 - i28;
        if (i38 <= 0) {
            i38 = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "preLastLineText:" + string2 + "  preLastLineWidth:" + i38, null);
        int length5 = string2.length();
        TextView textView15 = this.f123630h;
        if (textView15 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        boolean z17 = new StaticLayout(string2, 0, length5, textView15.getPaint(), i38, Layout.Alignment.ALIGN_NORMAL, 1.0f, 1.0f, true).getLineCount() > 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "onMultiLineTitle isNeedEllipse:" + z17, null);
        if (z17) {
            e(i37, string, str2);
            return;
        }
        if (this.f123629g) {
            StringBuilder sb6 = new StringBuilder();
            int i39 = lineEnd2 - 1;
            int i46 = i39;
            while (string.charAt(i46) == ' ') {
                i46--;
            }
            if (i46 < 0 || i46 == i39) {
                i17 = 0;
                if (i46 == 0) {
                    objArr3 = null;
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotTextView", "filterLineChars index == 0", null);
                } else {
                    objArr3 = null;
                    sb6.append(string.subSequence(0, lineEnd2));
                }
            } else {
                int i47 = i46 + 1;
                sb6.append(string.subSequence(i47, lineEnd2));
                i17 = 0;
                sb6.append(string.subSequence(0, i47));
                objArr3 = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "filterLineChars newTitleBuilder 1:" + ((Object) sb6), objArr3);
            char cCharAt = string.charAt(lineEnd2);
            if (((cCharAt == '\u3002' || cCharAt == '?' || cCharAt == '!' || cCharAt == '\uff0c' || cCharAt == '\u3001' || cCharAt == '\uff1b' || cCharAt == ':' || cCharAt == '\'') ? 1 : i17) != 0) {
                lineEnd2++;
            }
            if (lineEnd2 < str.length()) {
                sb6.append(string.subSequence(lineEnd2, str.length()));
            }
            objArr2 = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "filterLineChars newTitleBuilder 2:" + ((Object) sb6), null);
            String string3 = sb6.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            string = string3;
        } else {
            i17 = 0;
            objArr2 = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "adjustMultiLineTitle:".concat(string), objArr2);
        TextView textView16 = this.f123630h;
        if (textView16 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        int length6 = string.length();
        if (length6 > string.length() || i28 == 0) {
            textView = null;
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotTextView", "addPadding paddingIndex out of limit! needPaddingWidth:" + i28 + " paddingIndex:" + length6, null);
        } else {
            TextView textView17 = this.f123630h;
            if (textView17 == null) {
                kotlin.jvm.internal.o.o("titleTextView");
                throw null;
            }
            float fMeasureText4 = textView17.getPaint().measureText(" ");
            float f26 = f19 / fMeasureText4;
            float f27 = this.f123628f / fMeasureText4;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "getPaddingWordCount :ret " + f26 + " ratio:" + f27, null);
            if (Float.isInfinite(f26) || Float.isNaN(f26)) {
                i18 = i17;
            } else {
                float f28 = 10;
                i18 = (((double) ((f26 * f28) % f28)) >= 4.0d || ((double) f27) <= 2.0d) ? ((int) f26) + 1 : (int) f26;
            }
            StringBuilder sb7 = new StringBuilder(string);
            while (i18 > 0) {
                sb7.append(" ");
                i18--;
            }
            textView = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "addPadding :" + ((Object) sb7), null);
            string = sb7.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        textView16.setText(string);
        setRowCount(2);
        a();
        c(this, i37, textView, 2, textView);
    }

    public final void d(String str, int i16, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "adjustTitleByNewLine direct padding new line", null);
        TextView textView = this.f123630h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        textView.setText(str + '\n');
        setRowCount(2);
        a();
        TextView textView2 = this.f123630h;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        int iMeasureText = (int) textView2.getPaint().measureText(str);
        if (iMeasureText > i16) {
            iMeasureText = i16;
        }
        c(this, iMeasureText, null, 2, null);
        if (!i(i16, str2)) {
            setDropStat(this.DROP_TITLE);
            View view = this.f123631i;
            if (view == null) {
                kotlin.jvm.internal.o.o("highLightContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "adjustTitleByNewLine", "(Ljava/lang/String;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "adjustTitleByNewLine", "(Ljava/lang/String;ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView3 = this.f123633n;
        if (textView3 != null) {
            textView3.setMaxWidth((i16 - 0) - f(this.f123634o));
        } else {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
    }

    public final void e(int i16, String str, String str2) {
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "dropSubTitle highlightTitle:" + str2, null);
        if (!TextUtils.isEmpty(str2) || this.f123634o) {
            setDropStat(this.DROP_TITLE);
            return;
        }
        View view = this.f123631i;
        if (view == null) {
            kotlin.jvm.internal.o.o("highLightContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "dropSubTitle", "(ILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "dropSubTitle", "(ILjava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c(this, i16, null, 2, null);
        TextView textView = this.f123630h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        textView.setText("");
        setRowCount(2);
        if (kotlin.jvm.internal.o.b(str, this.f123641v)) {
            ((m00.r0) bv4.n0.c(m00.r0.class)).getClass();
            i17 = 3;
        } else {
            i17 = this.DROP_ALL;
        }
        setDropStat(i17);
    }

    public final int f(boolean z16) {
        if (z16) {
            return (int) getResources().getDimension(R.dimen.f36506cn);
        }
        return 0;
    }

    public final boolean g(int i16, String str, String str2) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (i(i16, str2)) {
            return true;
        }
        setDropStat(this.DROP_ALL);
        View view = this.f123631i;
        if (view == null) {
            kotlin.jvm.internal.o.o("highLightContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "handleHighLight", "(ILjava/lang/String;Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "handleHighLight", "(ILjava/lang/String;Ljava/lang/String;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    public final int getDROP_ALL() {
        return this.DROP_ALL;
    }

    public final int getDROP_TITLE() {
        return this.DROP_TITLE;
    }

    @Override // m00.q0
    public int getDropStat() {
        return this.dropStat;
    }

    @Override // m00.q0
    public int getRowCount() {
        return this.rowCount;
    }

    @Override // m00.q0
    public View getView() {
        return this;
    }

    public final void h(Context context, AttributeSet attributeSet) {
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12.q2.f225568f);
        kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.f123628f = dimensionPixelSize;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "init : endGapWidth:" + this.f123628f, null);
        } catch (Throwable th6) {
            typedArrayObtainStyledAttributes.recycle();
            throw th6;
        }
    }

    public final boolean i(int i16, String str) {
        TextView textView = this.f123633n;
        if (textView != null) {
            return ((float) i16) >= ((float) f(this.f123634o)) + textView.getPaint().measureText(str);
        }
        kotlin.jvm.internal.o.o("highLightTextView");
        throw null;
    }

    public final boolean j(String str) {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f123638s) && kotlin.jvm.internal.o.b(this.f123638s, str)) {
            WeImageView weImageView = this.f123632m;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
            if (weImageView.getDrawable() != null) {
                return true;
            }
        }
        return false;
    }

    public final void k(String str, int i16, int i17, String str2, int i18) {
        if (TextUtils.isEmpty(str) && !this.f123634o) {
            View view = this.f123631i;
            if (view == null) {
                kotlin.jvm.internal.o.o("highLightContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "preHandleHighLight", "(Ljava/lang/String;IILjava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "preHandleHighLight", "(Ljava/lang/String;IILjava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f123628f = 0;
            return;
        }
        View view2 = this.f123631i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("highLightContainer");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "preHandleHighLight", "(Ljava/lang/String;IILjava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "preHandleHighLight", "(Ljava/lang/String;IILjava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f123633n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        textView.setTextSize(0, getResources().getDimension(i16));
        TextView textView2 = this.f123633n;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        textView2.setTextColor(i17);
        TextView textView3 = this.f123633n;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        textView3.setText(str);
        if (TextUtils.isEmpty(str)) {
            TextView textView4 = this.f123633n;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("highLightTextView");
                throw null;
            }
            textView4.setVisibility(8);
        } else {
            TextView textView5 = this.f123633n;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("highLightTextView");
                throw null;
            }
            textView5.setVisibility(0);
        }
        if (!this.f123634o) {
            WeImageView weImageView = this.f123632m;
            if (weImageView != null) {
                weImageView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
        }
        if (j(str2 == null ? "" : str2)) {
            WeImageView weImageView2 = this.f123632m;
            if (weImageView2 != null) {
                weImageView2.setIconColor(i18);
                return;
            } else {
                kotlin.jvm.internal.o.o("highLightIcon");
                throw null;
            }
        }
        WeImageView weImageView3 = this.f123632m;
        if (weImageView3 == null) {
            kotlin.jvm.internal.o.o("highLightIcon");
            throw null;
        }
        weImageView3.setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "loadHighLightIcon: iconUrl" + str2 + " highLightColor:" + i18, null);
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(str2, f40.f119622f), p1Var.h(oe2.o1.f319036r));
        kotlin.jvm.internal.o.e(cVarB, "null cannot be cast to non-null type com.tencent.mm.loader.builder.RequestBuilder<com.tencent.mm.loader.model.data.ILoaderData, android.graphics.Bitmap>");
        cVarB.f247285d = new kh(this, str2, i18);
        cVarB.f247291j = new mh(str2, this, i18);
        cVarB.f247290i = new nh(this);
        cVarB.f();
        WeImageView weImageView4 = this.f123632m;
        if (weImageView4 != null) {
            weImageView4.setIconColor(i18);
        } else {
            kotlin.jvm.internal.o.o("highLightIcon");
            throw null;
        }
    }

    public final void l(int i16) {
        this.f123635p = 0;
        this.f123636q = 0;
        this.f123637r = 0.0f;
        setDropStat(0);
        setRowCount(1);
        if (this.f123628f == 0) {
            this.f123628f = (int) getResources().getDimension(R.dimen.f36550dv);
        }
        TextView textView = this.f123630h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTextView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginEnd(0);
        textView.setLayoutParams(marginLayoutParams);
        int dimension = (int) getResources().getDimension(R.dimen.f36550dv);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMarginEnd(dimension);
        setLayoutParams(marginLayoutParams2);
        c(this, -2, null, 2, null);
        TextView textView2 = this.f123633n;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
        layoutParams3.width = -2;
        textView2.setLayoutParams(layoutParams3);
        TextView textView3 = this.f123633n;
        if (textView3 != null) {
            textView3.setMaxWidth(i16);
        } else {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
    }

    public void m(int i16, String str, String str2, int i17, int i18, int i19, String str3, boolean z16) {
        String string;
        String str4 = str2;
        try {
            StringBuilder sb6 = new StringBuilder("maxWidth:");
            sb6.append(i16);
            sb6.append("  title:");
            sb6.append(str);
            sb6.append(" highlightTitle:");
            sb6.append(str4);
            sb6.append(" highLightColor:");
            sb6.append(i18);
            sb6.append(" iconUrl:");
            sb6.append(str3);
            sb6.append(" end:");
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            sb6.append(((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd());
            sb6.append(" width:");
            sb6.append(getWidth());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", sb6.toString(), null);
            if (i16 < 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams.getMarginEnd() == 0) {
                marginLayoutParams.setMarginEnd((int) getResources().getDimension(R.dimen.f36550dv));
                setLayoutParams(marginLayoutParams);
            }
            String str5 = (str == null || (string = wk5.n0.q0(str).toString()) == null) ? "" : string;
            TextView textView = this.f123630h;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleTextView");
                throw null;
            }
            textView.setText(str5);
            this.f123629g = z16;
            if (TextUtils.isEmpty(str5)) {
                TextView textView2 = this.f123630h;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("titleTextView");
                    throw null;
                }
                textView2.setVisibility(8);
            } else {
                TextView textView3 = this.f123630h;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("titleTextView");
                    throw null;
                }
                textView3.setVisibility(0);
            }
            this.f123634o = !com.tencent.mm.sdk.platformtools.x8.K0(str3);
            l(i16);
            String str6 = str5;
            k(str2, i17, i18, str3, i19);
            if (g(i16, str6, str4 == null ? "" : str4)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "handleHighLight return maxWidth:" + i16, null);
            } else {
                if (str4 == null) {
                    str4 = "";
                }
                b(i16, str6, str4, this.f123634o);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.RedDotTextView", e16, "setRedDotText", new Object[0]);
            TextView textView4 = this.f123630h;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("titleTextView");
                throw null;
            }
            textView4.setText("");
            View view = this.f123631i;
            if (view == null) {
                kotlin.jvm.internal.o.o("highLightContainer");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "setRedDotText", "(ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderRedDotTextView", "setRedDotText", "(ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        m00.r0 r0Var = (m00.r0) bv4.n0.c(m00.r0.class);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((mo2.k) r0Var).getClass();
        com.tencent.mm.ui.ad.b(context).inflate(R.layout.cdj, (ViewGroup) this, true);
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        View viewFindViewById = findViewById(R.id.lqm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123630h = (TextView) viewFindViewById;
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        View viewFindViewById2 = findViewById(R.id.lqh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123631i = viewFindViewById2;
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        View viewFindViewById3 = findViewById(R.id.lqj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123633n = (TextView) viewFindViewById3;
        ((mo2.k) ((m00.r0) bv4.n0.c(m00.r0.class))).getClass();
        View viewFindViewById4 = findViewById(R.id.lqi);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123632m = (WeImageView) viewFindViewById4;
        TextView textView = this.f123633n;
        if (textView != null) {
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        } else {
            kotlin.jvm.internal.o.o("highLightTextView");
            throw null;
        }
    }

    @Override // m00.q0
    public void setDropStat(int i16) {
        this.dropStat = i16;
    }

    public void setRowCount(int i16) {
        this.rowCount = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderRedDotTextView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        ((m00.r0) bv4.n0.c(m00.r0.class)).getClass();
        this.DROP_TITLE = 1;
        ((m00.r0) bv4.n0.c(m00.r0.class)).getClass();
        this.DROP_ALL = 2;
        this.f123629g = true;
        this.f123638s = "";
        String string = getResources().getString(R.string.esk);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f123641v = string;
        h(context, attributeSet);
    }
}
