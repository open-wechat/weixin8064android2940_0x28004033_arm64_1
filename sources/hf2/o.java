package hf2;

import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.widget.b4;
import pp2.za;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x xVar) {
        super(0);
        this.f261197d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f261197d;
        b4 b4Var = xVar.C;
        if (b4Var == null) {
            kotlin.jvm.internal.o.o("moreLiveListWidget");
            throw null;
        }
        j2 j2Var = (j2) xVar.H.get(xVar.D);
        za.a(b4Var, j2Var != null ? j2Var.f116969l : null, null, false, null, 0, 0, null, 126, null);
        return oh5.f0.f319900a;
    }
}
