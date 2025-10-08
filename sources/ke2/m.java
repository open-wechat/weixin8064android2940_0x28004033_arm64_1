package ke2;

import java.util.ArrayList;
import java.util.List;
import od2.d7;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f288886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(x xVar) {
        super(0);
        this.f288886d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        d7 d7Var = this.f288886d.f288937p;
        List list = d7Var.f318090s;
        ph5.h0.D(list);
        d7Var.notifyItemRemoved(((ArrayList) list).size());
        return oh5.f0.f319900a;
    }
}
