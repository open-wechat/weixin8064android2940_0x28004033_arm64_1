package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class o extends kotlin.jvm.internal.m implements di5.p {
    public o(Object obj) {
        super(2, obj, v.class, "onClickAvatar", "onClickAvatar(ILcom/tencent/mm/plugin/ringtone/data/RingtoneConvertData;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        List data;
        int iIntValue = ((Number) obj).intValue();
        vl3.g p16 = (vl3.g) obj2;
        kotlin.jvm.internal.o.g(p16, "p1");
        v vVar = (v) this.receiver;
        vVar.getClass();
        int i16 = vVar.f149174p;
        if (iIntValue != i16 && i16 >= 0) {
            WxRecyclerAdapter wxRecyclerAdapter = vVar.f149170i;
            vl3.f fVar = (wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null) ? null : (vl3.f) ph5.n0.Y(data, vVar.f149174p);
            if (fVar != null) {
                ((vl3.g) fVar).f384326e = false;
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = vVar.f149170i;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemChanged(vVar.f149174p, Boolean.FALSE);
            }
        }
        boolean z16 = !p16.f384326e;
        p16.f384326e = z16;
        if (z16) {
            cm3.i iVarA = xl3.d.a(p16.getItemId());
            if (iVarA != null) {
                long itemId = p16.getItemId();
                AppCompatActivity activity = vVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((z1) d05.z.f207384a.a(activity).a(z1.class)).C3(iVarA, itemId, true, !iVarA.j(), true);
            }
            return oh5.f0.f319900a;
        }
        AppCompatActivity activity2 = vVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((z1) d05.z.f207384a.a(activity2).a(z1.class)).B3();
        WxRecyclerAdapter wxRecyclerAdapter3 = vVar.f149170i;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyItemChanged(iIntValue, Boolean.TRUE);
        }
        boolean z17 = p16.f384326e;
        if (!z17) {
            iIntValue = -1;
        }
        vVar.f149174p = iIntValue;
        if (!z17) {
            p16 = null;
        }
        vVar.f149175q = p16;
        return oh5.f0.f319900a;
    }
}
