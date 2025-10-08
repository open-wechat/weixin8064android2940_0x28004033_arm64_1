package no;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.f2;
import ht4.e0;
import ql3.f;

/* loaded from: classes7.dex */
public class a extends f2 {
    public static final e0 K1 = f2.initAutoDBInfo(a.class);

    public a() {
    }

    public void f2(int i16) {
        int iD0 = D0() | i16;
        if (D0() >= 0 && D0() < 536870912 && ((iD0 >= 536870912 || iD0 < 0) && l1().contains("@"))) {
            String strL1 = l1();
            Integer numValueOf = Integer.valueOf(D0());
            Integer numValueOf2 = Integer.valueOf(i16);
            boolean z16 = x8.f182599a;
            m2.j("Conversition", "wrong add attr flag: %s, %s, %s, %s", strL1, numValueOf, numValueOf2, new c4());
            f.INSTANCE.c(20435, 2, Integer.valueOf(D0()), Integer.valueOf(i16), l1());
        }
        p1(i16 | D0());
    }

    public boolean g2(int i16) {
        return (i16 & D0()) != 0;
    }

    @Override // gl.f2, ht4.f0
    public e0 getDBInfo() {
        return K1;
    }

    public void h2(int i16) {
        p1((~i16) & D0());
    }

    public a(String str) {
        e2(str);
    }
}
