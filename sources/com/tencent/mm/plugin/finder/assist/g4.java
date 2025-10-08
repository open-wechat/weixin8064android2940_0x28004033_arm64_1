package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.p80;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class g4 {

    /* renamed from: a, reason: collision with root package name */
    public static final g4 f96694a = new g4();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f96695b = oh5.h.a(f4.f96676d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f96696c = oh5.h.a(e4.f96645d);

    public static int c(g4 g4Var, float f16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            int i17 = RenderView.G;
            f16 = 14.0f;
        }
        g4Var.getClass();
        float fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (fQ > 1.4f) {
            fQ = 1.4f;
        }
        return wi0.h.a(com.tencent.mm.sdk.platformtools.a3.f181960a, f16 * fQ);
    }

    public final int a(pp2.p pVar, Integer num) throws Resources.NotFoundException {
        float fQ;
        int dimensionPixelSize;
        int i16;
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        String str2 = pVar.f329541d;
        TextView textView = new TextView(com.tencent.mm.sdk.platformtools.a3.f181960a);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        TextPaint textPaint = new TextPaint();
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        if (oc0.f120146a.D() ? ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u53f3\u4fa7\u7ea2\u70b9\u6700\u5927\u5b57\u4f53\u4e0d\u8d85\u8fc7\u6587\u5b57\u6700\u5927\u5b57\u4f53\u9650\u5236", iw1.c0.clicfg_finder_entrance_red_dot_max_font_scale_limit, Boolean.TRUE, false, p80.f120218d, 8, null)).booleanValue() : ((Boolean) ((o32.g) ((oh5.n) oc0.f120169t).getValue()).p()).booleanValue()) {
            fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (fQ > 1.4f) {
                fQ = 1.4f;
            }
            dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelSize(R.dimen.f36392r);
        } else {
            fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("screenResolution_isModifyDensity", true) && (oj.M(fQ, 1.1f) || oj.M(fQ, 0.8f))) {
                fQ = 1.0f;
            }
            dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelSize(R.dimen.f36392r);
        }
        textPaint.setTextSize(dimensionPixelSize * fQ);
        float fMeasureText = textPaint.measureText(str2);
        int dimension = (int) resources.getDimension(R.dimen.f36506cn);
        int dimension2 = (int) resources.getDimension(R.dimen.f36506cn);
        float fDa = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).da(resources.getDimension(R.dimen.f36506cn));
        if (((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ka()) {
            float fB = js4.b.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (fB > 0.0f) {
                fDa /= fB;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMeasureManager", "source_" + pVar + " measureSingleLineMaxWords fontSize=" + fB + '!', null);
            }
        }
        int iIntValue = num != null ? num.intValue() : (int) resources.getDimension(R.dimen.f36510cr);
        int dimension3 = (int) ((((((((i17 - dimension2) - ((int) resources.getDimension(R.dimen.f36530db))) - fMeasureText) - ((int) resources.getDimension(R.dimen.f36550dv))) - iIntValue) - fDa) - ((int) resources.getDimension(R.dimen.f36511cs))) - dimension);
        float dimension4 = (i17 - fMeasureText) - resources.getDimension(R.dimen.f36482c2);
        StringBuilder sb6 = new StringBuilder("\u6211");
        for (int i18 = 0; i18 < 60; i18++) {
            sb6.append("\u6211");
        }
        SpannableString spannableString = new SpannableString(sb6);
        spannableString.setSpan(new RenderView.AlignAbsoluteSizeSpan(c(this, 0.0f, 1, null), 0.5f, 0), 0, spannableString.length(), 33);
        textView.setMaxWidth(dimension3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setText(spannableString);
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int ellipsisStart = textView.getLayout().getEllipsisStart(0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMeasureManager", "source_" + pVar + " measureSingleLineMaxWords maxWords:" + ellipsisStart + " titleWidth:" + fMeasureText + " availableWidth:" + dimension3 + " oldAvailableWidth:" + dimension4 + ";countRedDotWidth=" + iIntValue + "(customCountRedDotWidth=" + num + ");occupiedWidth=" + fDa + ";textSize=" + textView.getTextSize() + '(' + textPaint.getTextSize() + ')', null);
        return ellipsisStart;
    }

    public final int b(pp2.p source, Integer num) {
        char c16;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        oh5.g gVar = f96695b;
        Integer num2 = (Integer) ((ConcurrentHashMap) ((oh5.n) gVar).getValue()).get(source);
        if (num2 == null) {
            num2 = 0;
        }
        f0Var.f292775d = num2.intValue();
        try {
            try {
                f0Var.f292775d = a(source, num);
                ((ConcurrentHashMap) ((oh5.n) gVar).getValue()).put(source, Integer.valueOf(f0Var.f292775d));
                if (f0Var.f292775d <= 0 && !Thread.currentThread().isInterrupted()) {
                    ah0.z.a(np2.b.f313277b, source + "-getRedDotSingleLineMaxWords-zero", false, null, null, false, false, null, 124, null);
                }
                return f0Var.f292775d;
            } catch (RuntimeException e16) {
                if (com.tencent.mm.sdk.platformtools.x3.e()) {
                    ah0.z.a(np2.b.f313277b, source + "-getRedDotSingleLineMaxWords-RE", false, null, null, false, false, null, 124, null);
                    com.tencent.mm.sdk.platformtools.m2.e("getRedDotSingleLineMaxWordsInMainThread", "get maxWords=" + f0Var.f292775d + '(' + Thread.currentThread() + ")," + e16.getMessage(), null);
                } else {
                    StringBuilder sb6 = new StringBuilder(source + " start(" + Thread.currentThread() + "),");
                    if (Thread.currentThread().isInterrupted()) {
                        sb6.append("thread is interrupted,");
                        c16 = ',';
                    } else {
                        try {
                            kotlinx.coroutines.l.f(null, new b4(sb6, f0Var, source, num, null), 1, null);
                            c16 = ',';
                        } catch (InterruptedException e17) {
                            StringBuilder sb7 = new StringBuilder("InterruptedException:");
                            sb7.append(e17.getMessage());
                            c16 = ',';
                            sb7.append(',');
                            sb6.append(sb7.toString());
                            ah0.z.a(np2.b.f313277b, source + "-getRedDotSingleLineMaxWords-IE", false, null, null, false, false, null, 124, null);
                        }
                    }
                    sb6.append("maxWords=" + f0Var.f292775d + c16);
                    sb6.append("end(" + Thread.currentThread() + ')');
                    com.tencent.mm.sdk.platformtools.m2.s("getRedDotSingleLineMaxWordsInMainThread", sb6.toString(), null);
                }
                if (f0Var.f292775d <= 0 && !Thread.currentThread().isInterrupted()) {
                    ah0.z.a(np2.b.f313277b, source + "-getRedDotSingleLineMaxWords-zero", false, null, null, false, false, null, 124, null);
                }
                return f0Var.f292775d;
            }
        } catch (Throwable unused) {
            if (f0Var.f292775d <= 0 && !Thread.currentThread().isInterrupted()) {
                ah0.z.a(np2.b.f313277b, source + "-getRedDotSingleLineMaxWords-zero", false, null, null, false, false, null, 124, null);
            }
            return f0Var.f292775d;
        }
    }

    public final int d(Context context, int i16, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (i16 <= 0) {
            return 0;
        }
        if (f16 <= 0.0f) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMeasureManager", "getTvMaxWords but textviewSize is " + f16 + '!', null);
            return 0;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        try {
            try {
                int iE = e(context, i16, f16);
                f0Var.f292775d = iE;
                return iE;
            } catch (RuntimeException e16) {
                if (com.tencent.mm.sdk.platformtools.x3.e() || Thread.currentThread().isInterrupted()) {
                    j42.c.a(e16, "getTvMaxWords_main");
                } else {
                    try {
                        kotlinx.coroutines.l.f(null, new d4(f0Var, context, i16, f16, null), 1, null);
                    } catch (InterruptedException e17) {
                        j42.c.a(e17, "getTvMaxWords_blocking");
                    }
                }
                return f0Var.f292775d;
            }
        } catch (Throwable unused) {
            return f0Var.f292775d;
        }
    }

    public final int e(Context context, int i16, float f16) {
        boolean z16;
        String str = "mw" + i16 + "_tvs" + f16;
        oh5.g gVar = f96696c;
        Integer num = (Integer) ((HashMap) ((oh5.n) gVar).getValue()).get(str);
        boolean z17 = false;
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue > 0) {
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderMeasureManager", "measureTvMaxWords cacheMaxWords=" + iIntValue + '!', null);
            }
            return iIntValue;
        }
        StringBuilder sb6 = new StringBuilder("\u6211");
        for (int i17 = 0; i17 < 40; i17++) {
            sb6.append("\u6211");
        }
        TextView textView = new TextView(context);
        textView.setMaxWidth(i16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        textView.setText(sb6);
        textView.setTextSize(1, f16);
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int ellipsisStart = textView.getLayout().getEllipsisStart(0);
        ((HashMap) ((oh5.n) gVar).getValue()).put(str, Integer.valueOf(ellipsisStart));
        com.tencent.mm.sdk.platformtools.m2.j("FinderMeasureManager", "measureTvMaxWords maxWords:" + ellipsisStart + " maxWidth:" + i16 + ",key=" + str, null);
        return ellipsisStart;
    }
}
