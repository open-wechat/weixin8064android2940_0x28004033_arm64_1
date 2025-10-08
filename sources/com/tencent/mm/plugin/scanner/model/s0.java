package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes13.dex */
public abstract class s0 {
    public static LinkedList a(List list) {
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            LinkedList linkedList2 = ((b) list.get(i16)).f149486f;
            for (int i17 = 0; i17 < linkedList2.size(); i17++) {
                a aVar = (a) linkedList2.get(i17);
                if (!x8.K0(aVar.f149472t)) {
                    linkedList.add(aVar.f149472t);
                }
            }
        }
        return linkedList;
    }

    public static boolean b(List list, Map map) {
        if (map == null || map.size() <= 0 || list == null) {
            return false;
        }
        boolean z16 = false;
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (list.get(i16) != null) {
                LinkedList linkedList = ((b) list.get(i16)).f149486f;
                boolean z17 = false;
                for (int i17 = 0; i17 < linkedList.size(); i17++) {
                    a aVar = (a) linkedList.get(i17);
                    if (!x8.K0(aVar.f149472t)) {
                        a aVar2 = (a) map.get(aVar.f149472t);
                        if (aVar2 != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProductUpdateLogic", "Updating action , info: key=" + aVar.f149472t, null);
                            linkedList.remove(i17);
                            linkedList.add(i17, aVar2);
                            z16 = true;
                            z17 = true;
                        }
                    } else {
                        z17 = true;
                    }
                }
                ((b) list.get(i16)).f149485e = z17;
            }
        }
        return z16;
    }
}
