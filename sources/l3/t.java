package l3;

import java.util.List;
import o2.l1;
import o2.m1;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f295451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(List list) {
        super(1);
        this.f295451d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l1 layout = (l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        List list = this.f295451d;
        int iH = ph5.c0.h(list);
        if (iH >= 0) {
            int i16 = 0;
            while (true) {
                l1.e(layout, (m1) list.get(i16), 0, 0, 0.0f, 4, null);
                if (i16 == iH) {
                    break;
                }
                i16++;
            }
        }
        return oh5.f0.f319900a;
    }
}
