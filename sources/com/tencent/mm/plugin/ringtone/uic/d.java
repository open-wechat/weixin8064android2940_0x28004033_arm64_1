package com.tencent.mm.plugin.ringtone.uic;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.voipRingToneRecommendReportStruct;
import f74.k8;
import f74.u7;
import gf5.l20;
import gf5.vc0;
import java.util.ArrayList;
import vj.h9;
import vj.i9;
import vj.z9;

/* loaded from: classes9.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f149044d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f149045e;

    /* renamed from: f */
    public final /* synthetic */ f f149046f;

    public d(com.tencent.mm.ui.widget.dialog.v1 v1Var, ArrayList arrayList, f fVar) {
        this.f149044d = v1Var;
        this.f149045e = arrayList;
        this.f149046f = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yq4.o0 o0Var;
        com.tencent.mm.protobuf.g gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC$addRingtoneToTingList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        voipRingToneRecommendReportStruct voipringtonerecommendreportstruct = new voipRingToneRecommendReportStruct();
        voipringtonerecommendreportstruct.f60275g = 16L;
        voipringtonerecommendreportstruct.f60290v = voipringtonerecommendreportstruct.b("extrainfo", "", true);
        voipringtonerecommendreportstruct.k();
        this.f149044d.o();
        ArrayList arrayList2 = new ArrayList();
        for (vl3.g gVar2 : this.f149045e) {
            String listenId = (!gVar2.f384329h || (o0Var = gVar2.f384325d.f438791n) == null || (gVar = o0Var.f438794d) == null) ? null : new l20().parseFrom(gVar.f181696a).getListenId();
            if (listenId != null) {
                arrayList2.add(listenId);
            }
        }
        h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
        f fVar = this.f149046f;
        ((u7) h9VarKa).j(fVar.getActivity(), z9.f383339d, arrayList2, new c(arrayList2, fVar), vc0.TingScene_BellHistory);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/uic/RingtoneAddTingUIC$addRingtoneToTingList$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
