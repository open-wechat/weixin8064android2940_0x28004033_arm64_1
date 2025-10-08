package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class u9 extends ba {
    public u9(int i16) {
        super(i16, null);
    }

    @Override // com.google.protobuf.ba
    public void g() {
        if (!this.f26549g) {
            for (int i16 = 0; i16 < d(); i16++) {
                Map.Entry entryC = c(i16);
                if (((a5) entryC.getKey()).l1()) {
                    entryC.setValue(Collections.unmodifiableList((List) entryC.getValue()));
                }
            }
            for (Map.Entry entry : e()) {
                if (((a5) entry.getKey()).l1()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (this.f26549g) {
            return;
        }
        this.f26548f = this.f26548f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f26548f);
        this.f26551i = this.f26551i.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f26551i);
        this.f26549g = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return h((Comparable) obj, obj2);
    }
}
