package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.Layout;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter;

/* loaded from: classes4.dex */
public final class lu {

    /* renamed from: a */
    public final Context f159872a;

    /* renamed from: b */
    public final String f159873b;

    /* renamed from: c */
    public int f159874c;

    /* renamed from: d */
    public int f159875d;

    /* renamed from: e */
    public int f159876e;

    /* renamed from: f */
    public boolean f159877f;

    /* renamed from: g */
    public d55.g f159878g;

    /* renamed from: h */
    public WrapScollview f159879h;

    /* renamed from: i */
    public AbsSnsUploadSayFooter f159880i;

    public lu(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f159872a = context;
        this.f159873b = "MicroMsg.SnsUpload.InputScrollHelper";
        this.f159876e = -1;
    }

    public static final mu a(lu luVar, int i16, Layout layout, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        luVar.getClass();
        SnsMethodCalculate.markStartTimeMs("buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        AbsSnsUploadSayFooter absSnsUploadSayFooter = luVar.f159880i;
        String str = luVar.f159873b;
        mu muVar = null;
        if (absSnsUploadSayFooter == null || luVar.f159878g == null || luVar.f159879h == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "buildScrollCursorTask: view null", null);
            SnsMethodCalculate.markEndTimeMs("buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        } else if (layout == null || layout.getLineCount() < 0) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "buildScrollCursorTask: editTextLayout error", null);
            SnsMethodCalculate.markEndTimeMs("buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        } else {
            int lineForOffset = layout.getLineForOffset(i16);
            int lineTop = layout.getLineTop(lineForOffset);
            int lineBottom = layout.getLineBottom(lineForOffset);
            if (i17 != 0) {
                AbsSnsUploadSayFooter absSnsUploadSayFooter2 = luVar.f159880i;
                kotlin.jvm.internal.o.d(absSnsUploadSayFooter2);
                Boolean boolA = absSnsUploadSayFooter2.a();
                kotlin.jvm.internal.o.f(boolA, "isFooterBarLayOnPageBottom(...)");
                if (boolA.booleanValue()) {
                    AbsSnsUploadSayFooter absSnsUploadSayFooter3 = luVar.f159880i;
                    kotlin.jvm.internal.o.d(absSnsUploadSayFooter3);
                    i17 -= absSnsUploadSayFooter3.getKeyboardHeight();
                }
            }
            if (luVar.f159874c == 0) {
                d55.g gVar = luVar.f159878g;
                kotlin.jvm.internal.o.d(gVar);
                View view = gVar.view();
                kotlin.jvm.internal.o.f(view, "view(...)");
                luVar.f159874c = ah0.v.q(view).top;
            }
            WrapScollview wrapScollview = luVar.f159879h;
            kotlin.jvm.internal.o.d(wrapScollview);
            int scrollY = wrapScollview.getScrollY();
            int i18 = luVar.f159874c;
            int i19 = (lineTop + i18) - scrollY;
            luVar.f159876e = i19;
            if (i19 > i18) {
                luVar.f159876e = (lineBottom + i18) - scrollY;
            }
            muVar = new mu(luVar.f159876e, i18, luVar.f159875d, luVar.f159879h);
            SnsMethodCalculate.markStartTimeMs("setFooterBarTopRawY", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            muVar.f159955e = i17;
            SnsMethodCalculate.markEndTimeMs("setFooterBarTopRawY", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            SnsMethodCalculate.markEndTimeMs("buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$buildScrollCursorTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        return muVar;
    }

    public static final void b(lu luVar, mu muVar) {
        SnsMethodCalculate.markStartTimeMs("access$doUpdateCursorScrollTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        luVar.getClass();
        SnsMethodCalculate.markStartTimeMs("doUpdateCursorScrollTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        if (muVar != null) {
            SnsMethodCalculate.markStartTimeMs("isHadRun", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            boolean z16 = muVar.f159959i;
            SnsMethodCalculate.markEndTimeMs("isHadRun", "com.tencent.mm.plugin.sns.ui.SnsUploadUIManualScrollCursorTask");
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j(luVar.f159873b, "do UpdateCursorScrollTask", null);
                muVar.run();
            }
        }
        SnsMethodCalculate.markEndTimeMs("doUpdateCursorScrollTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        SnsMethodCalculate.markEndTimeMs("access$doUpdateCursorScrollTask", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
    }

    public static final /* synthetic */ String c(lu luVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        String str = luVar.f159873b;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
        return str;
    }
}
