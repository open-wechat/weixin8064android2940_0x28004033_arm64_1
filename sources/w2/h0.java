package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public static final h0 f388536d = new h0();

    public h0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s1.c0 Saver = (s1.c0) obj;
        d3.d it = (d3.d) obj2;
        kotlin.jvm.internal.o.g(Saver, "$this$Saver");
        kotlin.jvm.internal.o.g(it, "it");
        List list = it.f207650d;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(f1.a((d3.b) list.get(i16), f1.f388510r, Saver));
        }
        return arrayList;
    }
}
