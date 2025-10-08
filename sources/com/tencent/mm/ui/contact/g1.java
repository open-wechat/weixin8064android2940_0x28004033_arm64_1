package com.tencent.mm.ui.contact;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class g1 implements Comparator {

    /* renamed from: d */
    public final /* synthetic */ j1 f193796d;

    public g1(j1 j1Var) {
        this.f193796d = j1Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iIntValue;
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        if (entry.getValue() != entry2.getValue()) {
            return ((Integer) entry2.getValue()).intValue() - ((Integer) entry.getValue()).intValue();
        }
        j1 j1Var = this.f193796d;
        int iIntValue2 = Integer.MAX_VALUE;
        if (((HashMap) j1Var.f194034e).get(entry.getKey()) != null) {
            iIntValue = ((Integer) ((HashMap) j1Var.f194034e).get(entry.getKey())).intValue();
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        if (((HashMap) j1Var.f194034e).get(entry2.getKey()) != null) {
            iIntValue2 = ((Integer) ((HashMap) j1Var.f194034e).get(entry2.getKey())).intValue();
        }
        return iIntValue - iIntValue2;
    }
}
