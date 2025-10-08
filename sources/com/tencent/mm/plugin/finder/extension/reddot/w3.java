package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class w3 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f100185d;

    public w3(LinkedList linkedList) {
        this.f100185d = linkedList;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i16;
        Map.Entry entry = (Map.Entry) obj;
        LinkedList linkedList = this.f100185d;
        Iterator it = linkedList.iterator();
        int i17 = 0;
        while (true) {
            i16 = -1;
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            Integer num = (Integer) it.next();
            if (num != null && num.intValue() == ((o3) entry.getValue()).f99958a.field_businessType) {
                break;
            }
            i17++;
        }
        if (i17 < 0) {
            i17 = Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i17);
        Map.Entry entry2 = (Map.Entry) obj2;
        Iterator it5 = linkedList.iterator();
        int i18 = 0;
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Integer num2 = (Integer) it5.next();
            if (num2 != null && num2.intValue() == ((o3) entry2.getValue()).f99958a.field_businessType) {
                i16 = i18;
                break;
            }
            i18++;
        }
        return rh5.a.b(numValueOf, Integer.valueOf(i16 >= 0 ? i16 : Integer.MAX_VALUE));
    }
}
