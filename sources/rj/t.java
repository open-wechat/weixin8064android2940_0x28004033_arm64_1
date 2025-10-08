package rj;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f346447a;

    /* renamed from: b, reason: collision with root package name */
    public final s[] f346448b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f346449c;

    /* renamed from: d, reason: collision with root package name */
    public int f346450d = 0;

    public t(int i16) {
        this.f346447a = i16;
        this.f346448b = new s[i16];
        this.f346449c = new HashMap(i16);
    }

    public synchronized Object a(Object obj) {
        s sVar = (s) this.f346449c.get(obj);
        if (sVar == null) {
            return null;
        }
        sVar.f346445f = System.currentTimeMillis();
        c(sVar.f346446g);
        return sVar.f346444e;
    }

    public synchronized Object b(Object obj, Object obj2) {
        s sVar = (s) this.f346449c.get(obj);
        if (sVar != null) {
            Object obj3 = sVar.f346444e;
            sVar.f346444e = obj2;
            sVar.f346445f = System.currentTimeMillis();
            c(sVar.f346446g);
            return obj3;
        }
        int i16 = this.f346450d;
        if (i16 >= this.f346447a) {
            this.f346449c.remove(this.f346448b[0].f346443d);
            s sVar2 = new s(obj, obj2, 0);
            this.f346448b[0] = sVar2;
            c(sVar2.f346446g);
            this.f346449c.put(obj, sVar2);
        } else {
            s sVar3 = new s(obj, obj2, i16);
            s[] sVarArr = this.f346448b;
            int i17 = this.f346450d;
            this.f346450d = i17 + 1;
            sVarArr[i17] = sVar3;
            this.f346449c.put(obj, sVar3);
        }
        return null;
    }

    public final void c(int i16) {
        int i17 = i16 << 1;
        int i18 = i17 + 1;
        int i19 = i17 + 2;
        int i26 = this.f346450d;
        if (i18 >= i26) {
            return;
        }
        s[] sVarArr = this.f346448b;
        if (i19 >= i26) {
            if (sVarArr[i16].f346445f >= sVarArr[i18].f346445f) {
                d(i16, i18);
                c(i18);
                return;
            }
            return;
        }
        long j16 = sVarArr[i18].f346445f;
        long j17 = sVarArr[i19].f346445f;
        long j18 = j16 - j17;
        if (j18 <= 0 && j16 <= sVarArr[i16].f346445f) {
            d(i16, i18);
            c(i18);
        } else {
            if (j18 <= 0 || j17 > sVarArr[i16].f346445f) {
                return;
            }
            d(i16, i19);
            c(i19);
        }
    }

    public final void d(int i16, int i17) {
        s[] sVarArr = this.f346448b;
        s sVar = sVarArr[i16];
        s sVar2 = sVarArr[i17];
        sVarArr[i16] = sVar2;
        sVar2.f346446g = i16;
        sVarArr[i17] = sVar;
        sVar.f346446g = i17;
    }
}
