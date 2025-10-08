package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class ua implements mx3.q1 {

    /* renamed from: a */
    public final /* synthetic */ View f160690a;

    /* renamed from: b */
    public final /* synthetic */ Intent f160691b;

    /* renamed from: c */
    public final /* synthetic */ SnsAdNativeLandingPagesPreviewUI f160692c;

    public ua(SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI, View view, Intent intent) {
        this.f160692c = snsAdNativeLandingPagesPreviewUI;
        this.f160690a = view;
        this.f160691b = intent;
    }

    public int a(boolean z16, String str) {
        Intent intent = this.f160691b;
        SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI = this.f160692c;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$2");
        StringBuilder sb6 = new StringBuilder("getUxCanvasInfo, isSucc=");
        sb6.append(z16);
        sb6.append(", canvasId=, canvasId, xml.len=");
        sb6.append(str == null ? 0 : str.length());
        com.tencent.mm.sdk.platformtools.m2.j("SnsAdNativeLandingPagesPreviewUI", sb6.toString(), null);
        try {
            View view = this.f160690a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI$2", "callback", "(ZLjava/lang/String;)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdNativeLandingPagesPreviewUI$2", "callback", "(ZLjava/lang/String;)I", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
                    com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "protectOverSizeXml failed_3", null);
                    snsAdNativeLandingPagesPreviewUI.finish();
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$2");
                    return 0;
                }
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
                snsAdNativeLandingPagesPreviewUI.N6(intent, str);
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "getUxCanvasInfo, exp=" + th6.toString(), null);
        }
        snsAdNativeLandingPagesPreviewUI.finish();
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$2");
        return 0;
    }
}
