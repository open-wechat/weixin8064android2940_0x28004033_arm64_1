package pt1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public int f330592d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f330593e;

    public e(f fVar, d dVar) {
        this.f330593e = fVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i16 = this.f330592d;
        ArrayList arrayList = this.f330593e.f330594d;
        return i16 < (arrayList == null ? 0 : arrayList.size());
    }

    @Override // java.util.Iterator
    public Object next() {
        ArrayList arrayList;
        int i16 = this.f330592d;
        this.f330592d = i16 + 1;
        f fVar = this.f330593e;
        ArrayList arrayList2 = fVar.f330594d;
        if (arrayList2 == null || arrayList2.size() <= i16 || i16 < 0 || (arrayList = fVar.f330594d) == null) {
            return null;
        }
        return (i) arrayList.get(i16);
    }

    @Override // java.util.Iterator
    public void remove() {
    }
}
