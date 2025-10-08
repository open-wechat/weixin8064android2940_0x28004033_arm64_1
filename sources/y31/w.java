package y31;

import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.plugin.appbrand.page.p5;
import lb1.j2;
import wq4.o6;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f429054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a41.d f429055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p5 f429056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f429057g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j2 j2Var, a41.d dVar, p5 p5Var, i iVar) {
        super(0);
        this.f429054d = j2Var;
        this.f429055e = dVar;
        this.f429056f = p5Var;
        this.f429057g = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        o6 o6Var;
        j2 j2Var = this.f429054d;
        if (j2Var != null) {
            Long lValueOf = Long.valueOf(j2Var.f297177i);
            kotlin.jvm.internal.o.d(lValueOf);
            j2Var.f297177i = lValueOf.longValue() + 1;
        }
        i iVar = this.f429057g;
        String str = (iVar == null || (o6Var = iVar.f428983b) == null) ? null : o6Var.f406322e;
        if (str == null) {
            str = "";
        }
        p5 p5Var = this.f429056f;
        this.f429055e.k(p5Var, str, (q1) p5Var.B(q1.class)).l(p5Var);
        return oh5.f0.f319900a;
    }
}
