package com.tencent.thumbplayer.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class TPHashMapBuilder<K, V> {
    private Map<K, V> map = new HashMap();

    public Map<K, V> build() {
        return this.map;
    }

    public TPHashMapBuilder<K, V> put(K k16, V v16) {
        this.map.put(k16, v16);
        return this;
    }

    public Map<K, V> readOnly() {
        return Collections.unmodifiableMap(this.map);
    }
}
