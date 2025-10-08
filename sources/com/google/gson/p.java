package com.google.gson;

import com.google.gson.internal.u;
import java.math.BigInteger;

/* loaded from: classes11.dex */
public final class p extends k {

    /* renamed from: d, reason: collision with root package name */
    public final Object f26460d;

    public p(Boolean bool) {
        bool.getClass();
        this.f26460d = bool;
    }

    public static boolean g(p pVar) {
        Object obj = pVar.f26460d;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public Number d() {
        Object obj = this.f26460d;
        return obj instanceof String ? new u((String) obj) : (Number) obj;
    }

    public String e() {
        Object obj = this.f26460d;
        return obj instanceof Number ? d().toString() : obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        Object obj2 = this.f26460d;
        Object obj3 = pVar.f26460d;
        if (obj2 == null) {
            return obj3 == null;
        }
        if (g(this) && g(pVar)) {
            return d().longValue() == pVar.d().longValue();
        }
        if (!(obj2 instanceof Number) || !(obj3 instanceof Number)) {
            return obj2.equals(obj3);
        }
        double dDoubleValue = d().doubleValue();
        double dDoubleValue2 = pVar.d().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long jDoubleToLongBits;
        Object obj = this.f26460d;
        if (obj == null) {
            return 31;
        }
        if (g(this)) {
            jDoubleToLongBits = d().longValue();
        } else {
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(d().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public p(Number number) {
        number.getClass();
        this.f26460d = number;
    }

    public p(String str) {
        str.getClass();
        this.f26460d = str;
    }
}
