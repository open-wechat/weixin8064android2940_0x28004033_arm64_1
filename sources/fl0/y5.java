package fl0;

import android.os.Process;

/* loaded from: classes8.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y5 f231245d = new y5();

    public y5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.o it = (oh5.o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        Number number = (Number) it.f319915d;
        sb6.append(number.intValue());
        sb6.append(':');
        dh.t1 t1VarE = dh.u1.e(Process.myPid(), number.intValue());
        sb6.append(t1VarE != null ? t1VarE.f211446a : null);
        return sb6.toString();
    }
}
