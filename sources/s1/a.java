package s1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class a extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f351380d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.p pVar) {
        super(2);
        this.f351380d = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 Saver = (c0) obj;
        kotlin.jvm.internal.o.g(Saver, "$this$Saver");
        List list = (List) this.f351380d.invoke(Saver, obj2);
        int size = list.size();
        int i16 = 0;
        while (i16 < size) {
            int i17 = i16 + 1;
            Object obj3 = list.get(i16);
            if (obj3 != null && !((d) Saver).f351385a.b(obj3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            i16 = i17;
        }
        if (!list.isEmpty()) {
            return new ArrayList(list);
        }
        return null;
    }
}
