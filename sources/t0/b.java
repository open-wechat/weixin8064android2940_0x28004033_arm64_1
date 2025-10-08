package t0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public class b extends n implements Map {

    /* renamed from: n */
    public m f360034n;

    public b(n nVar) {
        if (nVar != null) {
            int i16 = nVar.f360074f;
            b(this.f360074f + i16);
            if (this.f360074f != 0) {
                for (int i17 = 0; i17 < i16; i17++) {
                    put(nVar.h(i17), nVar.j(i17));
                }
            } else if (i16 > 0) {
                System.arraycopy(nVar.f360072d, 0, this.f360072d, 0, i16);
                System.arraycopy(nVar.f360073e, 0, this.f360073e, 0, i16 << 1);
                this.f360074f = i16;
            }
        }
    }

    @Override // java.util.Map
    public Set entrySet() {
        if (this.f360034n == null) {
            this.f360034n = new a(this);
        }
        m mVar = this.f360034n;
        if (mVar.f360065a == null) {
            mVar.f360065a = new i(mVar);
        }
        return mVar.f360065a;
    }

    @Override // java.util.Map
    public Set keySet() {
        if (this.f360034n == null) {
            this.f360034n = new a(this);
        }
        m mVar = this.f360034n;
        if (mVar.f360066b == null) {
            mVar.f360066b = new j(mVar);
        }
        return mVar.f360066b;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        b(this.f360074f + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        if (this.f360034n == null) {
            this.f360034n = new a(this);
        }
        m mVar = this.f360034n;
        if (mVar.f360067c == null) {
            mVar.f360067c = new l(mVar);
        }
        return mVar.f360067c;
    }
}
