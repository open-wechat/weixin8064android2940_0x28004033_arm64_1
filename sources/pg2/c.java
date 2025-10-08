package pg2;

import com.tencent.mm.plugin.finder.assist.n3;
import oh5.f0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f327031d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f327032e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, al2 al2Var) {
        super(0);
        this.f327031d = gVar;
        this.f327032e = al2Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zD = n3.f96932a.d();
        g gVar = this.f327031d;
        gVar.f327047o = false;
        ah0.v.V(new b(zD, gVar, this.f327032e));
        return f0.f319900a;
    }
}
