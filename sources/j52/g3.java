package j52;

import java.util.LinkedList;
import wq4.ei1;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g3 f277011d = new g3();

    public g3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        StringBuilder sb6 = new StringBuilder();
        LinkedList list = ((ei1) obj).getList(0);
        sb6.append(list != null ? ph5.n0.e0(list, null, null, null, 0, null, f3.f276996d, 31, null) : null);
        sb6.append(";  ");
        return sb6.toString();
    }
}
