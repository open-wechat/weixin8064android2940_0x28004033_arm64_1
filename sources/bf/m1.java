package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f14928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(o1 o1Var) {
        super(1);
        this.f14928d = o1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h2 it = (h2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.MediaCastHandler", "volume now:" + it.f14914b, null);
        ki5.v[] vVarArr = o1.f14954u;
        o0 o0VarQ = this.f14928d.q();
        Object obj2 = it.f14914b;
        kotlin.jvm.internal.o.d(obj2);
        o0VarQ.e(((Number) obj2).intValue() + 1);
        return oh5.f0.f319900a;
    }
}
