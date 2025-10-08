package d35;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f207970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(x25.l0 l0Var) {
        super(1);
        this.f207970d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<s25.j> it = (ArrayList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        for (s25.j jVar : it) {
            String str = jVar.f351530f;
            x25.l0 l0Var = this.f207970d;
            jVar.f351544w = l0Var.f(str);
            jVar.f351543v = l0Var.d(jVar.f351530f);
        }
        return oh5.f0.f319900a;
    }
}
