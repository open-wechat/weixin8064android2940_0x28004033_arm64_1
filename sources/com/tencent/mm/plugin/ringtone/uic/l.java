package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final /* synthetic */ class l extends kotlin.jvm.internal.m implements di5.p {
    public l(Object obj) {
        super(2, obj, v.class, "onClickUse", "onClickUse(ILcom/tencent/mm/plugin/ringtone/data/RingtoneConvertData;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        yq4.f fVar;
        cm3.i iVarA;
        int iIntValue = ((Number) obj).intValue();
        vl3.g p16 = (vl3.g) obj2;
        kotlin.jvm.internal.o.g(p16, "p1");
        v vVar = (v) this.receiver;
        vVar.getClass();
        yq4.g gVar = p16.f384325d.f438786f;
        if (gVar != null && (fVar = gVar.f438729d) != null && (iVarA = xl3.d.a(fVar.f438718d)) != null) {
            AppCompatActivity activity = vVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            int i16 = ((b3) zVar.a(activity).a(b3.class)).f149037f;
            WxRecyclerAdapter wxRecyclerAdapter = vVar.f149170i;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemChanged(iIntValue, Boolean.FALSE);
            }
            AppCompatActivity activity2 = vVar.getActivity();
            androidx.lifecycle.o lifecycle = vVar.getActivity().getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
            int i17 = vVar.f149166e;
            String str = (i17 == 6 || i17 == 9 || i17 == 10) ? "" : vVar.f149167f;
            AppCompatActivity activity3 = vVar.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            jm3.q.b(activity2, lifecycle, str, iVarA, 7L, i17, i16, ((g2) zVar.a(activity3).a(g2.class)).D3(), vVar.f149168g > 1, false, null, new t(vVar, iIntValue), wb.CTRL_INDEX, null);
            AppCompatActivity activity4 = vVar.getActivity();
            kotlin.jvm.internal.o.g(activity4, "activity");
            Object objA = zVar.a(activity4).a(b3.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            q80.z0.M0((q80.z0) objA, 9L, vVar.f149174p, vVar.f149175q, 0L, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
