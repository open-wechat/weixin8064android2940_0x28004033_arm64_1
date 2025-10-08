package com.google.protobuf;

import java.util.Map;

/* loaded from: classes14.dex */
public class y9 implements Map.Entry, Comparable {

    /* renamed from: d */
    public final Comparable f27362d;

    /* renamed from: e */
    public Object f27363e;

    /* renamed from: f */
    public final /* synthetic */ ba f27364f;

    public y9(ba baVar, Comparable comparable, Object obj) {
        this.f27364f = baVar;
        this.f27362d = comparable;
        this.f27363e = obj;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f27362d.compareTo(((y9) obj).f27362d);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f27362d;
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f27363e;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f27362d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f27363e;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Comparable comparable = this.f27362d;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f27363e;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        this.f27364f.b();
        Object obj2 = this.f27363e;
        this.f27363e = obj;
        return obj2;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f27362d);
        String strValueOf2 = String.valueOf(this.f27363e);
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb6.append(strValueOf);
        sb6.append("=");
        sb6.append(strValueOf2);
        return sb6.toString();
    }
}
