package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vd;

/* loaded from: classes4.dex */
public final class m extends j {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f159050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        f159050d = B3(activity);
    }

    public final boolean B3(Activity activity) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("enableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        if (oj.s0()) {
            z16 = eo.h.c(30) && vd.a(a3.f181960a);
            if (activity != null) {
                z16 = ((!oj.N(activity.getTaskId()) && (!oj.O(activity.getContentResolver()) || activity.isInMultiWindowMode())) || vd.b(activity.getTaskId())) ? z16 : true;
            }
        } else {
            z16 = false;
        }
        jz3.n1 n1Var = jz3.w1.F;
        SnsMethodCalculate.markStartTimeMs("getRightPanel_Max_Ava_Width", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("calculateRightPanelMaxAvaWidth", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        int i16 = nk.b(a3.f181960a).x;
        int iA = n1Var.a();
        SnsMethodCalculate.markStartTimeMs("getAvatar_Margin_Left", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getAvatar_Margin_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        oh5.g gVar = jz3.w1.S;
        SnsMethodCalculate.markEndTimeMs("access$getAvatar_Margin_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild");
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getAvatar_Margin_Left", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        int iF = i16 - (((iA + iIntValue) + n1Var.f()) + (n1Var.c() * 2));
        SnsMethodCalculate.markEndTimeMs("calculateRightPanelMaxAvaWidth", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        SnsMethodCalculate.markEndTimeMs("getRightPanel_Max_Ava_Width", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemBuild$Companion");
        boolean z17 = (!z16 || iF > n1Var.d()) ? z16 : false;
        f159050d = z17;
        m2.j("MicroMsg.Improve.ConfigUIC", "enableLargeUI: " + z17 + ", firstCheck=" + z16 + ", RightPanelMaxAvaWidth=" + iF + ", LargeRightPanelLayoutWidth=" + n1Var.d(), null);
        SnsMethodCalculate.markEndTimeMs("enableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        return z17;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j("MicroMsg.Improve.ConfigUIC", "onConfigurationChanged:", null);
        f159050d = B3(getActivity());
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
        xw3.n.f428006a.d();
        zw3.a.e();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveConfigUIC");
    }
}
