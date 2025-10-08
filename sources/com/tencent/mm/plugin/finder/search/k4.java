package com.tencent.mm.plugin.finder.search;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import wq4.ox0;

/* loaded from: classes2.dex */
public final class k4 {

    /* renamed from: c, reason: collision with root package name */
    public static ox0 f118309c;

    /* renamed from: a, reason: collision with root package name */
    public static final k4 f118307a = new k4();

    /* renamed from: b, reason: collision with root package name */
    public static final int f118308b = is4.a.B(com.tencent.mm.sdk.platformtools.a3.f181960a) - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 72);

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f118310d = new ConcurrentHashMap();

    public final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "<font color=\"#06AD56\">";
        }
        return "<font color=" + str + '>';
    }

    public final Spanned b(String origin, TextPaint textPaint, int i16, String highLightFontColor, boolean z16) {
        int i17;
        int spanEnd;
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(textPaint, "textPaint");
        kotlin.jvm.internal.o.g(highLightFontColor, "highLightFontColor");
        String replacement = a(highLightFontColor);
        Pattern patternCompile = Pattern.compile("<em class=\"highlight\">");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(replacement, "replacement");
        String strReplaceAll = patternCompile.matcher(origin).replaceAll(replacement);
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("</em>");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("</font>");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        Spanned spannedFromHtml = Html.fromHtml(strReplaceAll2);
        float f16 = i16;
        if (textPaint.measureText(spannedFromHtml.toString()) <= f16 || !(spannedFromHtml instanceof SpannableStringBuilder)) {
            return spannedFromHtml;
        }
        float textSize = f16 - (z16 ? textPaint.getTextSize() * 2 : 0.0f);
        float fMeasureText = textPaint.measureText("\u2026");
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), ForegroundColorSpan.class);
        if (foregroundColorSpanArr != null) {
            int length = foregroundColorSpanArr.length;
            int i18 = 0;
            i17 = 0;
            spanEnd = 0;
            while (i18 < length) {
                ForegroundColorSpan foregroundColorSpan = foregroundColorSpanArr[i18];
                int spanStart = spannedFromHtml.getSpanStart(foregroundColorSpan);
                i18++;
                spanEnd = spannedFromHtml.getSpanEnd(foregroundColorSpan);
                i17 = spanStart;
            }
        } else {
            i17 = 0;
            spanEnd = 0;
        }
        if (spanEnd == 0) {
            return spannedFromHtml;
        }
        Spanned spanned = spannedFromHtml;
        float fMeasureText2 = textPaint.measureText(spanned, 0, i17);
        float fMeasureText3 = textPaint.measureText(spanned, i17, spanEnd);
        float fMeasureText4 = textPaint.measureText(spanned, spanEnd, spannedFromHtml.length());
        CharSequence charSequenceSubSequence = spannedFromHtml.subSequence(0, i17);
        CharSequence charSequenceSubSequence2 = spannedFromHtml.subSequence(i17, spanEnd);
        CharSequence charSequenceSubSequence3 = spannedFromHtml.subSequence(spanEnd, spannedFromHtml.length());
        if (fMeasureText2 + fMeasureText3 + fMeasureText < textSize) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceSubSequence);
            spannableStringBuilder.append(charSequenceSubSequence2);
            spannableStringBuilder.append(TextUtils.ellipsize(charSequenceSubSequence3, textPaint, (textSize - fMeasureText2) - fMeasureText3, TextUtils.TruncateAt.END));
            return spannableStringBuilder;
        }
        float f17 = fMeasureText + fMeasureText3;
        if (f17 + fMeasureText4 < textSize) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append(TextUtils.ellipsize(charSequenceSubSequence, textPaint, (textSize - fMeasureText3) - fMeasureText4, TextUtils.TruncateAt.START));
            spannableStringBuilder2.append(charSequenceSubSequence2);
            spannableStringBuilder2.append(charSequenceSubSequence3);
            return spannableStringBuilder2;
        }
        if (f17 + fMeasureText >= textSize) {
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append(TextUtils.ellipsize(charSequenceSubSequence2, textPaint, textSize, TextUtils.TruncateAt.END));
            return spannableStringBuilder3;
        }
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
        float f18 = (textSize - fMeasureText3) / 2;
        spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence, textPaint, f18, TextUtils.TruncateAt.START));
        spannableStringBuilder4.append(charSequenceSubSequence2);
        spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence3, textPaint, f18, TextUtils.TruncateAt.END));
        return spannableStringBuilder4;
    }

    public final Spanned c(String origin, String highLightFontColor) {
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(highLightFontColor, "highLightFontColor");
        String replacement = a(highLightFontColor);
        Pattern patternCompile = Pattern.compile("<em class=\"highlight\">");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(replacement, "replacement");
        String strReplaceAll = patternCompile.matcher(origin).replaceAll(replacement);
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("</em>");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("</font>");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        Spanned spannedFromHtml = Html.fromHtml(strReplaceAll2);
        if (spannedFromHtml instanceof SpannableStringBuilder) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannedFromHtml.getSpans(0, spannedFromHtml.length(), ForegroundColorSpan.class);
            if (foregroundColorSpanArr != null) {
                for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                    int spanStart = spannedFromHtml.getSpanStart(foregroundColorSpan);
                    int spanEnd = spannedFromHtml.getSpanEnd(foregroundColorSpan);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(spanStart);
                    sb6.append(' ');
                    sb6.append(spanEnd);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.Hightlight", sb6.toString(), null);
                }
            }
        }
        kotlin.jvm.internal.o.d(spannedFromHtml);
        return spannedFromHtml;
    }

    public final String d(String origin) {
        kotlin.jvm.internal.o.g(origin, "origin");
        Pattern patternCompile = Pattern.compile("<em class=\"highlight\">");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(origin).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("</em>");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        return strReplaceAll2;
    }
}
