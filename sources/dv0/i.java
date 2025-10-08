package dv0;

import com.tencent.mm.sdk.platformtools.r4;
import wq4.jh0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f216332d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        jh0 jh0Var = new jh0();
        try {
            l lVar = l.f216365a;
            Object value = ((oh5.n) l.f216366b).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            byte[] bArrJ = ((r4) value).j(rg0.j1.b().j());
            if (bArrJ != null) {
                jh0Var.parseFrom(bArrJ);
                l.a(lVar, jh0Var);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DoCmdErrorHandler", th6, "ErrorCmdRecord decodeBytes error", new Object[0]);
        }
        return jh0Var;
    }
}
