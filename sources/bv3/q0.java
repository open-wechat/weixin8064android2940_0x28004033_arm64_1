package bv3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.oj;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f18331a;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet, "synchronizedSet(...)");
        f18331a = setSynchronizedSet;
    }

    public static final void a(Context context, ADInfo aDInfo, TextView textView, int i16, int i17) {
        int iB;
        String str;
        SnsMethodCalculate.markStartTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
            return;
        }
        if (aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
            return;
        }
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
            return;
        }
        com.tencent.mm.plugin.sns.storage.g0 g0Var = aDInfo.adChainExtInfo;
        if (g0Var == null) {
            SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
            return;
        }
        String str2 = aDInfo.adActionExtTailLink;
        int iB2 = 0;
        boolean z16 = str2 == null || str2.length() == 0;
        if (z16) {
            textView.setOnClickListener(null);
        }
        int i18 = z16 ? R.color.FG_2 : R.color.f36338a62;
        textView.setTextColor(context.getColor(i18));
        SnsMethodCalculate.markStartTimeMs("getAdChainTextColor", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        String str3 = g0Var.f156263c;
        SnsMethodCalculate.markEndTimeMs("getAdChainTextColor", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        if (str3.length() > 0) {
            SnsMethodCalculate.markStartTimeMs("getAdChainTextColorDark", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            String str4 = g0Var.f156264d;
            SnsMethodCalculate.markEndTimeMs("getAdChainTextColorDark", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            if (str4.length() > 0) {
                if (oj.C()) {
                    SnsMethodCalculate.markStartTimeMs("getAdChainTextColorDark", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                    str = g0Var.f156264d;
                    SnsMethodCalculate.markEndTimeMs("getAdChainTextColorDark", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                } else {
                    SnsMethodCalculate.markStartTimeMs("getAdChainTextColor", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                    str = g0Var.f156263c;
                    SnsMethodCalculate.markEndTimeMs("getAdChainTextColor", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
                }
                textView.setTextColor(pw3.m0.e(str, context.getColor(i18)));
            }
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getAdChainTopMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        int i19 = g0Var.f156261a;
        SnsMethodCalculate.markEndTimeMs("getAdChainTopMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        if (i19 > 0) {
            SnsMethodCalculate.markStartTimeMs("getAdChainTopMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            int i26 = g0Var.f156261a;
            SnsMethodCalculate.markEndTimeMs("getAdChainTopMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            iB = is4.a.b(context, i26);
        } else {
            iB = is4.a.b(context, i16);
        }
        marginLayoutParams.topMargin = iB;
        SnsMethodCalculate.markStartTimeMs("getAdChainBottomMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        int i27 = g0Var.f156262b;
        SnsMethodCalculate.markEndTimeMs("getAdChainBottomMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
        if (i27 > 0) {
            SnsMethodCalculate.markStartTimeMs("getAdChainBottomMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            int i28 = g0Var.f156262b;
            SnsMethodCalculate.markEndTimeMs("getAdChainBottomMargin", "com.tencent.mm.plugin.sns.storage.AdChainExtInfo");
            iB2 = is4.a.b(context, i28 - i17);
        }
        marginLayoutParams.bottomMargin = iB2;
        textView.setLayoutParams(marginLayoutParams);
        SnsMethodCalculate.markEndTimeMs("setAdChainUI", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChainHelper");
    }
}
