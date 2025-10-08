package bv3;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.accessibility.core.IMMAccessibilityPerformMark;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class q extends View.AccessibilityDelegate implements IMMAccessibilityPerformMark {

    /* renamed from: a, reason: collision with root package name */
    public AccessibilityManager f18330a;

    public final boolean a(Context context) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("isTouchExplorationEnabled", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        try {
            Result.Companion companion = Result.INSTANCE;
            SnsMethodCalculate.markStartTimeMs("ensureAccessibilityManager", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
            if (this.f18330a == null) {
                Object systemService = context.getSystemService("accessibility");
                this.f18330a = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            }
            SnsMethodCalculate.markEndTimeMs("ensureAccessibilityManager", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
            AccessibilityManager accessibilityManager = this.f18330a;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(accessibilityManager != null ? accessibilityManager.isTouchExplorationEnabled() : false));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Boolean bool = (Boolean) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        SnsMethodCalculate.markEndTimeMs("isTouchExplorationEnabled", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        return zBooleanValue;
    }

    public final boolean b(View view, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onPerformAccessibilityClickAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        Context context = view.getContext();
        boolean z16 = false;
        if (context == null) {
            m2.s("SnsAd.FeedbackProtection", "the host view's context is null!!", null);
            SnsMethodCalculate.markEndTimeMs("onPerformAccessibilityClickAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
            return false;
        }
        if (a(context)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 141);
            m2.j("SnsAd.FeedbackProtection", "the touch exploration is enabled, return false", null);
        } else {
            m2.j("SnsAd.FeedbackProtection", "the touch exploration isn't enabled, return true", null);
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("onPerformAccessibilityClickAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        return z16;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        SnsMethodCalculate.markStartTimeMs("onInitializeAccessibilityNodeInfo", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        Context context = host.getContext();
        if (context == null) {
            m2.s("SnsAd.FeedbackProtection", "the context is null, it's not valid!!!", null);
            SnsMethodCalculate.markEndTimeMs("onInitializeAccessibilityNodeInfo", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        } else {
            if (!a(context)) {
                info.setClickable(false);
                info.setBoundsInScreen(new Rect(-1, -1, -1, -1));
            }
            SnsMethodCalculate.markEndTimeMs("onInitializeAccessibilityNodeInfo", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public boolean performAccessibilityAction(View host, int i16, Bundle bundle) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("performAccessibilityAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        kotlin.jvm.internal.o.g(host, "host");
        m2.j("SnsAd.FeedbackProtection", "the performAccessibilityAction is called, action is " + i16, null);
        if (16 != i16) {
            boolean zPerformAccessibilityAction = super.performAccessibilityAction(host, i16, bundle);
            SnsMethodCalculate.markEndTimeMs("performAccessibilityAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
            return zPerformAccessibilityAction;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 140);
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(b(host, bundle)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Boolean bool = (Boolean) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
        boolean zPerformAccessibilityAction2 = bool != null ? bool.booleanValue() : false ? true : super.performAccessibilityAction(host, i16, bundle);
        SnsMethodCalculate.markEndTimeMs("performAccessibilityAction", "com.tencent.mm.plugin.sns.ad.utils.AdFeedbackAccessibilityProtection");
        return zPerformAccessibilityAction2;
    }
}
