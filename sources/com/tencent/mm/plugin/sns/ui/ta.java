package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes4.dex */
public class ta implements mx3.r1 {

    /* renamed from: a */
    public final /* synthetic */ long f160641a;

    /* renamed from: b */
    public final /* synthetic */ View f160642b;

    /* renamed from: c */
    public final /* synthetic */ Intent f160643c;

    /* renamed from: d */
    public final /* synthetic */ SnsAdNativeLandingPagesPreviewUI f160644d;

    public ta(SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI, long j16, View view, Intent intent) {
        this.f160644d = snsAdNativeLandingPagesPreviewUI;
        this.f160641a = j16;
        this.f160642b = view;
        this.f160643c = intent;
    }

    @Override // mx3.r1
    public int a(boolean z16, String str, Map map) {
        Intent intent = this.f160643c;
        SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI = this.f160644d;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$1");
        StringBuilder sb6 = new StringBuilder("getAdCanvasInfo, isSucc=");
        sb6.append(z16);
        sb6.append(", pageId=");
        sb6.append(this.f160641a);
        sb6.append(", xml.len=");
        sb6.append(str == null ? 0 : str.length());
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", sb6.toString(), null);
        try {
            View view = this.f160642b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI$1", "callback", "(ZLjava/lang/String;Ljava/util/Map;)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI$1", "callback", "(ZLjava/lang/String;Ljava/util/Map;)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (TextUtils.isEmpty(str)) {
                int i16 = SnsAdNativeLandingPagesPreviewUI.f156939i;
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                boolean z17 = snsAdNativeLandingPagesPreviewUI.f156941f;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                if (z17) {
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                    boolean z18 = snsAdNativeLandingPagesPreviewUI.f156942g;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                    if (!z18) {
                        rs3.i.d(false);
                    }
                }
            } else {
                intent.putExtra("sns_landing_pages_xml", str);
                int i17 = SnsAdNativeLandingPagesPreviewUI.f156939i;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                boolean zQ6 = snsAdNativeLandingPagesPreviewUI.Q6(intent, str);
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                if (!zQ6) {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "protectOverSizeXml failed_2", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 21);
                    snsAdNativeLandingPagesPreviewUI.finish();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$1");
                    return 0;
                }
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                snsAdNativeLandingPagesPreviewUI.N6(intent, str);
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "getAdCanvasInfo, exp=" + th6.toString(), null);
        }
        snsAdNativeLandingPagesPreviewUI.finish();
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$1");
        return 0;
    }
}
