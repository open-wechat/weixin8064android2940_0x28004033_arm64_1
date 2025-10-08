package com.google.android.gms.internal.measurement;

import java.util.Map;

/* loaded from: classes11.dex */
final class zzabd implements Comparable, Map.Entry {
    private Object value;
    private final Comparable zzbue;
    private final /* synthetic */ zzaay zzbuf;

    public zzabd(zzaay zzaayVar, Comparable comparable, Object obj) {
        this.zzbuf = zzaayVar;
        this.zzbue = comparable;
        this.value = obj;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ((Comparable) getKey()).compareTo((Comparable) ((zzabd) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return equals(this.zzbue, entry.getKey()) && equals(this.value, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.zzbue;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.zzbue;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.value;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.zzbuf.zzul();
        Object obj2 = this.value;
        this.value = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzbue);
        String strValueOf2 = String.valueOf(this.value);
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb6.append(strValueOf);
        sb6.append("=");
        sb6.append(strValueOf2);
        return sb6.toString();
    }

    public zzabd(zzaay zzaayVar, Map.Entry entry) {
        this(zzaayVar, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean equals(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }
}
