package wb;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class j extends h {

    /* renamed from: e */
    public final /* synthetic */ k f390292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(kVar);
        this.f390292e = kVar;
    }

    @Override // wb.h
    public final boolean d(Object obj) {
        return this.f390292e.containsValue(obj);
    }

    @Override // wb.h
    public final boolean e(Object obj) {
        Object obj2;
        k kVar = this.f390292e;
        Object[] objArr = kVar.f390293p;
        Object[] objArr2 = kVar.f390305i;
        int length = objArr.length;
        boolean z16 = false;
        while (true) {
            int i16 = length - 1;
            if (length <= 0) {
                return z16;
            }
            Object obj3 = objArr2[i16];
            if ((obj3 != null && obj3 != s.f390303n && obj == objArr[i16]) || ((obj2 = objArr[i16]) != null && obj2.equals(obj))) {
                kVar.l(i16);
                z16 = true;
            }
            length = i16;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new i(this, this.f390292e);
    }
}
