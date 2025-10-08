package jr0;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282517d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(z7 z7Var) {
        super(1);
        this.f282517d = z7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        if (th6 != null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> Error: " + th6.getMessage(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", "switchBeauty >> Success", null);
        }
        v vVar = v.f282944f;
        ReentrantLock reentrantLock = z7.P1;
        this.f282517d.j0(vVar);
        return oh5.f0.f319900a;
    }
}
