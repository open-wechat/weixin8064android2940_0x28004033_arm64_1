package qz3;

import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.smiley.k0;
import com.tencent.mm.smiley.p0;
import java.util.Map;

/* loaded from: classes12.dex */
public final class y {

    /* renamed from: a */
    public static final y f341259a = new y();

    /* renamed from: b */
    public static final oh5.g f341260b = oh5.h.a(x.f341258d);

    public final String a(String str, Integer num) {
        SnsMethodCalculate.markStartTimeMs("generateCacheKeyAboutFoldCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        if (str == null || num == null) {
            SnsMethodCalculate.markEndTimeMs("generateCacheKeyAboutFoldCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            return "";
        }
        String str2 = str + '+' + num;
        SnsMethodCalculate.markEndTimeMs("generateCacheKeyAboutFoldCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return str2;
    }

    public final Layout b(TextView textView, CharSequence charSequence, int i16) {
        DynamicLayout dynamicLayoutBuild;
        SnsMethodCalculate.markStartTimeMs("getDynamicLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 28) {
            SnsMethodCalculate.markStartTimeMs("makeDynamicLayoutNotBelow28", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            DynamicLayout.Builder hyphenationFrequency = DynamicLayout.Builder.obtain(charSequence, textView.getPaint(), i16).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            kotlin.jvm.internal.o.f(hyphenationFrequency, "setHyphenationFrequency(...)");
            if (i17 >= 26) {
                hyphenationFrequency.setJustificationMode(textView.getJustificationMode());
            }
            if (textView.getEllipsize() != null) {
                hyphenationFrequency.setEllipsize(textView.getEllipsize()).setEllipsizedWidth(i16);
            }
            hyphenationFrequency.setDisplayText(charSequence);
            dynamicLayoutBuild = hyphenationFrequency.build();
            kotlin.jvm.internal.o.f(dynamicLayoutBuild, "build(...)");
            SnsMethodCalculate.markEndTimeMs("makeDynamicLayoutNotBelow28", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        } else {
            SnsMethodCalculate.markStartTimeMs("makeDynamicLayoutBelow28", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            DynamicLayout dynamicLayout = new DynamicLayout(charSequence, charSequence, textView.getPaint(), i16, Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding(), textView.getEllipsize(), textView.getEllipsize() != null ? i16 : 0);
            SnsMethodCalculate.markEndTimeMs("makeDynamicLayoutBelow28", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            dynamicLayoutBuild = dynamicLayout;
        }
        SnsMethodCalculate.markEndTimeMs("getDynamicLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return dynamicLayoutBuild;
    }

    public final Map c() {
        SnsMethodCalculate.markStartTimeMs("getFoldCommentContentMap", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        Map map = (Map) ((oh5.n) f341260b).getValue();
        SnsMethodCalculate.markEndTimeMs("getFoldCommentContentMap", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return map;
    }

    public final oh5.l d(CharSequence content, TextView tv5, int i16, int i17, int i18, Layout layout) {
        SnsMethodCalculate.markStartTimeMs("getFoldCommentString", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(tv5, "tv");
        if (layout == null) {
            m2.e("MicroMsg.Improve.TextUtil", "getFoldCommentString error textMeasureLayout null", null);
            oh5.l lVar = new oh5.l("", Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("getFoldCommentString", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            return lVar;
        }
        int lineCount = layout.getLineCount();
        m2.j("MicroMsg.Improve.TextUtil", "getFoldCommentString >> lineCount: " + lineCount + " showLineCount: " + i18, null);
        if (lineCount <= i18) {
            m2.e("MicroMsg.Improve.TextUtil", "getFoldCommentString error lineCount <= maxShowCount", null);
            oh5.l lVar2 = new oh5.l("", Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("getFoldCommentString", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            return lVar2;
        }
        double d16 = i16 - i17;
        int i19 = i18 - 1;
        int lineEnd = layout.getLineEnd(i19);
        int lineStart = layout.getLineStart(i19);
        int iMin = Integer.min(content.length() - 1, lineEnd);
        if (lineStart < 0 || iMin >= content.length() || lineStart >= iMin) {
            m2.e("MicroMsg.Improve.TextUtil", "getFoldCommentString error,start:" + lineStart + " last:" + iMin, null);
            oh5.l lVar3 = new oh5.l("", Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("getFoldCommentString", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            return lVar3;
        }
        CharSequence charSequenceSubSequence = content.subSequence(lineStart, iMin);
        int i26 = (int) ((lineEnd - lineStart) * (d16 / i16));
        boolean z16 = p0.f182848d;
        int iH = k0.f182819a.h(charSequenceSubSequence.toString(), 0, i26) + lineStart;
        layout.getLineVisibleEnd(0);
        oh5.l lVar4 = new oh5.l(content.subSequence(0, iH), Boolean.TRUE);
        SnsMethodCalculate.markEndTimeMs("getFoldCommentString", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return lVar4;
    }

    public final Layout e(TextView textView, CharSequence charSequence, int i16) {
        Layout layoutF;
        SnsMethodCalculate.markStartTimeMs("getMeasureTextLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        kotlin.jvm.internal.o.g(textView, "textView");
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = "";
        }
        int iMax = Math.max((i16 - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight(), 0);
        try {
            layoutF = b(textView, charSequence, iMax);
        } catch (Exception e16) {
            m2.e("MicroMsg.Improve.TextUtil", "getMeasureTextLayout: DynamicLayout failed: " + e16, null);
            layoutF = null;
        }
        if (layoutF == null) {
            try {
                layoutF = f(textView, charSequence.toString(), iMax);
            } catch (Exception e17) {
                m2.e("MicroMsg.Improve.TextUtil", "getMeasureTextLayout: StaticLayout failed: " + e17, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getMeasureTextLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return layoutF;
    }

    public final StaticLayout f(TextView textView, CharSequence charSequence, int i16) {
        SnsMethodCalculate.markStartTimeMs("getStaticLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textView.getPaint(), i16).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
        kotlin.jvm.internal.o.f(hyphenationFrequency, "setHyphenationFrequency(...)");
        if (Build.VERSION.SDK_INT >= 26) {
            hyphenationFrequency.setJustificationMode(textView.getJustificationMode());
        }
        if (textView.getEllipsize() != null && textView.getKeyListener() == null) {
            hyphenationFrequency.setEllipsize(textView.getEllipsize()).setEllipsizedWidth(i16);
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        kotlin.jvm.internal.o.f(staticLayoutBuild, "build(...)");
        SnsMethodCalculate.markEndTimeMs("getStaticLayout", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return staticLayoutBuild;
    }

    public final int g(TextView textView, CharSequence charSequence, int i16) {
        Layout layoutE;
        SnsMethodCalculate.markStartTimeMs("getTextViewLines", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        kotlin.jvm.internal.o.g(textView, "textView");
        if (charSequence == null || charSequence.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("getTextViewLines", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
            return 0;
        }
        try {
            layoutE = e(textView, charSequence, i16);
        } catch (Exception e16) {
            m2.e("MicroMsg.Improve.TextUtil", "getTextViewLines: failed: " + e16, null);
        }
        int lineCount = layoutE != null ? layoutE.getLineCount() : 0;
        int iMax = Math.max(lineCount, 0);
        SnsMethodCalculate.markEndTimeMs("getTextViewLines", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        return iMax;
    }
}
