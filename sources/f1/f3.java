package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f225027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(List list) {
        super(1);
        this.f225027d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        List list = this.f225027d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            oh5.l lVar = (oh5.l) list.get(i16);
            o2.l1.d(layout, (o2.m1) lVar.f319907d, ((i3.m) lVar.f319908e).f266507a, 0.0f, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
