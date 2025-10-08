package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class uy implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoAdPlayerUI f160734d;

    public uy(VideoAdPlayerUI videoAdPlayerUI) {
        this.f160734d = videoAdPlayerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/VideoAdPlayerUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = VideoAdPlayerUI.U;
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        VideoAdPlayerUI videoAdPlayerUI = this.f160734d;
        int i17 = videoAdPlayerUI.f157946y;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (i17 != 0) {
            mt3.n1 n1Var = mt3.n1.DetailInVideo;
            String str3 = videoAdPlayerUI.f157944w;
            String str4 = videoAdPlayerUI.f157943v;
            SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            int i18 = videoAdPlayerUI.f157945x;
            SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            int i19 = videoAdPlayerUI.f157946y;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str5 = videoAdPlayerUI.f157947z;
            SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str6 = videoAdPlayerUI.A;
            SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str7 = videoAdPlayerUI.B;
            SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            long j16 = videoAdPlayerUI.C;
            SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$4";
            int i26 = videoAdPlayerUI.D;
            SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            str = "onClick";
            int i27 = videoAdPlayerUI.E;
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            mt3.s1.b(n1Var, str3, str4, i18, i19, str5, str6, str7, j16, i26, i27);
        } else {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$4";
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        int i28 = videoAdPlayerUI.M;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (i28 != 0) {
            int iElapsedRealtime = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314649c;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            boolean z16 = videoAdPlayerUI.Q;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            if (z16 && VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314653g != 0) {
                long j17 = VideoAdPlayerUI.K6(videoAdPlayerUI).f306647i.f314653g;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                iElapsedRealtime += (int) ((SystemClock.elapsedRealtime() - j17) / 1000);
            }
            StringBuilder sb6 = new StringBuilder("1,1,");
            sb6.append(iElapsedRealtime);
            sb6.append(",");
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str8 = videoAdPlayerUI.N;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            sb6.append(str8);
            sb6.append(",");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str9 = videoAdPlayerUI.P;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            sb6.append(str9);
            sb6.append(",");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.i1());
            sb6.append(",");
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str10 = videoAdPlayerUI.L;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            sb6.append(str10);
            sb6.append(",");
            sb6.append(VideoAdPlayerUI.M6(videoAdPlayerUI));
            com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13228, sb6.toString(), (int) com.tencent.mm.sdk.platformtools.x8.i1());
            rg0.j1.i();
            rg0.j1.n().f345592b.g(uVar);
        }
        videoAdPlayerUI.finish();
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        String str11 = videoAdPlayerUI.f157928J;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        bundle.putString("key_snsad_statextstr", str11);
        SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        String strB = videoAdPlayerUI.f157942u;
        SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        boolean z18 = videoAdPlayerUI.f157938q;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (z18 && !TextUtils.isEmpty(videoAdPlayerUI.f157943v)) {
            strB = pw3.x0.b(strB, videoAdPlayerUI.f157943v);
        }
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", strB);
        intent.putExtra("useJs", true);
        SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        boolean z19 = videoAdPlayerUI.f157938q;
        SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        if (z19) {
            SnsMethodCalculate.markStartTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsInfo snsInfo = videoAdPlayerUI.T;
            SnsMethodCalculate.markEndTimeMs("access$2700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            pw3.x0.x0(new SnsAdClick(0, 6, snsInfo.field_snsId, 18, 0));
        }
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new ty(this, intent));
        String str12 = str;
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/VideoAdPlayerUI$4", "android/view/View$OnClickListener", str12, "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs(str12, str2);
    }
}
