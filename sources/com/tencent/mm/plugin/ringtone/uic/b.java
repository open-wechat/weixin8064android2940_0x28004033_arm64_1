package com.tencent.mm.plugin.ringtone.uic;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.voipRingToneRecommendReportStruct;
import f74.k8;
import gf5.vc0;
import java.util.ArrayList;
import vj.h9;
import vj.i9;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f149026d;

    public b(f fVar) {
        this.f149026d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC$addRingtoneToTingList$2$1$invoke$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        voipRingToneRecommendReportStruct voipringtonerecommendreportstruct = new voipRingToneRecommendReportStruct();
        voipringtonerecommendreportstruct.f60275g = 14L;
        voipringtonerecommendreportstruct.f60290v = voipringtonerecommendreportstruct.b("extrainfo", "", true);
        voipringtonerecommendreportstruct.k();
        h9.b(((k8) ((i9) bv4.n0.c(i9.class))).Ka(), this.f149026d.getActivity(), vc0.TingScene_BellHistory, null, 0, null, null, 60, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC$addRingtoneToTingList$2$1$invoke$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
