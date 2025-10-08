package com.google.android.gms.internal.measurement;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes11.dex */
class zzaay<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private boolean zzbls;
    private final int zzbtx;
    private List<zzabd> zzbty;
    private Map<K, V> zzbtz;
    private volatile zzabf zzbua;
    private Map<K, V> zzbub;

    private zzaay(int i16) {
        this.zzbtx = i16;
        this.zzbty = Collections.emptyList();
        this.zzbtz = Collections.emptyMap();
        this.zzbub = Collections.emptyMap();
    }

    private final int zza(K k16) {
        int size = this.zzbty.size() - 1;
        if (size >= 0) {
            int iCompareTo = k16.compareTo((Comparable) this.zzbty.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i16 = 0;
        while (i16 <= size) {
            int i17 = (i16 + size) / 2;
            int iCompareTo2 = k16.compareTo((Comparable) this.zzbty.get(i17).getKey());
            if (iCompareTo2 < 0) {
                size = i17 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i17;
                }
                i16 = i17 + 1;
            }
        }
        return -(i16 + 1);
    }

    public static <FieldDescriptorType extends zzzo<FieldDescriptorType>> zzaay<FieldDescriptorType, Object> zzag(int i16) {
        return new zzaaz(i16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzai(int i16) {
        zzul();
        V v16 = (V) this.zzbty.remove(i16).getValue();
        if (!this.zzbtz.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzum().entrySet().iterator();
            this.zzbty.add(new zzabd(this, it.next()));
            it.remove();
        }
        return v16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzul() {
        if (this.zzbls) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzum() {
        zzul();
        if (this.zzbtz.isEmpty() && !(this.zzbtz instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzbtz = treeMap;
            this.zzbub = treeMap.descendingMap();
        }
        return (SortedMap) this.zzbtz;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzul();
        if (!this.zzbty.isEmpty()) {
            this.zzbty.clear();
        }
        if (this.zzbtz.isEmpty()) {
            return;
        }
        this.zzbtz.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza((zzaay<K, V>) comparable) >= 0 || this.zzbtz.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zzbua == null) {
            this.zzbua = new zzabf(this, null);
        }
        return this.zzbua;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaay)) {
            return super.equals(obj);
        }
        zzaay zzaayVar = (zzaay) obj;
        int size = size();
        if (size != zzaayVar.size()) {
            return false;
        }
        int iZzuj = zzuj();
        if (iZzuj != zzaayVar.zzuj()) {
            return entrySet().equals(zzaayVar.entrySet());
        }
        for (int i16 = 0; i16 < iZzuj; i16++) {
            if (!zzah(i16).equals(zzaayVar.zzah(i16))) {
                return false;
            }
        }
        if (iZzuj != size) {
            return this.zzbtz.equals(zzaayVar.zzbtz);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza((zzaay<K, V>) comparable);
        return iZza >= 0 ? (V) this.zzbty.get(iZza).getValue() : this.zzbtz.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzuj = zzuj();
        int iHashCode = 0;
        for (int i16 = 0; i16 < iZzuj; i16++) {
            iHashCode += this.zzbty.get(i16).hashCode();
        }
        return this.zzbtz.size() > 0 ? iHashCode + this.zzbtz.hashCode() : iHashCode;
    }

    public final boolean isImmutable() {
        return this.zzbls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public /* synthetic */ Object put(Object obj, Object obj2) {
        return zza((zzaay<K, V>) obj, (Comparable) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzul();
        Comparable comparable = (Comparable) obj;
        int iZza = zza((zzaay<K, V>) comparable);
        if (iZza >= 0) {
            return zzai(iZza);
        }
        if (this.zzbtz.isEmpty()) {
            return null;
        }
        return this.zzbtz.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzbty.size() + this.zzbtz.size();
    }

    public final Map.Entry<K, V> zzah(int i16) {
        return this.zzbty.get(i16);
    }

    public void zzrg() {
        if (this.zzbls) {
            return;
        }
        this.zzbtz = this.zzbtz.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzbtz);
        this.zzbub = this.zzbub.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzbub);
        this.zzbls = true;
    }

    public final int zzuj() {
        return this.zzbty.size();
    }

    public final Iterable<Map.Entry<K, V>> zzuk() {
        return this.zzbtz.isEmpty() ? zzaba.zzun() : this.zzbtz.entrySet();
    }

    public /* synthetic */ zzaay(int i16, zzaaz zzaazVar) {
        this(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final V zza(K k16, V v16) {
        zzul();
        int iZza = zza((zzaay<K, V>) k16);
        if (iZza >= 0) {
            return (V) this.zzbty.get(iZza).setValue(v16);
        }
        zzul();
        if (this.zzbty.isEmpty() && !(this.zzbty instanceof ArrayList)) {
            this.zzbty = new ArrayList(this.zzbtx);
        }
        int i16 = -(iZza + 1);
        if (i16 >= this.zzbtx) {
            return zzum().put(k16, v16);
        }
        int size = this.zzbty.size();
        int i17 = this.zzbtx;
        if (size == i17) {
            zzabd zzabdVarRemove = this.zzbty.remove(i17 - 1);
            zzum().put((Comparable) zzabdVarRemove.getKey(), zzabdVarRemove.getValue());
        }
        this.zzbty.add(i16, new zzabd(this, k16, v16));
        return null;
    }
}
