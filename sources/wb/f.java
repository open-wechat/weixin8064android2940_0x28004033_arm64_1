package wb;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class f extends h {

    /* renamed from: e */
    public final /* synthetic */ k f390288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar) {
        super(kVar);
        this.f390288e = kVar;
    }

    @Override // wb.h
    public final /* bridge */ /* synthetic */ boolean d(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.f390288e.get(entry.getKey());
        Object value = entry.getValue();
        if (value != obj2) {
            return obj2 != null && obj2.equals(value);
        }
        return true;
    }

    @Override // wb.h
    public final /* bridge */ /* synthetic */ boolean e(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        k kVar = this.f390288e;
        int iS = kVar.s(key);
        if (iS < 0) {
            return false;
        }
        Object value = entry.getValue();
        Object obj2 = kVar.f390293p[iS];
        if (value != obj2 && (value == null || !value.equals(obj2))) {
            return false;
        }
        kVar.l(iS);
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e(this, this.f390288e);
    }
}
