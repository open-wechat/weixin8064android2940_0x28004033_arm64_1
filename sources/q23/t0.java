package q23;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes8.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(b1 b1Var) {
        super(1);
        this.f332648d = b1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List mainScripts = (List) obj;
        kotlin.jvm.internal.o.g(mainScripts, "mainScripts");
        m2.j(this.f332648d.L, "hy: on main scripts provided from parallel setup!", null);
        m23.a aVarG = this.f332648d.G();
        b1 b1Var = this.f332648d;
        if (((Boolean) ((oh5.n) b1Var.C).getValue()).booleanValue()) {
            for (String str : aVarG.f302066b.keySet()) {
                m2.j(b1Var.L, "hy: preloading public service " + str, null);
                b1Var.f332558f.f(str, true);
            }
        } else {
            m2.j(b1Var.L, "hy: not preload public service, just load", null);
        }
        b1 b1Var2 = this.f332648d;
        synchronized (b1Var2) {
            di5.l lVar = b1Var2.f332575z;
            if (lVar != null) {
                lVar.invoke(mainScripts);
            } else {
                b1Var2.f332574y = mainScripts;
            }
        }
        return oh5.f0.f319900a;
    }
}
