package rg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.p4;
import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f345846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f345846d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List<j5> it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.isEmpty()) {
            for (j5 j5Var : it) {
                if (j5Var instanceof ug2.b0) {
                    com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2.f114951n.a((vg2.b) j5Var, true);
                } else if (j5Var instanceof ug2.h0) {
                    p4.f114938n.a((ug2.h0) j5Var, true);
                }
            }
            kotlin.jvm.internal.f0 f0Var = this.f345846d;
            int size = f0Var.f292775d - it.size();
            if (size < 0) {
                size = 0;
            }
            f0Var.f292775d = size;
        }
        return oh5.f0.f319900a;
    }
}
