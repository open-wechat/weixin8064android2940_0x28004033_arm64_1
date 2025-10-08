package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o5 implements com.tencent.mm.plugin.sns.storage.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f154799a = new HashMap();

    public static void a(o5 o5Var, int i16) {
        boolean z16;
        long jB;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        o5Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pushImp", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        HashMap map = o5Var.f154799a;
        if (map == null || map.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsExtCache", "nothing need to pushto snsext", null);
            SnsMethodCalculate.markEndTimeMs("pushImp", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        } else {
            System.currentTimeMillis();
            if (l4.Fa() != null) {
                jB = l4.Fa().b(Thread.currentThread().getId());
                z16 = true;
            } else {
                z16 = false;
                jB = 0;
            }
            LinkedList linkedList = new LinkedList();
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                linkedList.add((String) it.next());
                if (linkedList.size() >= i16) {
                    break;
                }
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                if (map.containsKey(str) && !l4.Fd()) {
                    l4.hc().K1((com.tencent.mm.plugin.sns.storage.y1) map.get(str));
                    map.remove(str);
                }
            }
            if (z16) {
                l4.Fa().h(jB);
            }
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("pushImp", "com.tencent.mm.plugin.sns.model.SnsExtCache");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsExtCache");
    }
}
