package t5;

import java.util.concurrent.CancellationException;

/* loaded from: classes11.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u f361521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(1);
        this.f361521d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Throwable th6 = (Throwable) obj;
        u uVar = this.f361521d;
        if (th6 == null) {
            if (!uVar.f361525d.isDone()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else if (th6 instanceof CancellationException) {
            uVar.f361525d.cancel(true);
        } else {
            e6.m mVar = uVar.f361525d;
            Throwable cause = th6.getCause();
            if (cause != null) {
                th6 = cause;
            }
            mVar.j(th6);
        }
        return oh5.f0.f319900a;
    }
}
