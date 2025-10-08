package io.clipworks.analytics;

import android.util.ArraySet;
import hh5.a;
import hh5.f;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import s.e;

/* loaded from: classes14.dex */
public class ALEventBridge {
    private final Set<a> _eventSinks = new ArraySet();

    public void addEventSink(a aVar) {
        this._eventSinks.add(aVar);
    }

    public boolean hasAnyEventSink() {
        return !this._eventSinks.isEmpty();
    }

    public void removeEventSink(a aVar) {
        this._eventSinks.remove(aVar);
    }

    public void sinkEventS12(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        try {
            f fVar = (f) f.f261733o.parseFrom(byteBuffer);
            int i16 = fVar.f261738h;
            int i17 = fVar.f261739i;
            long j16 = fVar.f261735e;
            fVar.getName();
            Map mapE = fVar.g().e();
            TreeMap treeMap = new TreeMap();
            if (mapE != null) {
                treeMap.putAll(mapE);
            }
            treeMap.put("GSN", String.valueOf(i16));
            treeMap.put("LSN", String.valueOf(i17));
            treeMap.put("SDKTimestamp", String.valueOf(j16));
            Iterator<a> it = this._eventSinks.iterator();
            if (it.hasNext()) {
                e.a(it.next());
                throw null;
            }
        } catch (Exception unused) {
        }
    }
}
