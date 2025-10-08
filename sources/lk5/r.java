package lk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.c3;
import ph5.p0;

/* loaded from: classes14.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f298630d;

    /* renamed from: e */
    public final /* synthetic */ l f298631e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, l lVar) {
        super(0);
        this.f298630d = sVar;
        this.f298631e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Iterable iterable = (List) this.f298630d.f298636e.getValue();
        if (iterable == null) {
            iterable = p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((c3) it.next()).y0(this.f298631e));
        }
        return arrayList;
    }
}
