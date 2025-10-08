package y62;

import java.util.LinkedList;
import wq4.mp3;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class q7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r7 f431521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(r7 r7Var) {
        super(2);
        this.f431521d = r7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        LinkedList list;
        LinkedList list2;
        rx3 rx3Var = (rx3) obj;
        rx3 rx3Var2 = (rx3) obj2;
        this.f431521d.getClass();
        mp3 mp3Var = null;
        mp3 mp3Var2 = (rx3Var == null || (list2 = rx3Var.getList(2)) == null) ? null : (mp3) ph5.n0.X(list2);
        if (rx3Var2 != null && (list = rx3Var2.getList(2)) != null) {
            mp3Var = (mp3) ph5.n0.X(list);
        }
        boolean z16 = true;
        if (mp3Var2 == null || mp3Var == null ? mp3Var2 != null || mp3Var != null : !kotlin.jvm.internal.o.b(mp3Var2.getString(0), mp3Var.getString(0)) || mp3Var2.getInteger(1) != mp3Var.getInteger(1) || mp3Var2.getInteger(2) != mp3Var.getInteger(2)) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
