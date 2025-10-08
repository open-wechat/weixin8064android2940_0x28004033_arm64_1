package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ma {
    public ma(kotlin.jvm.internal.i iVar) {
    }

    public static int a(ma maVar, Context context, float f16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            maVar.getClass();
            f16 = FinderHomeTabRedDotTipsBubbleView.f123362o;
        }
        maVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        if (f16 <= 0.0f) {
            return 0;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        try {
            try {
                int iB = maVar.b(context, f16);
                f0Var.f292775d = iB;
                return iB;
            } catch (RuntimeException e16) {
                if (com.tencent.mm.sdk.platformtools.x3.e() || Thread.currentThread().isInterrupted()) {
                    j42.c.a(e16, "getBubbleSingleLineMaxWords_main");
                } else {
                    try {
                        kotlinx.coroutines.l.f(null, new la(f0Var, context, f16, null), 1, null);
                    } catch (InterruptedException e17) {
                        j42.c.a(e17, "getBubbleSingleLineMaxWords_blocking");
                    }
                }
                return f0Var.f292775d;
            }
        } catch (Throwable unused) {
        }
    }

    public final int b(Context context, float f16) {
        int i16;
        boolean z16;
        Integer num = (Integer) ((HashMap) ((oh5.n) FinderHomeTabRedDotTipsBubbleView.f123361n).getValue()).get(Float.valueOf(f16));
        boolean z17 = false;
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue > 0) {
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", "measureBubbleSingleLineMaxWords cacheMaxWords=" + iIntValue + '!', null);
            }
            return iIntValue;
        }
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z18 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z18 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.aj5, (ViewGroup) null, false);
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.d52) : null;
        float paddingLeft = ((i17 * f16) - (viewFindViewById != null ? viewFindViewById.getPaddingLeft() : 0)) - (viewFindViewById != null ? viewFindViewById.getPaddingRight() : 0);
        StringBuilder sb6 = new StringBuilder("\u6211");
        for (int i18 = 0; i18 < 40; i18++) {
            sb6.append("\u6211");
        }
        TextView textView = new TextView(context);
        textView.setMaxWidth(fi5.d.b(paddingLeft));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        SpannableString spannableString = new SpannableString(sb6);
        spannableString.setSpan(new RenderView.AlignAbsoluteSizeSpan(com.tencent.mm.plugin.finder.assist.g4.c(com.tencent.mm.plugin.finder.assist.g4.f96694a, 0.0f, 1, null), 0.5f, 0), 0, spannableString.length(), 33);
        textView.setText(spannableString);
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int ellipsisStart = textView.getLayout().getEllipsisStart(0);
        ((HashMap) ((oh5.n) FinderHomeTabRedDotTipsBubbleView.f123361n).getValue()).put(Float.valueOf(f16), Integer.valueOf(ellipsisStart));
        StringBuilder sb7 = new StringBuilder("measureBubbleSingleLineMaxWords maxWords:");
        sb7.append(ellipsisStart);
        sb7.append(" maxWidth:");
        sb7.append(paddingLeft);
        sb7.append(",dslContainer.padding:");
        sb7.append(viewFindViewById != null ? Integer.valueOf(viewFindViewById.getPaddingLeft()) : null);
        sb7.append('-');
        sb7.append(viewFindViewById != null ? Integer.valueOf(viewFindViewById.getPaddingRight()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeTabRedDotTipsBubbleView", sb7.toString(), null);
        return ellipsisStart;
    }
}
