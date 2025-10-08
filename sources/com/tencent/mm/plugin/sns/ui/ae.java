package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ae implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAdStreamVideoPlayUI f158010d;

    public ae(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
        this.f158010d = snsAdStreamVideoPlayUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$7");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdStreamVideoPlayUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsAdStreamVideoPlayUI.L;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI = this.f158010d;
        int i17 = snsAdStreamVideoPlayUI.f157049x;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (i17 != 0) {
            mt3.n1 n1Var = mt3.n1.DetailInVideo;
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str3 = snsAdStreamVideoPlayUI.f157047v;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str4 = snsAdStreamVideoPlayUI.f157046u;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            int i18 = snsAdStreamVideoPlayUI.f157048w;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            int i19 = snsAdStreamVideoPlayUI.f157049x;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str5 = snsAdStreamVideoPlayUI.f157050y;
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str6 = snsAdStreamVideoPlayUI.f157051z;
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str7 = snsAdStreamVideoPlayUI.A;
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            long j16 = snsAdStreamVideoPlayUI.B;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$7";
            int i26 = snsAdStreamVideoPlayUI.C;
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            str = "onClick";
            int i27 = snsAdStreamVideoPlayUI.D;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            mt3.s1.b(n1Var, str3, str4, i18, i19, str5, str6, str7, j16, i26, i27);
        } else {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$7";
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        String str8 = snsAdStreamVideoPlayUI.F;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        bundle.putString("key_snsad_statextstr", str8);
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        String strB = snsAdStreamVideoPlayUI.I;
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        boolean z16 = snsAdStreamVideoPlayUI.E;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            String str9 = snsAdStreamVideoPlayUI.f157046u;
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            if (!TextUtils.isEmpty(str9)) {
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                String str10 = snsAdStreamVideoPlayUI.f157046u;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                strB = pw3.x0.b(strB, str10);
            }
        }
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", strB);
        intent.putExtra("useJs", true);
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        boolean z17 = snsAdStreamVideoPlayUI.E;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
        if (z17) {
            SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsInfo snsInfo = snsAdStreamVideoPlayUI.f157032J;
            SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            pw3.x0.x0(new SnsAdClick(0, 6, snsInfo.field_snsId, 18, 0));
        }
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.z(intent, snsAdStreamVideoPlayUI);
        snsAdStreamVideoPlayUI.finish();
        String str11 = str;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdStreamVideoPlayUI$7", "android/view/View$OnClickListener", str11, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str11, str2);
    }
}
