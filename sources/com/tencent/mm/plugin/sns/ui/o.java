package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f160056a;

    /* renamed from: b, reason: collision with root package name */
    public final List f160057b;

    public o() {
        this.f160056a = null;
        LinkedList linkedList = new LinkedList();
        this.f160057b = linkedList;
        this.f160056a = com.tencent.mm.plugin.sns.model.l4.sd();
        linkedList.clear();
    }

    public void a(boolean z16) {
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        int i16 = !z16 ? 1 : 0;
        List list = this.f160057b;
        if (i16 == 1) {
            SnsMethodCalculate.markStartTimeMs("getTypeNum", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("getTypeNum", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
                    z17 = false;
                    break;
                } else if (((Integer) it.next()).intValue() == i16) {
                    SnsMethodCalculate.markEndTimeMs("getTypeNum", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
                    z17 = true;
                    break;
                }
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdapterLoader", "thread is loading ui should be not load any", null);
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
                return;
            }
        }
        if (z16) {
            ((LinkedList) list).size();
        }
        LinkedList linkedList = (LinkedList) list;
        if (linkedList.size() > 1) {
            SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("addType", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        linkedList.add(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addType", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        if (z16) {
            com.tencent.mm.plugin.sns.model.l4.xd().post(new l(this, z16));
        } else {
            List listB = b();
            SnsMethodCalculate.markStartTimeMs("notifyInUI", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            this.f160056a.post(new m(this, listB, true));
            SnsMethodCalculate.markEndTimeMs("notifyInUI", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        }
        SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
    }

    public abstract List b();

    public abstract void c(List list);
}
