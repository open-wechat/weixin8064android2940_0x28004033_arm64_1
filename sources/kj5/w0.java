package kj5;

import ti5.l2;
import wi5.s1;
import wi5.t1;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f290789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(l2 l2Var) {
        super(1);
        this.f290789d = l2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d it = (ti5.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        kk5.o0 type = ((t1) ((l2) it.V().get(((s1) this.f290789d).f392417i))).getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        return type;
    }
}
