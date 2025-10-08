package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class jm implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final jm f107097d = new jm();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer num;
        Integer num2;
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        boolean z16 = false;
        boolean z17 = ((dm) entry.getValue()).f106410l.isEmpty() || ((num2 = (Integer) ((dm) entry.getValue()).f106410l.getLast()) != null && num2.intValue() == 1);
        if (((dm) entry2.getValue()).f106410l.isEmpty() || ((num = (Integer) ((dm) entry2.getValue()).f106410l.getLast()) != null && num.intValue() == 1)) {
            z16 = true;
        }
        return z17 == z16 ? (int) (((dm) entry2.getValue()).f106416r - ((dm) entry.getValue()).f106416r) : z17 ? 1 : -1;
    }
}
