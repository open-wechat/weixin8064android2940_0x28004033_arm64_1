package j1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public final class c3 {

    /* renamed from: a */
    public final List f275572a;

    /* renamed from: b */
    public final int f275573b;

    /* renamed from: c */
    public int f275574c;

    /* renamed from: d */
    public final List f275575d;

    /* renamed from: e */
    public final HashMap f275576e;

    /* renamed from: f */
    public final oh5.g f275577f;

    public c3(List keyInfos, int i16) {
        kotlin.jvm.internal.o.g(keyInfos, "keyInfos");
        this.f275572a = keyInfos;
        this.f275573b = i16;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException("Invalid start index".toString());
        }
        this.f275575d = new ArrayList();
        HashMap map = new HashMap();
        int size = keyInfos.size();
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            k2 k2Var = (k2) this.f275572a.get(i18);
            Integer numValueOf = Integer.valueOf(k2Var.f275692c);
            int i19 = k2Var.f275693d;
            map.put(numValueOf, new d2(i18, i17, i19));
            i17 += i19;
        }
        this.f275576e = map;
        this.f275577f = oh5.h.a(new b3(this));
    }

    public final int a(k2 keyInfo) {
        kotlin.jvm.internal.o.g(keyInfo, "keyInfo");
        d2 d2Var = (d2) this.f275576e.get(Integer.valueOf(keyInfo.f275692c));
        if (d2Var != null) {
            return d2Var.f275585b;
        }
        return -1;
    }

    public final boolean b(int i16, int i17) {
        int i18;
        HashMap map = this.f275576e;
        d2 d2Var = (d2) map.get(Integer.valueOf(i16));
        if (d2Var == null) {
            return false;
        }
        int i19 = d2Var.f275585b;
        int i26 = i17 - d2Var.f275586c;
        d2Var.f275586c = i17;
        if (i26 == 0) {
            return true;
        }
        Collection<d2> collectionValues = map.values();
        kotlin.jvm.internal.o.f(collectionValues, "groupInfos.values");
        for (d2 d2Var2 : collectionValues) {
            if (d2Var2.f275585b >= i19 && !kotlin.jvm.internal.o.b(d2Var2, d2Var) && (i18 = d2Var2.f275585b + i26) >= 0) {
                d2Var2.f275585b = i18;
            }
        }
        return true;
    }
}
