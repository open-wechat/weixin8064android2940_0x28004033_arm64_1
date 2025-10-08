package wa2;

import ud2.c1;
import ud2.i2;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f390128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i2 i2Var) {
        super(1);
        this.f390128d = i2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ud2.r it = (ud2.r) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ud2.o oVar = it.f372344a;
        oVar.f372315a = 0;
        oVar.f372316b = 0;
        if (this.f390128d == i2.f372285h) {
            oVar.f372323i = c1.f372194a.f();
        }
        return oh5.f0.f319900a;
    }
}
