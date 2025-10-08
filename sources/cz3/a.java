package cz3;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vd;
import eo.h;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import yz3.r;
import yz3.s;

/* loaded from: classes4.dex */
public final class a extends UIComponent {

    /* renamed from: d */
    public static boolean f207036d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        f207036d = B3(activity);
    }

    public final boolean B3(Activity activity) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("enableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        if (oj.s0()) {
            z16 = h.c(30) && vd.a(a3.f181960a);
            if (activity != null) {
                z16 = ((!oj.N(activity.getTaskId()) && (!oj.O(activity.getContentResolver()) || activity.isInMultiWindowMode())) || vd.b(activity.getTaskId())) ? z16 : true;
            }
        } else {
            z16 = false;
        }
        r rVar = s.f440704d;
        SnsMethodCalculate.markStartTimeMs("getRightPanel_Max_Ava_Width", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("calculateRightPanelMaxAvaWidth", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        int i16 = nk.b(a3.f181960a).x;
        SnsMethodCalculate.markStartTimeMs("getAvatar_Size_Px", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getAvatar_Size_Px$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        g gVar = s.f440709i;
        SnsMethodCalculate.markEndTimeMs("access$getAvatar_Size_Px$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        int iIntValue = ((Number) ((n) gVar).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getAvatar_Size_Px", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("getAvatar_Margin_HORIZATION", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getAvatar_Margin_HORIZATION$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        g gVar2 = s.f440713p;
        SnsMethodCalculate.markEndTimeMs("access$getAvatar_Margin_HORIZATION$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        int iIntValue2 = ((Number) ((n) gVar2).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getAvatar_Margin_HORIZATION", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        int i17 = iIntValue + iIntValue2;
        SnsMethodCalculate.markStartTimeMs("getRightPanelLayout_Margin_Left", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getRightPanelLayout_Margin_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        g gVar3 = s.f440714q;
        SnsMethodCalculate.markEndTimeMs("access$getRightPanelLayout_Margin_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        int iIntValue3 = ((Number) ((n) gVar3).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getRightPanelLayout_Margin_Left", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        int i18 = i17 + iIntValue3;
        SnsMethodCalculate.markStartTimeMs("getContent_Layout_Padding_Horizontal_Left", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getContent_Layout_Padding_Horizontal_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        g gVar4 = s.f440711n;
        SnsMethodCalculate.markEndTimeMs("access$getContent_Layout_Padding_Horizontal_Left$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        int iIntValue4 = ((Number) ((n) gVar4).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getContent_Layout_Padding_Horizontal_Left", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("getContent_Layout_Padding_Horizontal_Right", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getContent_Layout_Padding_Horizontal_Right$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        g gVar5 = s.f440712o;
        SnsMethodCalculate.markEndTimeMs("access$getContent_Layout_Padding_Horizontal_Right$delegate$cp", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild");
        int iIntValue5 = ((Number) ((n) gVar5).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getContent_Layout_Padding_Horizontal_Right", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        int i19 = i16 - ((i18 + iIntValue4) + iIntValue5);
        SnsMethodCalculate.markEndTimeMs("calculateRightPanelMaxAvaWidth", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        SnsMethodCalculate.markEndTimeMs("getRightPanel_Max_Ava_Width", "com.tencent.mm.plugin.sns.ui.item.improve.TimelineItemBuild$Companion");
        boolean z17 = (!z16 || i19 > rVar.a()) ? z16 : false;
        f207036d = z17;
        m2.j("MicroMsg.TimelineFeedImproveConfigUIC", "enableLargeUI: " + z17 + ", firstCheck=" + z16 + ", RightPanelMaxAvaWidth=" + i19 + ", LargeRightPanelLayoutWidth=" + rVar.a(), null);
        SnsMethodCalculate.markEndTimeMs("enableLargeUI", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        return z17;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        m2.j("MicroMsg.TimelineFeedImproveConfigUIC", "onConfigurationChanged:", null);
        f207036d = B3(getActivity());
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.old.TimelineFeedImproveConfigUIC");
    }
}
