package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collection;
import java.util.Set;
import java.util.TreeMap;
import wk5.n0;

/* loaded from: classes4.dex */
public final class x extends TreeMap {

    /* renamed from: d, reason: collision with root package name */
    public final int f224732d;

    public x(int i16) {
        super(w.f224731d);
        this.f224732d = i16;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        SnsMethodCalculate.markStartTimeMs("containsKey", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("containsKey", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("containsKey", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        boolean zContainsKey = super.containsKey((String) obj);
        SnsMethodCalculate.markEndTimeMs("containsKey", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("containsKey", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return zContainsKey;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        SnsMethodCalculate.markStartTimeMs("containsValue", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj instanceof s)) {
            SnsMethodCalculate.markEndTimeMs("containsValue", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("containsValue", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        boolean zContainsValue = super.containsValue((s) obj);
        SnsMethodCalculate.markEndTimeMs("containsValue", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("containsValue", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return zContainsValue;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final /* bridge */ Set entrySet() {
        SnsMethodCalculate.markStartTimeMs("entrySet", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markStartTimeMs("getEntries", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        Set setEntrySet = super.entrySet();
        SnsMethodCalculate.markEndTimeMs("getEntries", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("entrySet", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return setEntrySet;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        s sVar = (s) super.get((String) obj);
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return sVar;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("getOrDefault", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("getOrDefault", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return obj2;
        }
        SnsMethodCalculate.markStartTimeMs("getOrDefault", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        s sVar = (s) super.getOrDefault((String) obj, (s) obj2);
        SnsMethodCalculate.markEndTimeMs("getOrDefault", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("getOrDefault", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return sVar;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final /* bridge */ Set keySet() {
        SnsMethodCalculate.markStartTimeMs("keySet", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markStartTimeMs("getKeys", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        Set setKeySet = super.keySet();
        SnsMethodCalculate.markEndTimeMs("getKeys", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("keySet", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return setKeySet;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        s sVar;
        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        String key = (String) obj;
        s value = (s) obj2;
        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        if (kotlin.jvm.internal.o.b(key, "18446744073709551615") || n0.y(key, "*", false)) {
            SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            sVar = null;
        } else {
            sVar = (s) super.put(key, value);
            if (size() > this.f224732d) {
                Set setKeySet = keySet();
                kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
                remove(ph5.n0.f0(setKeySet));
            }
            SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        }
        SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return sVar;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        s sVar = (s) super.remove((String) obj);
        SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return sVar;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        SnsMethodCalculate.markStartTimeMs("size", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markStartTimeMs("getSize", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        int size = super.size();
        SnsMethodCalculate.markEndTimeMs("getSize", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("size", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return size;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final /* bridge */ Collection values() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markStartTimeMs("getValues", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        Collection collectionValues = super.values();
        SnsMethodCalculate.markEndTimeMs("getValues", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return collectionValues;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        if (!(obj == null ? true : obj instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return false;
        }
        if (!(obj2 != null ? obj2 instanceof s : true)) {
            SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        boolean zRemove = super.remove((String) obj, (s) obj2);
        SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        SnsMethodCalculate.markEndTimeMs("remove", "com.tencent.mm.plugin.sns.ui.improve.component.unread.UnreadMap");
        return zRemove;
    }
}
