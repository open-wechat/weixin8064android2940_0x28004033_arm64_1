package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class tu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStarFeedOperateEvent f160667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ uu f160668e;

    public tu(SnsStarFeedOperateEvent snsStarFeedOperateEvent, uu uuVar) {
        this.f160667d = snsStarFeedOperateEvent;
        this.f160668e = uuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1$callback$1");
        if (qy3.b.f340926a.a()) {
            SnsStarFeedOperateEvent snsStarFeedOperateEvent = this.f160667d;
            dl.vw vwVar = snsStarFeedOperateEvent.f52181g;
            StringBuilder sb6 = new StringBuilder("event >> ");
            sb6.append(vwVar.f214411a);
            sb6.append(' ');
            sb6.append(vwVar.f214412b);
            sb6.append(' ');
            sb6.append(vwVar.f214413c);
            sb6.append(' ');
            uu uuVar = this.f160668e;
            sb6.append(uuVar.a());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", sb6.toString(), null);
            if (!kotlin.jvm.internal.o.b(uuVar.a(), vwVar.f214413c)) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1$callback$1");
                return;
            }
            int i16 = snsStarFeedOperateEvent.f52181g.f214411a;
            cy3.e eVar = cy3.e.f206849a;
            int i17 = 1;
            fy3.y yVar = uuVar.f160727d;
            if (i16 == 1) {
                String snsId = vwVar.f214412b;
                kotlin.jvm.internal.o.f(snsId, "snsId");
                SnsMethodCalculate.markStartTimeMs("access$insetStarFeed", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                SnsMethodCalculate.markStartTimeMs("insetStarFeed", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                SnsInfo snsInfoG = eVar.g(com.tencent.mm.plugin.sns.storage.r2.n(snsId));
                if (snsInfoG != null) {
                    int size = uuVar.f160728e.size();
                    int i18 = 0;
                    while (true) {
                        if (i18 >= size) {
                            i18 = -1;
                            break;
                        }
                        Object obj = uuVar.f160728e.get(i18);
                        kotlin.jvm.internal.o.f(obj, "get(...)");
                        if (((SnsInfo) obj).getCreateTime() < snsInfoG.getCreateTime()) {
                            break;
                        } else {
                            i18++;
                        }
                    }
                    if (i18 != -1) {
                        if (uuVar.f160728e.size() == uuVar.f160730g) {
                            eo.l.b(uuVar.f160728e);
                        }
                        uuVar.f160728e.add(i18, snsInfoG);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "insert star feed position -1 to notify", null);
                        yVar.v(uuVar.f160728e);
                    } else if (uuVar.f160728e.size() < uuVar.f160730g) {
                        uuVar.f160728e.add(snsInfoG);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "insert star feed slotSnsList.size < slotItemNum to notify", null);
                        yVar.v(uuVar.f160728e);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("insetStarFeed", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                SnsMethodCalculate.markEndTimeMs("access$insetStarFeed", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
            } else if (i16 == 3) {
                String snsId2 = vwVar.f214412b;
                kotlin.jvm.internal.o.f(snsId2, "snsId");
                SnsMethodCalculate.markStartTimeMs("access$findPosition", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                SnsMethodCalculate.markStartTimeMs("findPosition", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                Iterator it = uuVar.f160728e.iterator();
                int i19 = -1;
                while (true) {
                    if (!it.hasNext()) {
                        SnsMethodCalculate.markEndTimeMs("findPosition", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                        i19 = -1;
                        break;
                    } else {
                        i19 += i17;
                        if (((SnsInfo) it.next()).getSnsId().equals(snsId2)) {
                            SnsMethodCalculate.markEndTimeMs("findPosition", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                            break;
                        }
                        i17 = 1;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("access$findPosition", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUserStarSlotHelper", "Delete >> " + i19, null);
                if (i19 != -1) {
                    String strA = uuVar.a();
                    SnsMethodCalculate.markStartTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    int i26 = uuVar.f160730g;
                    SnsMethodCalculate.markEndTimeMs("access$getSlotItemNum$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    ArrayList arrayListH = eVar.h(strA, i26);
                    SnsMethodCalculate.markStartTimeMs("access$setSlotSnsList$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    uuVar.f160728e = arrayListH;
                    SnsMethodCalculate.markEndTimeMs("access$setSlotSnsList$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    SnsMethodCalculate.markStartTimeMs("access$getSlotAdapter$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    SnsMethodCalculate.markEndTimeMs("access$getSlotAdapter$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    SnsMethodCalculate.markStartTimeMs("access$getSlotSnsList$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    ArrayList arrayList = uuVar.f160728e;
                    SnsMethodCalculate.markEndTimeMs("access$getSlotSnsList$p", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
                    yVar.v(arrayList);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$operateListener$1$callback$1");
    }
}
