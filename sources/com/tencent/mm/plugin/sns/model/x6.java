package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class x6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f155008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f155009e;

    public x6(b7 b7Var, List list) {
        this.f155009e = b7Var;
        this.f155008d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$4");
        List list = this.f155008d;
        if (!x8.L0(list)) {
            b7 b7Var = this.f155009e;
            if (!x8.L0(b7Var.f154313u.f284560d)) {
                long jLongValue = ((Long) list.get(0)).longValue();
                long jLongValue2 = ((Long) list.get(list.size() - 1)).longValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = b7Var.f154313u.f284560d.iterator();
                while (it.hasNext()) {
                    jx3.u uVar = (jx3.u) it.next();
                    if (!x8.L0(uVar.f284563d)) {
                        Iterator it5 = uVar.f284563d.iterator();
                        while (it5.hasNext()) {
                            Long l16 = (Long) it5.next();
                            if (l16.longValue() < jLongValue && l16.longValue() > jLongValue2) {
                                arrayList.add(l16);
                            }
                        }
                    }
                }
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    Long l17 = (Long) it6.next();
                    if (!list.contains(l17)) {
                        long jLongValue3 = l17.longValue();
                        b7Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("removeFeed", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUnreadTipManager", "removeFeed:%s", Long.valueOf(jLongValue3));
                        jx3.t tVar = b7Var.f154313u;
                        if (!x8.L0(tVar.f284560d)) {
                            Iterator it7 = tVar.f284560d.iterator();
                            while (it7.hasNext()) {
                                jx3.u uVar2 = (jx3.u) it7.next();
                                uVar2.f284563d.remove(Long.valueOf(jLongValue3));
                                if (x8.L0(uVar2.f284563d)) {
                                    it7.remove();
                                    if (uVar2 == b7Var.f154314v) {
                                        b7Var.f154314v = null;
                                    }
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("removeFeed", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager");
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsUnreadTipManager$4");
    }
}
