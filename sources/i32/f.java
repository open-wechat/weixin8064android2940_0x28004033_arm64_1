package i32;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import wq4.io2;

/* loaded from: classes.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f266595d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List list) {
        super(1);
        this.f266595d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Long l16 = (Long) obj;
        Iterator it = this.f266595d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (l16 != null && ((io2) it.next()).getLong(3) == l16.longValue()) {
                break;
            }
            i16++;
        }
        return Boolean.valueOf(i16 >= 0);
    }
}
