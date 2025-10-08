package xm;

import di5.l;
import fq4.e;
import fq4.g;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes10.dex */
public final class d extends pb3.a {

    /* renamed from: d */
    public final Object f424775d;

    /* renamed from: e */
    public final b f424776e;

    public d(int i16, Object obj, b config) {
        o.g(config, "config");
        this.f424775d = obj;
        this.f424776e = config;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        ((e) ((n) ((g) this.f424776e).f232859d).getValue()).getClass();
        yn4.a thiz = (yn4.a) this.f424775d;
        yn4.a other2 = (yn4.a) other.f424775d;
        o.g(thiz, "thiz");
        o.g(other2, "other");
        return false;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        o.g(other, "other");
        ((e) ((n) ((g) this.f424776e).f232859d).getValue()).getClass();
        yn4.a thiz = (yn4.a) this.f424775d;
        yn4.a other2 = (yn4.a) other.f424775d;
        o.g(thiz, "thiz");
        o.g(other2, "other");
        g73.d dVarK = thiz.k();
        if (dVarK == null) {
            return 0;
        }
        long j16 = dVarK.getLong(dVarK.f236587d + 2);
        g73.d dVarK2 = other2.k();
        return o.j(j16, dVarK2 != null ? dVarK2.getLong(dVarK2.f236587d + 2) : 0L);
    }

    @Override // pb3.a, c75.c
    public int h() {
        int integer;
        l lVar;
        b bVar = this.f424776e;
        bVar.getClass();
        Object obj = this.f424775d;
        yn4.a data = (yn4.a) obj;
        o.g(data, "data");
        if (data.o()) {
            integer = 1000000;
        } else {
            g73.d dVarK = data.k();
            integer = dVarK != null ? dVarK.getInteger(dVarK.f236587d + 4) : 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f424774b;
        int iIntValue = (!linkedHashMap.keySet().contains(Integer.valueOf(integer)) || (lVar = (l) linkedHashMap.get(Integer.valueOf(integer))) == null) ? 0 : ((Number) lVar.invoke(obj)).intValue();
        a aVar = b.f424772c;
        o.g(data, "data");
        int iA = aVar.a("", integer, iIntValue);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) bVar.f424773a;
        if (linkedHashMap2.keySet().contains(Integer.valueOf(iA))) {
            return iA;
        }
        o.g(data, "data");
        int iA2 = aVar.a("", integer, 0);
        if (linkedHashMap2.keySet().contains(Integer.valueOf(iA2))) {
            return iA2;
        }
        return 1;
    }

    @Override // pb3.d
    public String v() {
        ((e) ((n) ((g) this.f424776e).f232859d).getValue()).getClass();
        yn4.a data = (yn4.a) this.f424775d;
        o.g(data, "data");
        g73.d dVarK = data.k();
        return (dVarK != null ? Long.valueOf(dVarK.getLong(dVarK.f236587d + 2)) : Integer.valueOf(data.hashCode())).toString();
    }
}
