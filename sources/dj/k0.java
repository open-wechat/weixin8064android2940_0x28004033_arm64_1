package dj;

import android.content.Context;
import com.tencent.mm.advertise.util.MagicAdPushMsg;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

@cv4.b(dependencies = {j4.class})
/* loaded from: classes.dex */
public final class k0 extends bv4.w implements m {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f211844d = oh5.h.a(h0.f211840d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f211845e = oh5.h.a(i0.f211841d);

    public ej.k aa(String bizName, String adSlot) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(adSlot, "adSlot");
        if (kotlin.jvm.internal.o.b(bizName, "MagicAdMiniProgram") && kotlin.jvm.internal.o.b(adSlot, "rewardAD")) {
            return (ej.k) ((oh5.n) this.f211845e).getValue();
        }
        return new ej.k(false, 0);
    }

    public boolean da(String bizName, String slotId) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(slotId, "slotId");
        oj.n nVar = oj.n.f320210a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27060, bizName, 2, slotId, 0);
        oj.b bVarB = nVar.b();
        if (bVarB == null) {
            return false;
        }
        int iDelete = bVarB.delete("AdvertisePushDBInfo", "message_slotid=?", new String[]{slotId});
        if (iDelete >= 0) {
            return true;
        }
        m2.e("MicroMsg.AdvertisePushDBInfoStorage", "clearSpecificSlotMsg error,delete ret:" + iDelete, null);
        return false;
    }

    public List fa(String bizName, String slotId) {
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(slotId, "slotId");
        List<oj.a> listA = oj.n.f320210a.a(bizName, slotId);
        ArrayList arrayList = new ArrayList();
        for (oj.a info : listA) {
            kotlin.jvm.internal.o.g(info, "info");
            int iG0 = info.G0();
            long jY0 = info.y0();
            long jE0 = info.E0();
            long jD0 = info.D0();
            String strF0 = info.F0();
            kotlin.jvm.internal.o.f(strF0, "getMessage_traceid(...)");
            arrayList.add(new MagicAdPushMsg(iG0, jY0, jE0, jD0, strF0));
        }
        return arrayList;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        ((t6) ((j4) bv4.n0.c(j4.class))).Ia("MagicAdPublicService", j0.f211843a);
    }
}
