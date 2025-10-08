package rc2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.plugin.c20;
import com.tencent.mm.plugin.finder.live.plugin.g20;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f344319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.b0 f344320e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(y1 y1Var, qd2.b0 b0Var) {
        super(0);
        this.f344319d = y1Var;
        this.f344320e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c20 c20Var = g20.f106696m;
        Context contextM = this.f344319d.m();
        kotlin.jvm.internal.o.f(contextM, "access$getContext(...)");
        qd2.b0 b0Var = this.f344320e;
        c20Var.a(contextM, new qd2.b0(b0Var.f335569v, b0Var.f335570w));
        return oh5.f0.f319900a;
    }
}
