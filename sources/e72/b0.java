package e72;

import com.tencent.mm.plugin.finder.live.plugin.ci;
import com.tencent.mm.plugin.finder.live.plugin.si0;
import com.tencent.mm.plugin.finder.live.plugin.x00;
import com.tencent.mm.plugin.finder.live.widget.qi;
import oh5.f0;
import x52.nl;

/* loaded from: classes3.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f219514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f219514d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        si0 si0Var;
        ci ciVar;
        qi qiVar;
        x00 x00Var;
        boolean zBooleanValue = ((Boolean) nl.X5.p()).booleanValue();
        d0 d0Var = this.f219514d;
        if (zBooleanValue && (x00Var = (x00) d0Var.E3(x00.class)) != null) {
            x00Var.w1("test bubble", a0.f219512d);
        }
        if (((Boolean) nl.Y5.p()).booleanValue() && (ciVar = (ci) d0Var.E3(ci.class)) != null && (qiVar = ciVar.f106240p) != null) {
            qiVar.f();
        }
        if (((Boolean) nl.Z5.p()).booleanValue() && (si0Var = (si0) d0Var.E3(si0.class)) != null) {
            si0Var.t1(1, "test vr");
        }
        return f0.f319900a;
    }
}
