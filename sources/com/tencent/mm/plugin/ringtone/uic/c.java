package com.tencent.mm.plugin.ringtone.uic;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.voipRingToneRecommendReportStruct;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class c implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f149040d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f149041e;

    public c(List list, f fVar) {
        this.f149040d = list;
        this.f149041e = fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        if (!((Boolean) obj2).booleanValue()) {
            String string = new JSONObject().put("add_bell_num", this.f149040d.size()).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            String strR = wk5.i0.r(string, ",", ";", false);
            voipRingToneRecommendReportStruct voipringtonerecommendreportstruct = new voipRingToneRecommendReportStruct();
            voipringtonerecommendreportstruct.f60275g = 15L;
            voipringtonerecommendreportstruct.f60290v = voipringtonerecommendreportstruct.b("extrainfo", strR, true);
            voipringtonerecommendreportstruct.k();
            f fVar = this.f149041e;
            View viewInflate = LayoutInflater.from(fVar.getActivity()).inflate(R.layout.dd8, (ViewGroup) null);
            viewInflate.findViewById(R.id.q1t).setOnClickListener(new b(fVar));
            com.tencent.mm.ui.widget.snackbar.f fVar2 = new com.tencent.mm.ui.widget.snackbar.f(fVar.getActivity());
            fVar2.f199059e = viewInflate;
            fVar2.f199058d = 2500;
            fVar2.a();
        }
        return oh5.f0.f319900a;
    }
}
