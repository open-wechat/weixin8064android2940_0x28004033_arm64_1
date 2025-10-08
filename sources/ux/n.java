package ux;

import gf5.d6;
import gf5.e6;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f376619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f376620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, di5.l lVar) {
        super(2);
        this.f376619d = pVar;
        this.f376620e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e6 type = (e6) obj;
        d6 info = (d6) obj2;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(info, "info");
        if (type == e6.EcsOpenEventType_wxaExit) {
            p pVar = this.f376619d;
            String strB = info.b();
            if (strB == null) {
                strB = "";
            }
            pVar.a(0L, "", strB, this.f376620e);
        }
        return oh5.f0.f319900a;
    }
}
