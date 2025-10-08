package ve;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.d0;
import ph5.n0;

/* loaded from: classes12.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f381200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(0);
        this.f381200d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        List list = this.f381200d.f381202a;
        kotlin.jvm.internal.o.d(list);
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = ((i) it.next()).f381198g;
            kotlin.jvm.internal.o.d(num);
            arrayList.add(Integer.valueOf(num.intValue()));
        }
        return Integer.valueOf(n0.G0(arrayList));
    }
}
