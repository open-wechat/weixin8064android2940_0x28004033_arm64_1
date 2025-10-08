package cl2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import dz0.d2;
import dz0.w6;
import wq4.ik2;

/* loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ik2 f24723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(ik2 ik2Var) {
        super(2);
        this.f24723d = ik2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ik2 ik2Var;
        String str = (String) obj;
        Throwable ex5 = (Throwable) obj2;
        kotlin.jvm.internal.o.g(ex5, "ex");
        ik2 ik2Var2 = this.f24723d;
        if (ik2Var2 == null) {
            ik2Var = new ik2();
            ik2Var.set(1, 0);
            ik2Var.set(0, 0L);
        } else {
            ik2Var = ik2Var2;
        }
        StringBuilder sb6 = new StringBuilder("get crash msg ");
        sb6.append(str);
        sb6.append(", isInFinder ");
        sb6.append(((d2) ((w6) bv4.n0.c(w6.class)).f217474p0).ob());
        sb6.append(" lastEnterTimeMs:");
        r0 r0Var = r0.f24728a;
        sb6.append(r0.f24729b);
        sb6.append(" pass: ");
        sb6.append(SystemClock.uptimeMillis() - r0.f24729b);
        sb6.append(" info: ");
        sb6.append(ik2Var2 != null ? Integer.valueOf(ik2Var2.getInteger(1)) : null);
        sb6.append(' ');
        sb6.append(ik2Var2 != null ? Long.valueOf(ik2Var2.getLong(0)) : null);
        m2.j("Finder.PageRecovery", sb6.toString(), null);
        if (((d2) ((w6) bv4.n0.c(w6.class)).f217474p0).ob() && SystemClock.uptimeMillis() - r0.f24729b <= 5000) {
            if (System.currentTimeMillis() - ik2Var.getLong(0) < 300000) {
                ik2Var.set(1, Integer.valueOf(ik2Var.getInteger(1) + 1));
            } else {
                ik2Var.set(1, 1);
            }
            ik2Var.set(0, Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.vfs.w6.v(new r6(r0Var.a()).q());
            com.tencent.mm.vfs.w6.S(r0Var.a(), ik2Var.toByteArray());
            m2.j("Finder.PageRecovery", "[setup] crash happen =" + com.tencent.mm.vfs.w6.k(r0Var.a()) + " touchFile=" + r0Var.a() + " info: " + Integer.valueOf(ik2Var.getInteger(1)) + ' ' + Long.valueOf(ik2Var.getLong(0)), null);
        }
        return oh5.f0.f319900a;
    }
}
