package e45;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f218531d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f218531d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        x25.a0 a0Var = (x25.a0) state.a(x25.a0.class);
        j jVar = this.f218531d;
        if (a0Var != null) {
            StringBuilder sb6 = new StringBuilder("SelectConfirmAction usernameList:");
            List list = a0Var.f419579b;
            sb6.append(list);
            sb6.append(": ");
            m2.j("MicroMsg.ForwardFinderFeedUIC", sb6.toString(), null);
            jVar.f218537q.clear();
            jVar.f218537q.addAll(list);
        }
        x25.r0 r0Var = (x25.r0) state.a(x25.r0.class);
        if (r0Var != null) {
            StringBuilder sb7 = new StringBuilder("SelectUserAction usernameList:");
            s25.j jVar2 = r0Var.f419632b;
            sb7.append(jVar2);
            sb7.append(": ");
            m2.j("MicroMsg.ForwardFinderFeedUIC", sb7.toString(), null);
            boolean zContains = jVar.f218537q.contains(jVar2.f351530f);
            Set set = jVar.f218537q;
            String str = jVar2.f351530f;
            if (zContains) {
                set.remove(str);
            } else if (state.f419607i <= 0 || state.f419610o.size() < state.f419607i) {
                set.add(str);
            }
        }
        x25.v0 v0Var = (x25.v0) state.a(x25.v0.class);
        if (v0Var != null) {
            jVar.f218537q.remove(v0Var.f419652b);
        }
        return oh5.f0.f319900a;
    }
}
