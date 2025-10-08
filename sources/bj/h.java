package bj;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f16397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.f16397d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        String strB;
        u3 u3VarB = this.f16397d.f16398d.b();
        if (u3VarB != null) {
            strB = ((h8) u3VarB).b();
            kotlin.jvm.internal.o.f(strB, "getPkgPath(...)");
        } else {
            strB = "";
        }
        return ((strB.length() > 0) && w6.k(strB)) ? w6.q(strB) : "MagicPlayableService";
    }
}
