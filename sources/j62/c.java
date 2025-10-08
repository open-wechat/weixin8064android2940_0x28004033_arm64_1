package j62;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import k32.u0;
import kotlin.jvm.internal.o;
import pp2.xa;
import wq4.p92;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f277626a = new c();

    public void a(String userName, boolean z16, int i16, long j16, xa xaVar) {
        o.g(userName, "userName");
        a aVar = a.f277622e;
        aVar.getClass();
        m2.j(a.f277623f, "rejectNotify userName:" + userName + ", reject:" + z16 + ", notice_type:" + i16 + ", object_id:" + v.t(j16), null);
        p92 p92Var = new p92();
        p92Var.set(0, userName);
        p92Var.set(1, Integer.valueOf(z16 ? 1 : 0));
        p92Var.set(2, Integer.valueOf(i16));
        p92Var.set(3, Long.valueOf(j16));
        u0.r(aVar, p92Var, xaVar, false, false, null, null, 60, null);
    }
}
