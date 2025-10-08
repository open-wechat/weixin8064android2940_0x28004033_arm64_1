package o2;

import java.util.List;

/* loaded from: classes12.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f316045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(List list) {
        super(1);
        this.f316045d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l1 layout = (l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        List list = this.f316045d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            l1.f(layout, (m1) list.get(i16), 0, 0, 0.0f, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
