package com.google.gson.internal;

import java.math.BigDecimal;

/* loaded from: classes10.dex */
public final class u extends Number {

    /* renamed from: d, reason: collision with root package name */
    public final String f26454d;

    public u(String str) {
        this.f26454d = str;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f26454d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        Object obj2 = ((u) obj).f26454d;
        String str = this.f26454d;
        return str == obj2 || str.equals(obj2);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f26454d);
    }

    public int hashCode() {
        return this.f26454d.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        String str = this.f26454d;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return new BigDecimal(str).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(str);
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        String str = this.f26454d;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public String toString() {
        return this.f26454d;
    }
}
