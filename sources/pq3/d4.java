package pq3;

import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.vw;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStarFeedOperateEvent f329917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsStarListDataUIC f329918e;

    public d4(SnsStarFeedOperateEvent snsStarFeedOperateEvent, SnsStarListDataUIC snsStarListDataUIC) {
        this.f329917d = snsStarFeedOperateEvent;
        this.f329918e = snsStarListDataUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsInfo snsInfoG;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1$callback$1");
        SnsStarFeedOperateEvent snsStarFeedOperateEvent = this.f329917d;
        vw vwVar = snsStarFeedOperateEvent.f52181g;
        StringBuilder sb6 = new StringBuilder("event >> ");
        sb6.append(vwVar.f214411a);
        sb6.append(' ');
        sb6.append(vwVar.f214412b);
        sb6.append(' ');
        sb6.append(vwVar.f214413c);
        sb6.append(' ');
        SnsStarListDataUIC snsStarListDataUIC = this.f329918e;
        sb6.append(SnsStarListDataUIC.E3(snsStarListDataUIC));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListDataUIC", sb6.toString(), null);
        if (!kotlin.jvm.internal.o.b(SnsStarListDataUIC.E3(snsStarListDataUIC), vwVar.f214413c)) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1$callback$1");
            return;
        }
        int i16 = snsStarFeedOperateEvent.f52181g.f214411a;
        cy3.e eVar = cy3.e.f206849a;
        if (i16 == 1) {
            String snsId = vwVar.f214412b;
            kotlin.jvm.internal.o.f(snsId, "snsId");
            SnsMethodCalculate.markStartTimeMs("access$insetStarFeed", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
            snsStarListDataUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("insetStarFeed", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
            SnsInfo snsInfoG2 = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
            if (snsInfoG2 != null) {
                ArrayList arrayList = snsStarListDataUIC.f152776e;
                int size = arrayList.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size) {
                        i17 = -1;
                        break;
                    }
                    Object obj = arrayList.get(i17);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    if (((SnsInfo) obj).getCreateTime() < snsInfoG2.getCreateTime()) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i17 != -1) {
                    arrayList.add(i17, snsInfoG2);
                    d05.e.launch$default(snsStarListDataUIC, null, null, new z3(snsStarListDataUIC, null), 3, null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("insetStarFeed", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
            SnsMethodCalculate.markEndTimeMs("access$insetStarFeed", "com.tencent.mm.plugin.sns.SnsStarListDataUIC");
        } else if (i16 == 2) {
            String snsId2 = vwVar.f214412b;
            kotlin.jvm.internal.o.f(snsId2, "snsId");
            int iB3 = SnsStarListDataUIC.B3(snsStarListDataUIC, snsId2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListDataUIC", "update >> " + iB3, null);
            if (iB3 != -1 && (snsInfoG = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(vwVar.f214412b))) != null) {
                SnsStarListDataUIC.D3(snsStarListDataUIC).remove(iB3);
                SnsStarListDataUIC.D3(snsStarListDataUIC).add(iB3, snsInfoG);
                d05.e.launch$default(snsStarListDataUIC, null, null, new c4(snsStarListDataUIC, null), 3, null);
            }
        } else if (i16 == 3) {
            String snsId3 = vwVar.f214412b;
            kotlin.jvm.internal.o.f(snsId3, "snsId");
            int iB32 = SnsStarListDataUIC.B3(snsStarListDataUIC, snsId3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListDataUIC", "Delete >> " + iB32, null);
            if (iB32 != -1) {
                SnsStarListDataUIC.D3(snsStarListDataUIC).remove(iB32);
                SnsStarListDataUIC snsStarListDataUIC2 = this.f329918e;
                d05.e.launch$default(snsStarListDataUIC2, null, null, new b4(snsStarListDataUIC2, null), 3, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsStarListDataUIC$operateListener$1$callback$1");
    }
}
