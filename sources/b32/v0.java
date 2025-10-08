package b32;

import pp2.m4;
import wq4.m14;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f11663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m4 m4Var) {
        super(1);
        this.f11663d = m4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object gVar = (m14) obj;
        m4 m4Var = this.f11663d;
        if (m4Var != null) {
            if (gVar == null) {
                gVar = new lf0.g();
            }
            m4Var.a(gVar);
        }
        return oh5.f0.f319900a;
    }
}
